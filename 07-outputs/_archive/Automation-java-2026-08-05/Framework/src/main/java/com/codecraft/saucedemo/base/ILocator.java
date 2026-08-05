package com.codecraft.saucedemo.base;

/**
 * Locator abstraction wrapping a raw Playwright {@code Locator} so Page Objects
 * never expose the driver type directly. Per 03-standards/playwright-java-standards.md
 * "BasePage Standards" — every Page Object locator is declared via {@code $()}.
 */
public interface ILocator {

    String name();

    void click();

    void fill(String text);

    void selectOption(String label);

    String textContent();

    boolean isVisible();

    boolean isEnabled();

    void check();

    com.microsoft.playwright.Locator raw();
}
