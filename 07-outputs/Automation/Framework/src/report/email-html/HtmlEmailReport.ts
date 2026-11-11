import * as fs from 'fs-extra';
import * as path from 'path';
import { ResultStore } from './ResultStore';
import { logger } from '../../utils/logger';

/**
 * Generates a self-contained HTML email summary of the run, written to
 * test-results/email-report.html. A CI/CD step (see .github/actions/email_notification)
 * attaches/sends this file via SMTP after the suite completes.
 */
export class HtmlEmailReport {
  public static async generate(): Promise<string> {
    const summary = ResultStore.getSummary();
    const results = ResultStore.getAll();
    const outputPath = path.resolve('test-results', 'email-report.html');

    const rows = results
      .map(
        (r) => `
        <tr>
          <td>${r.name}</td>
          <td>${r.tags.join(', ')}</td>
          <td style="color:${r.status === 'PASSED' ? 'green' : r.status === 'FAILED' ? 'red' : 'orange'}">${r.status}</td>
        </tr>`,
      )
      .join('');

    const html = `<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8" />
  <title>RanchOps Pro — Automation Run Summary</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 20px; color: #222; }
    h1 { font-size: 18px; }
    table { border-collapse: collapse; width: 100%; margin-top: 12px; }
    th, td { border: 1px solid #ddd; padding: 8px; text-align: left; font-size: 13px; }
    th { background-color: #f4f4f4; }
    .summary span { margin-right: 16px; font-weight: bold; }
  </style>
</head>
<body>
  <h1>RanchOps Pro (IGZ Marquis Hunting App) — Automation Run Summary</h1>
  <div class="summary">
    <span>Total: ${summary.total}</span>
    <span style="color:green">Passed: ${summary.passed}</span>
    <span style="color:red">Failed: ${summary.failed}</span>
    <span style="color:orange">Skipped: ${summary.skipped}</span>
  </div>
  <table>
    <thead>
      <tr><th>Scenario</th><th>Tags</th><th>Status</th></tr>
    </thead>
    <tbody>${rows}</tbody>
  </table>
</body>
</html>`;

    await fs.ensureDir(path.dirname(outputPath));
    await fs.writeFile(outputPath, html, 'utf-8');
    logger.info(`Email HTML report written to ${outputPath}`);
    return outputPath;
  }
}
