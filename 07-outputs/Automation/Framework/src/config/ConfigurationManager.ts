import * as dotenv from 'dotenv';
import * as fs from 'fs';
import * as path from 'path';
import { getActiveEnv, getEnvFilePath, EnvName } from './env';

export type BrowserName = 'chromium' | 'chrome' | 'edge' | 'firefox' | 'webkit';

export interface AppConfig {
  env: EnvName;
  baseUrl: string;
  apiBaseUrl: string;
  authToken?: string;
  orgId?: string;
  browser: BrowserName;
  headless: boolean;
  defaultTimeout: number;
  navigationTimeout: number;
  authStatePath: string;
}

interface ConfigurationJson {
  browser: BrowserName;
  headless: boolean;
  defaultTimeout: number;
  navigationTimeout: number;
  authStatePath: string;
}

/**
 * Singleton configuration loader.
 * Loads resources/.env.<ENV> (selected via the ENV variable, default DEV)
 * merged with resources/configuration.json, and exposes a typed AppConfig.
 */
class ConfigurationManagerSingleton {
  private static instance: ConfigurationManagerSingleton;
  private appConfig!: AppConfig;
  private loaded = false;

  private constructor() {}

  public static getInstance(): ConfigurationManagerSingleton {
    if (!ConfigurationManagerSingleton.instance) {
      ConfigurationManagerSingleton.instance = new ConfigurationManagerSingleton();
    }
    return ConfigurationManagerSingleton.instance;
  }

  private loadConfigurationJson(): ConfigurationJson {
    const configPath = path.resolve(process.cwd(), 'resources', 'configuration.json');
    if (!fs.existsSync(configPath)) {
      throw new Error(`Missing resources/configuration.json at ${configPath}`);
    }
    return JSON.parse(fs.readFileSync(configPath, 'utf-8')) as ConfigurationJson;
  }

  private loadEnvFile(env: EnvName): void {
    const envFilePath = path.resolve(process.cwd(), getEnvFilePath(env));
    if (!fs.existsSync(envFilePath)) {
      throw new Error(
        `Missing environment file ${envFilePath}. Create resources/.env.${env} from the provided placeholder template.`,
      );
    }
    dotenv.config({ path: envFilePath, override: true });
  }

  public config(): AppConfig {
    if (!this.loaded) {
      const env = getActiveEnv();
      this.loadEnvFile(env);
      const fileConfig = this.loadConfigurationJson();

      this.appConfig = {
        env,
        baseUrl: process.env.BASE_URL ?? '',
        apiBaseUrl: process.env.API_BASE_URL ?? '',
        authToken: process.env.AUTH_TOKEN,
        orgId: process.env.ORG_ID,
        browser: (process.env.BROWSER as BrowserName) ?? fileConfig.browser,
        headless: process.env.HEADLESS ? process.env.HEADLESS === 'true' : fileConfig.headless,
        defaultTimeout: Number(process.env.DEFAULT_TIMEOUT ?? fileConfig.defaultTimeout),
        navigationTimeout: Number(process.env.NAVIGATION_TIMEOUT ?? fileConfig.navigationTimeout),
        authStatePath: process.env.AUTH_STATE_PATH ?? fileConfig.authStatePath,
      };

      if (!this.appConfig.baseUrl) {
        throw new Error(`BASE_URL is not set in resources/.env.${env}`);
      }

      this.loaded = true;
    }
    return this.appConfig;
  }

  /** Test-only helper to force a reload (e.g., after mutating process.env in a test). */
  public reset(): void {
    this.loaded = false;
  }
}

export const ConfigurationManager = ConfigurationManagerSingleton.getInstance();
