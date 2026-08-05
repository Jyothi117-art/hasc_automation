package com.codecraft.saucedemo.browser;

import com.codecraft.saucedemo.core.IBrowser;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class ChromeBrowser implements IBrowser {
    @Override
    public Browser launch(Playwright playwright, boolean headless) {
        return playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless).setChannel("chrome"));
    }
}
