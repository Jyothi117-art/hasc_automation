package com.codecraft.saucedemo.base;

import com.codecraft.saucedemo.config.ConfigurationManager;
import com.codecraft.saucedemo.core.BrowserManager;
import com.codecraft.saucedemo.core.PageManager;
import com.codecraft.saucedemo.reports.ExtentReportManager;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.ITestResult;

/**
 * TestNG lifecycle base class. Every test class extends this.
 * Per 03-standards/playwright-java-standards.md "Browser & Page Lifecycle Standards".
 */
public abstract class BaseTest {

    private static final Logger log = LogManager.getLogger(BaseTest.class);
    protected static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    protected static final BrowserManager browserManager = new BrowserManager();

    @BeforeSuite(alwaysRun = true)
    @Parameters({"env"})
    public void beforeSuite(@Optional("prod") String env) {
        System.setProperty("env", env);
        ExtentReportManager.initReport();
        log.info("Suite starting against env={}, baseUrl={}", env, ConfigurationManager.config().baseUrl());
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeTest(java.lang.reflect.Method method) {
        playwright.set(Playwright.create());
        Page page = browserManager.createBrowserPage(playwright.get());
        PageManager.setMainPage(page);
        ExtentReportManager.startTest(method.getDeclaringClass().getSimpleName(), method.getName());
        navigateToBaseUrl(page);
    }

    private void navigateToBaseUrl(Page page) {
        page.navigate(ConfigurationManager.config().baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void afterTest(ITestResult result) {
        Page page = PageManager.getPage();
        if (!result.isSuccess() && page != null) {
            String name = result.getMethod().getMethodName();
            page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("target/screenshots/" + name + "_failure.png")));
        }
        browserManager.destroyBrowserPage(page);
        if (playwright.get() != null) {
            playwright.get().close();
        }
        ExtentReportManager.endTest(result);
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        ExtentReportManager.flush();
    }
}
