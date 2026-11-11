import { Locator, Page } from '@playwright/test';
import * as fs from 'fs';
import * as path from 'path';
import { logger } from './logger';

/**
 * Self-healing locator resolver — mandatory scaffold per
 * 03-standards/playwright-typescript-standards.md's "Self-Healing Locators" section.
 *
 * Locators in this stack are declared as `get` properties returning an already-resolved
 * Locator, not a raw selector string — there is no supported public API to introspect an
 * existing Locator's underlying selector, so the hint string passed by the caller is the
 * only signal available for keyword matching. Do not attempt to parse or eval a Locator
 * back out to its selector.
 */

export interface HealResult {
  success: boolean;
  locator: Locator | null;
  confidence: number;
}

interface Candidate {
  tag: string;
  id?: string;
  name?: string;
  role?: string;
  ariaLabel?: string;
  dataTestId?: string;
  placeholder?: string;
  forAttr?: string;
  text?: string;
  class?: string;
}

const CONFIDENCE_THRESHOLD = 0.75;
const CACHE_FILE = path.resolve(process.cwd(), 'healing-cache.json');
const REPORT_FILE = path.resolve(process.cwd(), 'healing-report.log');
const CACHE_TTL_MS = 60 * 60 * 1000; // 1 hour

interface CacheEntry {
  hint: string;
  url: string;
  candidate: Candidate;
  confidence: number;
  cachedAt: number;
}

function loadCache(): Record<string, CacheEntry> {
  if (!fs.existsSync(CACHE_FILE)) return {};
  try {
    return JSON.parse(fs.readFileSync(CACHE_FILE, 'utf-8')) as Record<string, CacheEntry>;
  } catch {
    return {};
  }
}

function saveCache(cache: Record<string, CacheEntry>): void {
  fs.writeFileSync(CACHE_FILE, JSON.stringify(cache, null, 2), 'utf-8');
}

function appendHealingReport(hint: string, confidence: number, originalErrorMessage: string): void {
  const firstLine = originalErrorMessage.split('\n')[0];
  const entry = `[${new Date().toISOString()}] hint="${hint}" confidence=${confidence.toFixed(2)} originalError="${firstLine}"\n`;
  fs.appendFileSync(REPORT_FILE, entry, 'utf-8');
}

/**
 * Tokenize a hint into a keyword word-SET.
 * Strip punctuation, lowercase, split on whitespace, keep tokens >= 3 chars, dedupe.
 */
function normalizeWords(input: string): Set<string> {
  const words = input
    .toLowerCase()
    .replace(/[^a-z0-9\s]/g, ' ')
    .split(/\s+/)
    .filter((w) => w.length >= 3);
  return new Set(words);
}

function candidateWordSet(candidate: Candidate): Set<string> {
  const fields = [
    candidate.id,
    candidate.name,
    candidate.role,
    candidate.ariaLabel,
    candidate.dataTestId,
    candidate.placeholder,
    candidate.forAttr,
    candidate.text,
    // Deliberately excluding `class` — styling noise, not semantic identity.
  ]
    .filter(Boolean)
    .join(' ');
  return normalizeWords(fields);
}

function f1Score(hintWords: Set<string>, candidateWords: Set<string>): number {
  if (hintWords.size === 0 || candidateWords.size === 0) return 0;

  let overlap = 0;
  for (const word of hintWords) {
    if (candidateWords.has(word)) overlap += 1;
  }

  const precision = overlap / candidateWords.size;
  const recall = overlap / hintWords.size;
  if (precision + recall === 0) return 0;

  return (2 * precision * recall) / (precision + recall);
}

function scoreCandidate(hint: string, candidate: Candidate): number {
  const hintWords = normalizeWords(hint);
  const candidateWords = candidateWordSet(candidate);
  let score = f1Score(hintWords, candidateWords);

  for (const word of hintWords) {
    if (candidate.dataTestId && candidate.dataTestId.toLowerCase().includes(word)) {
      score += 0.15;
    }
    if (candidate.id && candidate.id.toLowerCase().includes(word)) {
      score += 0.1;
    }
  }

  return Math.min(score, 1);
}

/**
 * Collect DOM candidates via a single-argument page.evaluate() call.
 * Playwright's evaluate() throws "Too many arguments" on more than one
 * positional argument after the page function — never call it with more.
 */
