import {
  AfterAll,
  AfterStep,
  Before,
  BeforeAll,
  BeforeStep,
  After,
  ITestCaseHookParameter,
  ITestStepHookParameter,
  Status,
  setDefaultTimeout,
} from '@cucumber/cucumber';

// Cucumber's own default hook/step timeout (5000ms) is far too short for real
// browser launches, page navigations, and login round trips. Without this, BeforeAll
// (which launches a shared browser and performs a one-time admin login for
// @authenticated storage-state capture) times out on every real run.
setDefaultTimeout(60 * 1000);
import { Browser, BrowserContext } from '@playwright/test';
import * as fs from 'fs-extra';
import { BrowserFactory } from './browser-factory';
import { saveAuthState, getAuthStatePath } from './auth-setup';
import { ScenarioContext } from '../utils/ScenarioContext';
import { HTMLSubStepLogger } from '../utils/htmlSubStepLogger';
import { logger } from '../utils/logger';
import { loadRowByKey, resolveDataFileTag, resolveKeyTag } from '../utils/CSVParser';
import { clearSoftAssertions, getSoftAssertionFailures } from '../utils/assert';
import { ApiFactory } from './api-factory';
import { HtmlEmailReport } from '../report/email-html/HtmlEmailReport';
import { ResultStore } from '../report/email-html/ResultStore';

let sharedBrowser: Browser;

/** Used by steps that need to create a fresh context with a cached per-role storage
 * state (see auth-setup.ts's getOrCreateRoleAuthState) instead of an interactive login. */
export function getSharedBrowser(): Browser {
  return sharedBrowser;
}

BeforeAll(async function () {
  logger.info('=== BeforeAll: launching shared browser ===');
  sharedBrowser = await BrowserFactory.launch();
  await saveAuthState(sharedBrowser);
});

Before(async function (this: ScenarioContext, scenario: ITestCaseHookParameter) {
  clearSoftAssertions();
  this.testData = {};
  this.logger = logger;
  this.subStepLogger = new HTMLSubStepLogger(scenario.pickle.name);
  this.apiFactory = new ApiFactory();

  const tags = scenario.pickle.tags.map((t) => t.name);
  const isAuthenticated = tags.includes('@authenticated');

  const contextOptions: Parameters<Browser['newContext']>[0] = {};
  if (isAuthenticated && (await fs.pathExists(getAuthStatePath()))) {
    contextOptions.storageState = getAuthStatePath();
  }

  this.context = (await sharedBrowser.newContext(contextOptions)) as BrowserContext;
  this.page = await this.context.newPage();

  const dataFileTag = resolveDataFileTag(tags);
  const keyTag = resolveKeyTag(tags);
  if (dataFileTag && keyTag) {
    this.testData = await loadRowByKey(dataFileTag, keyTag);
  }

  ResultStore.recordScenarioStart(scenario.pickle.name, tags);
});

BeforeStep(async function (this: ScenarioContext, step: ITestStepHookParameter) {
  const stepText = 'text' in step.pickleStep ? step.pickleStep.text : 'step';
  logger.info(`STEP START: ${stepText}`);
});

AfterStep(async function (this: ScenarioContext, step: ITestStepHookParameter) {
  const stepText = 'text' in step.pickleStep ? step.pickleStep.text : 'step';
  if (step.result?.status === Status.FAILED) {
    logger.error(`STEP FAILED: ${stepText}`);
    if (this.page) {
      const screenshot = await this.page.screenshot({ fullPage: true });
      this.attach(screenshot, 'image/png');
    }
  }
});

After(async function (this: ScenarioContext, scenario: ITestCaseHookParameter) {
  const softFailures = getSoftAssertionFailures();

  if (this.apiFactory) {
    await this.apiFactory.dispose();
  }
  if (this.context) {
    await this.context.close();
  }

  ResultStore.recordScenarioEnd(scenario.pickle.name, scenario.result?.status ?? Status.UNKNOWN);

  if (softFailures.length > 0) {
    throw new Error(`Soft assertion failures accumulated during scenario:\n${softFailures.join('\n')}`);
  }
});

AfterAll(async function () {
  if (sharedBrowser) {
    await sharedBrowser.close();
  }
  logger.info('=== AfterAll: generating HTML email report ===');
  await HtmlEmailReport.generate();
});
