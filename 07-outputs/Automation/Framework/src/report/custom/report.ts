/* eslint-disable no-console */
import * as report from 'multiple-cucumber-html-reporter';
import * as path from 'path';

/**
 * posttest script — drives the enhanced multiple-cucumber-html-reporter output
 * from the raw test-results/cucumber-report.json produced by config/cucumber.js.
 */
function generateReport(): void {
  report.generate({
    jsonDir: 'test-results',
    reportPath: 'test-results/html',
    metadata: {
      browser: {
        name: process.env.BROWSER ?? 'chromium',
        version: 'latest',
      },
      device: 'Local test machine',
      platform: {
        name: process.platform,
        version: process.version,
      },
    },
    customData: {
      title: 'Run Info',
      data: [
        { label: 'Project', value: 'RanchOps Pro (IGZ Marquis Hunting App)' },
        { label: 'Environment', value: process.env.ENV ?? 'DEV' },
        { label: 'Execution Start Time', value: new Date().toISOString() },
      ],
    },
  });

  console.log(`[report] HTML report generated at ${path.resolve('test-results/html/index.html')}`);
}

try {
  generateReport();
} catch (error) {
  console.error('[report] Failed to generate HTML report:', error);
  process.exit(1);
}
