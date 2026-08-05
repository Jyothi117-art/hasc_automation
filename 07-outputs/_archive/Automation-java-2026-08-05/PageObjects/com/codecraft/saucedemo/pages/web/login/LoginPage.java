package com.codecraft.saucedemo.pages.web.login;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.base.ILocator;
import com.microsoft.playwright.Page;
import lombok.Getter;
import lombok.experimental.Accessors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Module: Authentication — https://www.saucedemo.com/
 * Locators are the REAL, documented selectors from RequirementAnalysis.md §12
 * (source: SauceDemo_Understanding_Document-ClaudeCode.docx Section 6).
 */
public class LoginPage extends BasePage {

    private static final Logger log = LogManager.getLogger(LoginPage.class);

    public LoginPage(Page page) {
        super(page);
    }

    /*
     * Locators
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator usernameInput = $("Username Input", page.locator("#user-name"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator passwordInput = $("Password Input", page.locator("#password"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator loginButton = $("Login Button", page.locator("#login-button"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator errorMessageBanner = $("Error Message Banner", page.locator(".error-message-container"));

    /*
     * Validations
     */

    public boolean isErrorVisible() {
        return errorMessageBanner().isVisible();
    }

    public String errorText() {
        return errorMessageBanner().textContent();
    }

    public boolean isOnInventoryPage() {
        return page.url().contains("/inventory.html");
    }

    /*
     * Page Actions
     */

    public LoginPage enterUsername(String username) {
        log.info("Entering username: {}", username);
        usernameInput().fill(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput().fill(password);
        return this;
    }

    public void clickLogin() {
        loginButton().click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
