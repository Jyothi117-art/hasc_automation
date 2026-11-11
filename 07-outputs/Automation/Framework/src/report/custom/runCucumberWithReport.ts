/* eslint-disable no-console */
import { spawnSync } from 'child_process';

/**
 * Runs `cucumber-js` with the tag expression from the TAGS env var,
 * then generates the HTML report regardless of pass/fail, matching the
 * behavior of npm scripts like `test:smoke`, `test:regression`, `test:e2e`, `test:sanity`.
 */
function run(): void {
  const tagsArg = process.env.TAGS ?? '';
  const args = ['cucumber-js', '--config=config/cucumber.js', ...tagsArg.split(' ').filter(Boolean)];

  console.log(`[runCucumberWithReport] Running: npx ${args.join(' ')}`);
  const testRun = spawnSync('npx', args, { stdio: 'inherit', shell: true });

  console.log('[runCucumberWithReport] Generating HTML report...');
  const reportRun = spawnSync('npx', ['ts-node', 'src/report/custom/report.ts'], {
    stdio: 'inherit',
    shell: true,
  });

  if (reportRun.status !== 0) {
    console.error('[runCucumberWithReport] Report generation failed.');
  }

  process.exit(testRun.status ?? 1);
}

run();
