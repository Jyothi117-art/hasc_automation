package com.codecraft.saucedemo.base;

import com.microsoft.playwright.Locator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Default {@link ILocator} implementation wrapping {@code com.microsoft.playwright.Locator}.
 */
public class PlaywrightLocator implements ILocator {

    private static final Logger log = LogManager.getLogger(PlaywrightLocator.class);

    private final String name;
    private final Locator locator;

    public PlaywrightLocator(String name, Locator locator) {
        this.name = name;
        this.locator = locator;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public void click() {
        log.info("Clicking [{}]", name);
        locator.click();
    }

    @Override
    public void fill(String text) {
        log.info("Filling [{}] with '{}'", name, text);
        locator.fill(text);
    }

    @Override
    public void selectOption(String label) {
        log.info("Selecting option '{}' on [{}]", label, name);
        locator.selectOption(new com.microsoft.playwright.options.SelectOption().setLabel(label));
    }

    @Override
    public String textContent() {
        return locator.textContent();
    }

    @Override
    public boolean isVisible() {
        return locator.isVisible();
    }

    @Override
    public boolean isEnabled() {
        return locator.isEnabled();
    }

    @Override
    public void check() {
        locator.check();
    }

    @Override
    public com.microsoft.playwright.Locator raw() {
        return locator;
    }
}
