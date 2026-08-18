package com.codecraft.wdiodemoapp.WebviewTests;

import com.codecraft.wdiodemoapp.FrameWork.TestBase;
import com.codecraft.wdiodemoapp.Pages;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebviewTests extends TestBase {

    @Test(description = "TC-WEB-001: WebView screen loads webdriver.io", groups = {"smoke", "regression"})
    public void verifyWebviewScreenLoads() {
        Pages.NavigationPage().goToWebviewTab();
        Assert.assertTrue(Pages.WebviewPage().isWebViewDisplayed(), "WebView element should be displayed on the Webview screen");
    }

    @Test(description = "TC-WEB-002: Appium switches context from NATIVE_APP to WEBVIEW", groups = {"regression"})
    public void verifySwitchToWebviewContext() {
        Pages.NavigationPage().goToWebviewTab();
        Assert.assertTrue(Pages.WebviewPage().isWebViewDisplayed());
        Assert.assertTrue(Pages.WebviewPage().webviewContextIsAvailable(), "A WEBVIEW_* context should be available");

        String webviewContext = Pages.WebviewPage().switchToWebviewContext();
        Assert.assertTrue(webviewContext.startsWith("WEBVIEW"), "Should have switched into a WEBVIEW context");
        Assert.assertEquals(Pages.WebviewPage().getCurrentContext(), webviewContext);
    }

    @Test(description = "TC-WEB-003: Switch back to native context", groups = {"regression"})
    public void verifySwitchBackToNativeContext() {
        Pages.NavigationPage().goToWebviewTab();
        Pages.WebviewPage().switchToWebviewContext();
        Pages.WebviewPage().switchToNativeContext();
        Assert.assertEquals(Pages.WebviewPage().getCurrentContext(), "NATIVE_APP",
                "Should have switched back to the native context");
        // Confirm native interaction still works post-switch
        Pages.NavigationPage().goToHomeTab();
        Assert.assertTrue(Pages.HomePage().isHomeScreenDisplayed());
    }
}