async function collectCandidates(page: Page): Promise<Candidate[]> {
  const selectors = 'button, a, input, select, textarea, [role], [data-testid], label';
  const limit = 500;

  return page.evaluate(
    ({ selectors: sel, limit: lim }) => {
      const elements = Array.from(document.querySelectorAll(sel)).slice(0, lim);
      return elements.map((el) => {
        const htmlEl = el as HTMLElement;
        return {
          tag: htmlEl.tagName.toLowerCase(),
          id: htmlEl.id || undefined,
          name: htmlEl.getAttribute('name') || undefined,
          role: htmlEl.getAttribute('role') || undefined,
          ariaLabel: htmlEl.getAttribute('aria-label') || undefined,
          dataTestId: htmlEl.getAttribute('data-testid') || undefined,
          placeholder: htmlEl.getAttribute('placeholder') || undefined,
          forAttr: htmlEl.getAttribute('for') || undefined,
          text: htmlEl.innerText?.trim().slice(0, 100) || undefined,
          class: htmlEl.getAttribute('class') || undefined,
        };
      });
    },
    { selectors, limit },
  );
}

/**
 * Resolve the best-scoring candidate to an actual Locator via a typed switch.
 * No string-building, no eval — this stack's lint rules (no-new-func) forbid it.
 */
function resolveCandidate(page: Page, candidate: Candidate): Locator {
  if (candidate.role && candidate.text) {
    return page.getByRole(candidate.role as never, { name: candidate.text });
  }
  if (candidate.dataTestId) {
    return page.getByTestId(candidate.dataTestId);
  }
  if (candidate.ariaLabel) {
    return page.getByLabel(candidate.ariaLabel);
  }
  if (candidate.text && ['button', 'a', 'label', 'span'].includes(candidate.tag)) {
    return page.getByText(candidate.text);
  }
  if (candidate.id) {
    return page.locator(`#${candidate.id}`);
  }
  if (candidate.name) {
    return page.locator(`[name="${candidate.name}"]`);
  }
  const firstClass = candidate.class?.split(/\s+/).find(Boolean);
  if (firstClass) {
    return page.locator(`.${firstClass}`);
  }
  return page.locator(candidate.tag);
}

function cacheKey(page: Page, hint: string): string {
  return `${page.url()}|${hint}`;
}

/**
 * Attempts to find a healed Locator for a stale/renamed element, using `hint`
 * (a clear, human-readable description, e.g. "Login Button") as the only query signal.
 */
export async function findHealedLocator(page: Page, hint: string, error: Error): Promise<HealResult> {
  const key = cacheKey(page, hint);
  const cache = loadCache();
  const cached = cache[key];

  if (cached && Date.now() - cached.cachedAt < CACHE_TTL_MS) {
    const locator = resolveCandidate(page, cached.candidate);
    if ((await locator.count()) > 0) {
      logger.info(`Self-heal cache hit for hint "${hint}" (confidence=${cached.confidence.toFixed(2)})`);
      return { success: true, locator, confidence: cached.confidence };
    }
  }

  const candidates = await collectCandidates(page);

  let bestCandidate: Candidate | null = null;
  let bestScore = 0;

  for (const candidate of candidates) {
    const score = scoreCandidate(hint, candidate);
    if (score > bestScore) {
      bestScore = score;
      bestCandidate = candidate;
    }
  }

  if (!bestCandidate || bestScore < CONFIDENCE_THRESHOLD) {
    logger.warn(`Self-heal failed for hint "${hint}" — best score ${bestScore.toFixed(2)} below threshold.`);
    return { success: false, locator: null, confidence: bestScore };
  }

  const locator = resolveCandidate(page, bestCandidate);
  const matchCount = await locator.count();

  if (matchCount === 0) {
    logger.warn(`Self-heal candidate for hint "${hint}" resolved to zero matches.`);
    return { success: false, locator: null, confidence: bestScore };
  }

  cache[key] = {
    hint,
    url: page.url(),
    candidate: bestCandidate,
    confidence: bestScore,
    cachedAt: Date.now(),
  };
  saveCache(cache);
  appendHealingReport(hint, bestScore, error.message);

  logger.info(`Self-heal succeeded for hint "${hint}" with confidence ${bestScore.toFixed(2)}`);
  return { success: true, locator, confidence: bestScore };
}
