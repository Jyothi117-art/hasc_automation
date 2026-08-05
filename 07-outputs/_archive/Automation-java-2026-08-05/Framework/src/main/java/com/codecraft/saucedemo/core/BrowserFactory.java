package com.codecraft.saucedemo.core;

import com.codecraft.saucedemo.browser.BrowserName;
import com.codecraft.saucedemo.browser.ChromeBrowser;
import com.codecraft.saucedemo.browser.EdgeBrowser;
import com.codecraft.saucedemo.browser.FirefoxBrowser;
import com.codecraft.saucedemo.browser.WebkitBrowser;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;

/**
 * Selects and launches the configured browser. Per playwright-java-standards.md
 * "Browser & Page Lifecycle Standards".
 */
public final class BrowserFactory {

    private BrowserFactory() {
    }

    public static Browser launch(Playwright playwright, String browserName, boolean headless) {
        IBrowser browser = resolve(browserName);
        return browser.launch(playwright, headless);
    }

    private static IBrowser resolve(String browserName) {
        BrowserName name = BrowserName.valueOf(browserName.toUpperCase());
        return switch (name) {
            case CHROME -> new ChromeBrowser();
            case EDGE -> new EdgeBrowser();
            case FIREFOX -> new FirefoxBrowser();
            case WEBKIT -> new WebkitBrowser();
        };
    }
}
