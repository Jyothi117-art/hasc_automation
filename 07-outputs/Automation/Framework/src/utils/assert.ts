import { expect } from '@playwright/test';
import { logger } from './logger';

/**
 * Soft-assertion helpers.
 * Failures are accumulated and reported together at the end of the scenario
 * (see src/helper/hooks.ts's After hook), instead of failing fast on the first mismatch.
 */
let softFailures: string[] = [];

export function clearSoftAssertions(): void {
  softFailures = [];
}

export function getSoftAssertionFailures(): string[] {
  return [...softFailures];
}

export async function softAssertEqual<T>(actual: T, expected: T, message: string): Promise<void> {
  try {
    expect(actual).toEqual(expected);
  } catch (error) {
    const failureMessage = `${message} — expected "${String(expected)}" but got "${String(actual)}"`;
    logger.warn(`SOFT ASSERTION FAILED: ${failureMessage}`);
    softFailures.push(failureMessage);
  }
}

export async function softAssertTrue(condition: boolean, message: string): Promise<void> {
  if (!condition) {
    logger.warn(`SOFT ASSERTION FAILED: ${message}`);
    softFailures.push(message);
  }
}

export async function hardAssertEqual<T>(actual: T, expected: T, message?: string): Promise<void> {
  expect(actual, message).toEqual(expected);
}
