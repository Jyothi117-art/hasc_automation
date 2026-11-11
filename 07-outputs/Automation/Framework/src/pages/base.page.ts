import { Locator, Page } from '@playwright/test';
import { HTMLSubStepLogger } from '../utils/htmlSubStepLogger';
import { findHealedLocator } from '../utils/self-healer';

/**
 * BasePage — all Page Objects extend this.
 * Constructor signature is always (page: Page, subStepLogger?: HTMLSubStepLogger).
 * Page objects never redeclare `page` or `subStepLogger` — they are inherited
 * protected fields here.
 */
export default class BasePage {
  constructor(
    protected page: Page,
    protected subStepLogger?: HTMLSubStepLogger,
  ) {}

  async waitForLoadingToComplete(): Promise<void> {
    await this.page.waitForLoadState('domcontentloaded');
  }

  protected async logInfo(message: string): Promise<void> {
    await this.subStepLogger?.info(message);
  }

  protected async logSuccess(message: string): Promise<void> {
    await this.subStepLogger?.success(message);
  }

  protected async logWarning(message: string): Promise<void> {
    await this.subStepLogger?.warning(message);
  }

  protected async logFailure(message: string): Promise<void> {
    await this.subStepLogger?.logFailure(message);
  }

  /**
   * Wraps an interaction with self-healing recovery per
   * 03-standards/playwright-typescript-standards.md's "Self-Healing Locators" section.
   *
   * Attempts locator.waitFor({ state: 'attached', timeout: 3000 }) then action(locator);
   * on failure, calls findHealedLocator(this.page, hint, error) and retries the action
   * against the healed Locator if one was found above the confidence threshold,
   * otherwise rethrows the original error.
   *
   * Covers actions (fill/click/selectOption) only, by design — never wire this into
   * assert / validation methods; silently healing an assertion's target risks turning
   * a real failure into a false pass.
   */
  protected async withHeal<T>(locator: Locator, action: (l: Locator) => Promise<T>, hint: string): Promise<T> {
    try {
      await locator.waitFor({ state: 'attached', timeout: 8000 });
      return await action(locator);
    } catch (error) {
      await this.logWarning(`Primary locator failed for "${hint}" — attempting self-heal.`);
      const healResult = await findHealedLocator(this.page, hint, error as Error);

      if (healResult.success && healResult.locator) {
        await this.logWarning(`Self-heal succeeded for "${hint}" (confidence=${healResult.confidence.toFixed(2)}).`);
        return action(healResult.locator);
      }

      await this.logFailure(`Self-heal failed for "${hint}" — rethrowing original error.`);
      throw error;
    }
  }
}
