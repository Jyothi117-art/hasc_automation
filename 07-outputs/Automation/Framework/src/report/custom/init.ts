/* eslint-disable no-console */
import * as fs from 'fs-extra';

/**
 * pretest script — prepares a clean test-results directory before each run.
 */
async function init(): Promise<void> {
  const dirs = ['test-results', 'test-results/json', 'test-results/html'];
  for (const dir of dirs) {
    await fs.ensureDir(dir);
  }
  console.log('[init] test-results directories ready.');
}

init().catch((error) => {
  console.error('[init] Failed to prepare test-results directories:', error);
  process.exit(1);
});
