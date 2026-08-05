package com.codecraft.saucedemo.core;

public interface IBrowserManager<T> {
    T createBrowserPage(com.microsoft.playwright.Playwright playwright);

    void destroyBrowserPage(T page);
}
