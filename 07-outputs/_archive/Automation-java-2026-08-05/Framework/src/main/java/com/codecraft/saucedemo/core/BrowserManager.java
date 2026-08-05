package com.codecraft.saucedemo.core;

import com.codecraft.saucedemo.config.ConfigurationManager;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Creates one {@code BrowserContext}/{@code Page} per test thread.
 * Per playwright-java-standards.md "Browser & Page Lifecycle Standards".
 */
public class BrowserManager implements IBrowserManager<Page> {

    private static final Logger log = LogManager.getLogger(BrowserManager.class);
    private final ThreadLocal<Browser> browserThreadLocal = new ThreadLocal<>();
    private final ThreadLocal<BrowserContext> contextThreadLocal = new ThreadLocal<>();

    @Override
    public Page createBrowserPage(Playwright playwright) {
        var config = ConfigurationManager.config();
        Browser browser = BrowserFactory.launch(playwright, config.browser(), config.headless());
        browserThreadLocal.set(browser);

        BrowserContext context = browser.newContext();
        context.setDefaultTimeout(config.defaultTimeoutMs());
        context.setDefaultNavigationTimeout(config.navigationTimeoutMs());
        contextThreadLocal.set(context);

        log.info("Launched {} (headless={})", config.browser(), config.headless());
        return context.newPage();
    }

    @Override
    public void destroyBrowserPage(Page page) {
        if (page != null) {
            page.close();
        }
        BrowserContext context = contextThreadLocal.get();
        if (context != null) {
            context.close();
        }
        Browser browser = browserThreadLocal.get();
        if (browser != null) {
            browser.close();
        }
        browserThreadLocal.remove();
        contextThreadLocal.remove();
    }
}
