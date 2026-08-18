package com.codecraft.wdiodemoapp.Webview;

import com.codecraft.wdiodemoapp.Utils.Base;
import com.codecraft.wdiodemoapp.Utils.DriverFactory;

import java.util.List;
import java.util.Set;

public class WebviewPage extends Base {

    private final WebviewPageObjectRepository repo;

    public WebviewPage() {
        repo = new WebviewPageObjectRepository(DriverFactory.getDriverForFramework());
    }

    public boolean isWebViewDisplayed() {
        waitUntilElementIsVisible(repo.webView);
        return isElementVisible(repo.webView);
    }

    public boolean webviewContextIsAvailable() {
        List<String> contexts = getContexts();
        return contexts.stream().anyMatch(c -> c.startsWith("WEBVIEW"));
    }

    public String switchToWebviewContext() {
        String webviewContext = getContexts().stream()
                .filter(c -> c.startsWith("WEBVIEW"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No WEBVIEW context available"));
        switchToContext(webviewContext);
        return webviewContext;
    }

    public void switchToNativeContext() {
        switchToContext("NATIVE_APP");
    }

    public String getCurrentContext() {
        return ((io.appium.java_client.android.AndroidDriver) driver).getContext();
    }
}
