package com.codecraft.saucedemo.base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Paths;
import java.time.Instant;

/**
 * Base class for every Page Object. Per 03-standards/playwright-java-standards.md,
 * concrete Page Objects declare: {@code public <Module>Page(Page page) { super(page); }}
 * and never expose a raw {@code Locator} field — always wrap via {@code $()}.
 */
public abstract class BasePage {

    protected final Page page;
    private static final Logger log = LogManager.getLogger(BasePage.class);

    protected BasePage(Page page) {
        this.page = page;
    }

    protected ILocator $(String name, Locator locator) {
        return new PlaywrightLocator(name, locator);
    }

    protected void navigate(String url) {
        log.info("Navigating to {}", url);
        page.navigate(url);
    }

    protected void waitForUrlContains(String fragment) {
        page.waitForURL(url -> url.contains(fragment));
    }

    protected void screenshot(String name) {
        String path = String.format("target/screenshots/%s_%d.png", name, Instant.now().toEpochMilli());
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)));
        log.info("Screenshot captured: {}", path);
    }

    protected void acceptDialog() {
        page.onDialog(dialog -> dialog.accept());
    }

    protected void dismissDialog() {
        page.onDialog(dialog -> dialog.dismiss());
    }

    public Page rawPage() {
        return page;
    }
}
