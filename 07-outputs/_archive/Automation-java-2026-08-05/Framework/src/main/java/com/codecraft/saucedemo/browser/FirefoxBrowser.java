package com.codecraft.saucedemo.browser;

import com.codecraft.saucedemo.core.IBrowser;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class FirefoxBrowser implements IBrowser {
    @Override
    public Browser launch(Playwright playwright, boolean headless) {
        return playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(headless));
    }
}
