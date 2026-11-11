import { Browser, BrowserContext, Page } from '@playwright/test';
import * as fs from 'fs-extra';
import * as path from 'path';
import { ConfigurationManager } from '../config/ConfigurationManager';
import { resolvePassword } from '../utils/passwordResolver';
import { logger } from '../utils/logger';

/**
 * One-time headless admin login that saves storage state for @authenticated scenarios.
 * Requires ADMIN_USERNAME in resources/.env.<ENV> and the matching password entry
 * in resources/data/.env.passwords.
 */
export function getAuthStatePath(): string {
  return ConfigurationManager.config().authStatePath || '.auth/user.json';
}

export async function saveAuthState(browser: Browser): Promise<void> {
  const authStatePath = getAuthStatePath();

  if (await fs.pathExists(authStatePath)) {
    logger.info(`Auth state already present at ${authStatePath}; skipping re-login.`);
    return;
  }

  const { baseUrl } = ConfigurationManager.config();
  const adminUsername = process.env.ADMIN_USERNAME;

  if (!adminUsername) {
    logger.warn('ADMIN_USERNAME not set in resources/.env.<ENV>; skipping @authenticated storage-state setup.');
    return;
  }

  const adminPassword = resolvePassword('ADMIN_PASSWORD');

  const context = await browser.newContext();
  const page = await context.newPage();

  try {
    logger.info(`Performing one-time admin login for storage-state capture at ${baseUrl}`);
    // This app is a client-side-routed SPA: a hard navigation straight to /login 404s.
    // Must land on root first, then click through "Login to Portal" like a real user,
    // per login.page.ts's own navigateToLogin() (confirmed via Live DOM Verification).
    await page.goto(baseUrl);
    await page.getByRole('button', { name: 'Login to Portal' }).click();

    await page.getByRole('textbox', { name: 'Email', exact: true }).fill(adminUsername);
    await page.getByRole('textbox', { name: 'Password', exact: true }).fill(adminPassword);
    await page.getByRole('button', { name: 'Sign In' }).click();
    await page.waitForLoadState('networkidle');

    await fs.ensureDir(path.dirname(authStatePath));
    await context.storageState({ path: authStatePath });
    logger.info(`Saved authenticated storage state to ${authStatePath}`);
  } catch (error) {
    logger.error(`Failed to save auth state: ${(error as Error).message}`);
    throw error;
  } finally {
    await context.close();
  }
}

/**
 * Per-role storage-state cache, used by the "User is logged in as {string}" step
 * (steps/support/common.steps.ts, steps/dash.steps.ts) instead of an interactive UI
 * login on every single scenario.
 *
 * Root cause this fixes: the live Dev backend throttles/locks out accounts after a
 * burst of rapid login requests. Logging in interactively via the UI form on every one
 * of ~500 scenarios (several times for Super Admin, dozens of times for Guide/Ranch
 * Admin within a few minutes) reliably tripped that throttling mid-run — confirmed via
 * an isolated login attempt returning HTTP 400 "Invalid username or password" for
 * credentials that work fine in isolation. Logging in once per (role, email) pair and
 * reusing the saved storage state for the rest of the run removes that traffic pattern
 * entirely, the same way saveAuthState() above already does for @authenticated scenarios.
 *
 * Cache key is the email, not the role label, since two different "role" strings can
 * resolve to the same account in test data.
 */
const roleAuthStateCache = new Map<string, string>();

function roleAuthStatePath(email: string): string {
  const slug = email.replace(/[^a-zA-Z0-9]+/g, '_');
  return path.join(path.dirname(getAuthStatePath()), `role-${slug}.json`);
}

