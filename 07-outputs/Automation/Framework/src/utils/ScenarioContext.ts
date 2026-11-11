import { World, setWorldConstructor } from '@cucumber/cucumber';
import { APIRequestContext, BrowserContext, Page } from '@playwright/test';
import { Logger } from 'winston';
import { HTMLSubStepLogger } from './htmlSubStepLogger';
import { ApiFactory } from '../helper/api-factory';
import { LoginPage } from '../../../PageObjects/login.page';
import { SuperAdminPage } from '../../../PageObjects/super-admin.page';
import { RanchPage } from '../../../PageObjects/ranch.page';
import { InvoicePage } from '../../../PageObjects/invoice.page';
import { WaiverPage } from '../../../PageObjects/waiver.page';
import { DashboardPage } from '../../../PageObjects/dashboard.page';
import { BookingPage } from '../../../PageObjects/booking.page';
import { GuestPage } from '../../../PageObjects/guest.page';
import { PlatformPage } from '../../../PageObjects/platform.page';
import { StaffPage } from '../../../PageObjects/staff.page';
import { HarvestPage } from '../../../PageObjects/harvest.page';
import { GuidePortalPage } from '../../../PageObjects/guide-portal.page';

/**
 * Cucumber World — the single source of per-scenario state.
 * No global singletons here, enabling safe parallel execution.
 *
 * Page objects are registered as lazy getters (see
 * 03-standards/playwright-typescript-standards.md's "ScenarioContext (Cucumber World) Standards"
 * section). None are registered yet in this scaffold — Phase 1 generates only
 * src/pages/base.page.ts. Module-specific page objects are added in Phase 2
 * (Playwright Agent), each wired in here as:
 *
 *   import { OrdersPage } from '../pages/orders.page';
 *
 *   private _ordersPage?: OrdersPage;
 *   get ordersPage(): OrdersPage {
 *     if (!this._ordersPage) this._ordersPage = new OrdersPage(this.page, this.subStepLogger);
 *     return this._ordersPage;
 *   }
 *
 * Never instantiate a page object directly in a step file — always via this World.
 */
export class ScenarioContext extends World {
  page!: Page;
  context?: BrowserContext;
  logger!: Logger;
  subStepLogger!: HTMLSubStepLogger;
  apiFactory?: ApiFactory;
  api?: APIRequestContext;
  testData: Record<string, unknown> = {};

  // ==================== Page Object Getters (registered in Phase 2) ====================

  // --- INVOICE / WAIVER / DASH cluster (playwright-typescript-agent) ---

  private _invoicePage?: InvoicePage;
  get invoicePage(): InvoicePage {
    if (!this._invoicePage) this._invoicePage = new InvoicePage(this.page, this.subStepLogger);
    return this._invoicePage;
  }

  private _waiverPage?: WaiverPage;
  get waiverPage(): WaiverPage {
    if (!this._waiverPage) this._waiverPage = new WaiverPage(this.page, this.subStepLogger);
    return this._waiverPage;
  }

  private _dashboardPage?: DashboardPage;
  get dashboardPage(): DashboardPage {
    if (!this._dashboardPage) this._dashboardPage = new DashboardPage(this.page, this.subStepLogger);
    return this._dashboardPage;
  }

  // --- AUTH / SA / RANCH cluster (playwright-typescript-agent) ---

  private _loginPage?: LoginPage;
  get loginPage(): LoginPage {
    if (!this._loginPage) this._loginPage = new LoginPage(this.page, this.subStepLogger);
    return this._loginPage;
  }

  private _superAdminPage?: SuperAdminPage;
  get superAdminPage(): SuperAdminPage {
    if (!this._superAdminPage) this._superAdminPage = new SuperAdminPage(this.page, this.subStepLogger);
    return this._superAdminPage;
  }

  private _ranchPage?: RanchPage;
  get ranchPage(): RanchPage {
    if (!this._ranchPage) this._ranchPage = new RanchPage(this.page, this.subStepLogger);
    return this._ranchPage;
  }

  // --- BOOK / GUEST / PLATFORM cluster (playwright-typescript-agent) ---

  private _bookingPage?: BookingPage;
  get bookingPage(): BookingPage {
    if (!this._bookingPage) this._bookingPage = new BookingPage(this.page, this.subStepLogger);
    return this._bookingPage;
  }

  private _guestPage?: GuestPage;
  get guestPage(): GuestPage {
    if (!this._guestPage) this._guestPage = new GuestPage(this.page, this.subStepLogger);
    return this._guestPage;
  }

  private _platformPage?: PlatformPage;
  get platformPage(): PlatformPage {
    if (!this._platformPage) this._platformPage = new PlatformPage(this.page, this.subStepLogger);
    return this._platformPage;
  }

  // --- STAFF / HARVEST / GUIDE cluster (playwright-typescript-agent) ---

  private _staffPage?: StaffPage;
  get staffPage(): StaffPage {
    if (!this._staffPage) this._staffPage = new StaffPage(this.page, this.subStepLogger);
    return this._staffPage;
  }

  private _harvestPage?: HarvestPage;
  get harvestPage(): HarvestPage {
    if (!this._harvestPage) this._harvestPage = new HarvestPage(this.page, this.subStepLogger);
    return this._harvestPage;
  }

  private _guidePortalPage?: GuidePortalPage;
  get guidePortalPage(): GuidePortalPage {
    if (!this._guidePortalPage) this._guidePortalPage = new GuidePortalPage(this.page, this.subStepLogger);
    return this._guidePortalPage;
  }
}

setWorldConstructor(ScenarioContext);
