import { Browser, chromium, firefox, webkit } from '@playwright/test';
import { ConfigurationManager, BrowserName } from '../config/ConfigurationManager';
import { logger } from '../utils/logger';

/**
 * Launches the browser named in ConfigurationManager.config().browser.
 * Supports: chromium, chrome, edge, firefox, webkit.
 */
export class BrowserFactory {
  public static async launch(): Promise<Browser> {
    const { browser: browserName, headless } = ConfigurationManager.config();
    logger.info(`Launching browser "${browserName}" (headless=${headless})`);

    switch (browserName as BrowserName) {
      case 'chromium':
        return chromium.launch({ headless });
      case 'chrome':
        return chromium.launch({ headless, channel: 'chrome' });
      case 'edge':
        return chromium.launch({ headless, channel: 'msedge' });
      case 'firefox':
        return firefox.launch({ headless });
      case 'webkit':
        return webkit.launch({ headless });
      default:
        throw new Error(`Unsupported browser "${browserName}". Supported: chromium, chrome, edge, firefox, webkit.`);
    }
  }
}
