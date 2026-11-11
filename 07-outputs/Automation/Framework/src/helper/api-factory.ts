import { APIRequestContext, request } from '@playwright/test';
import { ConfigurationManager } from '../config/ConfigurationManager';
import { logger } from '../utils/logger';

/**
 * Builds a Playwright APIRequestContext with Authorization and X-ORG-ID headers.
 * Exposed on ScenarioContext as this.api / this.apiFactory.
 */
export class ApiFactory {
  private apiContext?: APIRequestContext;

  public async getContext(): Promise<APIRequestContext> {
    if (!this.apiContext) {
      const { apiBaseUrl, authToken, orgId } = ConfigurationManager.config();

      const extraHTTPHeaders: Record<string, string> = {
        'Content-Type': 'application/json',
      };
      if (authToken) extraHTTPHeaders.Authorization = `Bearer ${authToken}`;
      if (orgId) extraHTTPHeaders['X-ORG-ID'] = orgId;

      logger.info(`Creating API request context for baseURL=${apiBaseUrl}`);
      this.apiContext = await request.newContext({
        baseURL: apiBaseUrl,
        extraHTTPHeaders,
      });
    }
    return this.apiContext;
  }

  public async dispose(): Promise<void> {
    if (this.apiContext) {
      await this.apiContext.dispose();
      this.apiContext = undefined;
    }
  }
}
