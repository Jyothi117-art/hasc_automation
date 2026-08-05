package com.codecraft.saucedemo.pages.web.menu;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.base.ILocator;
import com.microsoft.playwright.Page;
import lombok.Getter;
import lombok.experimental.Accessors;

/**
 * Module: Navigation / Hamburger Menu.
 *
 * NOTE: #logout_sidebar_link and #reset_sidebar_link are directly documented in
 * RequirementAnalysis.md §12 (docx locator table). #inventory_sidebar_link and
 * #about_sidebar_link are NOT in that table — they follow the same
 * "&lt;page&gt;_sidebar_link" convention and are included based on the app's known
 * public structure, but should be verified against the live DOM before relying
 * on them, since they were not explicitly confirmed by either source PRD.
 */
public class MenuPage extends BasePage {

    public MenuPage(Page page) {
        super(page);
    }

    /*
     * Locators
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator menuButton = $("Hamburger Menu Button", page.locator("#react-burger-menu-btn"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator allItemsLink = $("All Items Link", page.locator("#inventory_sidebar_link"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator aboutLink = $("About Link", page.locator("#about_sidebar_link"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator logoutLink = $("Logout Link", page.locator("#logout_sidebar_link"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator resetAppStateLink = $("Reset App State Link", page.locator("#reset_sidebar_link"));

    /*
     * Validations
     */

    public boolean areMenuLinksVisible() {
        return allItemsLink().isVisible() && aboutLink().isVisible()
                && logoutLink().isVisible() && resetAppStateLink().isVisible();
    }

    public boolean isOnLoginPage() {
        return "https://www.saucedemo.com/".equals(page.url());
    }

    /*
     * Page Actions
     */

    public MenuPage open() {
        menuButton().click();
        return this;
    }

    public void clickAllItems() {
        allItemsLink().click();
    }

    public void clickAbout() {
        aboutLink().click();
    }

    public void logout() {
        logoutLink().click();
    }

    public void resetAppState() {
        resetAppStateLink().click();
    }
}
