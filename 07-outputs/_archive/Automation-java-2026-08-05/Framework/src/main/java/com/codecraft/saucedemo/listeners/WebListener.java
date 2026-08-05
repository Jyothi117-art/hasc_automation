package com.codecraft.saucedemo.listeners;

import com.codecraft.saucedemo.core.PageManager;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Paths;

/**
 * Captures a screenshot on failure, in addition to the one BaseTest.afterTest already
 * takes, so it is available even if a listener ordering issue skips BaseTest's own capture.
 */
public class WebListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(WebListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            Page page = PageManager.getPage();
            if (page != null) {
                String name = result.getMethod().getMethodName();
                page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("target/screenshots/" + name + "_weblistener.png")));
            }
        } catch (Exception e) {
            log.warn("Could not capture failure screenshot: {}", e.getMessage());
        }
    }
}
