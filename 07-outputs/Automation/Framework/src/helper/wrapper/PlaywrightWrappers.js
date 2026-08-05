const { expect } = require("@playwright/test");

/**
 * Shared action helper composed by every page object. Per playwright-javascript-standards.md
 * "Page Object Standards" — all navigation/interaction primitives live here, never duplicated per page.
 */
class PlaywrightWrapper {
    constructor(page, logger) {
        this.page = page;
        this.logger = logger;
    }

    async waitForElement(locator) {
        const element = this.page.locator(locator);
        await element.waitFor({ state: "visible" });
        return element;
    }

    async goto(path) {
        const baseUrl = process.env.BASEURL;
        if (!baseUrl) {
            throw new Error("BASEURL is undefined. Check your .env.<ENV> file and dotenv.config().");
        }
        const url = new URL(path, baseUrl).toString();
        const response = await this.page.goto(url, { waitUntil: "domcontentloaded", timeout: 60000 });
        if (!response || !response.ok()) {
            throw new Error(`Navigation failed: ${response ? response.status() : "NA"} for URL: ${url}`);
        }
    }

    async waitAndClick(locator, objName = "") {
        const element = await this.waitForElement(locator);
        await element.click();
        this.logger.info(`Clicked on element: ${objName || locator}`);
    }

    async typeText(locator, text, objName = "") {
        const element = await this.waitForElement(locator);
        await element.fill(text);
        this.logger.info(`Typed '${text}' into: ${objName || locator}`);
    }

    async typePassword(locator, text, objName = "") {
        const element = await this.waitForElement(locator);
        await element.fill(text);
        this.logger.info(`Typed password into: ${objName || locator}`);
    }

    async selectOption(locator, label, objName = "") {
        const element = await this.waitForElement(locator);
        await element.selectOption({ label });
        this.logger.info(`Selected '${label}' on: ${objName || locator}`);
    }

    async waitForURL(expectedUrlPattern, timeout = 15000) {
        await expect(this.page).toHaveURL(expectedUrlPattern, { timeout });
    }

    async textContent(locator) {
        const element = await this.waitForElement(locator);
        return element.textContent();
    }

    async isVisible(locator) {
        return this.page.locator(locator).isVisible();
    }

    async isEnabled(locator) {
        return this.page.locator(locator).isEnabled();
    }

    async count(locator) {
        return this.page.locator(locator).count();
    }

    async allTextContents(locator) {
        return this.page.locator(locator).allTextContents();
    }

    async clickFirst(locator, objName = "") {
        await this.page.locator(locator).first().click();
        this.logger.info(`Clicked first match of: ${objName || locator}`);
    }

    async filterByText(locator, text) {
        return this.page.locator(locator).filter({ hasText: text });
    }

    async goBack() {
        await this.page.goBack();
    }
}

module.exports = PlaywrightWrapper;
