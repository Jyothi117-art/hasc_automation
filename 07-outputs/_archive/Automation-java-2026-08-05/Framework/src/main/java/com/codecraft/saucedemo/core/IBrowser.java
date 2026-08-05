package com.codecraft.saucedemo.core;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;

public interface IBrowser {
    Browser launch(Playwright playwright, boolean headless);
}