export async function getOrCreateRoleAuthState(browser: Browser, email: string, password: string): Promise<string> {
  const cached = roleAuthStateCache.get(email);
  if (cached) return cached;

  const statePath = roleAuthStatePath(email);
  if (await fs.pathExists(statePath)) {
    roleAuthStateCache.set(email, statePath);
    return statePath;
  }

  const { baseUrl } = ConfigurationManager.config();
  const context = await browser.newContext();
  const page = await context.newPage();

  try {
    logger.info(`Performing one-time login for ${email} to seed role storage state`);
    await page.goto(baseUrl);
    await page.getByRole('button', { name: 'Login to Portal' }).click();
    await page.getByRole('textbox', { name: 'Email', exact: true }).fill(email);
    await page.getByRole('textbox', { name: 'Password', exact: true }).fill(password);
    await page.getByRole('button', { name: 'Sign In' }).click();
    // Post-login landing route is role-dependent: Super Admin/Ranch Admin land on
    // /dashboard, Guide lands directly on /bookings — wait for either, not just /dashboard.
    await page.waitForURL(/\/(dashboard|bookings)/, { timeout: 20000 });

    await fs.ensureDir(path.dirname(statePath));
    await context.storageState({ path: statePath });
    roleAuthStateCache.set(email, statePath);
    logger.info(`Saved role storage state for ${email} to ${statePath}`);
    return statePath;
  } finally {
    await context.close();
  }
}

/** Test-only helper to force re-login on the next getOrCreateRoleAuthState call. */
export function resetRoleAuthStateCache(): void {
  roleAuthStateCache.clear();
}

/** Drops a single role's cached storage-state file, forcing a fresh login next time. */
async function invalidateRoleAuthState(email: string): Promise<void> {
  roleAuthStateCache.delete(email);
  await fs.remove(roleAuthStatePath(email)).catch(() => {});
}

/**
 * Circuit breaker: once a (email) login has failed twice in a row (initial attempt +
 * one stale-session refresh retry) within a single suite run, it is marked broken and
 * every subsequent call fails IMMEDIATELY with no further login attempt at all.
 *
 * This fixes a real incident: without this breaker, a transient failure (e.g. the live
 * backend's login-attempt rate limiter tripping) meant every later scenario needing that
 * role independently retried its own "try cache, refresh once" cycle — 2 real login
 * attempts per scenario, repeated across 100+ remaining scenarios in a single run. What
 * was meant to be "at most 1-2 logins total" became dozens, which is exactly the login-
 * volume problem this whole caching mechanism exists to prevent. The breaker caps total
 * exposure for a broken account at exactly 2 real attempts per run, however many
 * scenarios still need it.
 */
const brokenEmails = new Set<string>();

/**
 * Opens a new, already-authenticated context/page for (email, password), reusing the
 * cached role session when possible. If the cached session turns out to be stale/expired
 * (confirmed live: a Ranch Admin session stopped working after roughly an hour, well
 * within a single suite run), the stale cache is dropped and exactly one fresh login is
 * performed to replace it. If that retry also fails, the account is circuit-broken for
 * the rest of this run (see brokenEmails above) rather than retried again.
 */
export async function getAuthenticatedPage(
  browser: Browser,
  email: string,
  password: string,
): Promise<{ context: BrowserContext; page: Page }> {
  if (!email) {
    // Bad test data (a blank Email column) must fail fast and loud, not attempt a real
    // login with empty credentials — that still hits the live backend for nothing and,
    // on the retry-once stale-session path, doubles the wasted attempt.
    throw new Error('getAuthenticatedPage called with an empty email — check the CSV row\'s Email column.');
  }

  if (brokenEmails.has(email)) {
    throw new Error(
      `Login for ${email} already failed twice earlier this run and is circuit-broken — ` +
        'not attempting again to avoid repeatedly hammering a blocked/rate-limited account. ' +
        'Restart the suite once the account is confirmed working again.',
    );
  }

  const { baseUrl } = ConfigurationManager.config();

  const openWithCachedState = async (): Promise<{ context: BrowserContext; page: Page }> => {
    const statePath = await getOrCreateRoleAuthState(browser, email, password);
    const context = await browser.newContext({ storageState: statePath });
    try {
      const page = await context.newPage();
      await page.goto(baseUrl);
      await page.getByRole('button', { name: 'Login to Portal' }).click();
      await page.waitForURL(/\/(dashboard|bookings)/, { timeout: 20000 });
      return { context, page };
    } catch (error) {
      await context.close();
      throw error;
    }
  };

  try {
    return await openWithCachedState();
  } catch (firstError) {
    logger.warn(`Cached session for ${email} looks stale/expired (${(firstError as Error).message}) — refreshing and retrying once`);
    await invalidateRoleAuthState(email);
    try {
      return await openWithCachedState();
    } catch (secondError) {
      brokenEmails.add(email);
      logger.error(`Login for ${email} failed twice in a row — circuit-breaking it for the rest of this run.`);
      throw secondError;
    }
  }
}
