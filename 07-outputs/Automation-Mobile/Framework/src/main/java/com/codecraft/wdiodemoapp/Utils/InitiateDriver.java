package com.codecraft.wdiodemoapp.Utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/**
 * Local-only Android driver bootstrap for the WebdriverIO Native Demo App.
 * BrowserStack/iOS/Flutter paths from the reference framework are intentionally
 * out of scope for this engagement (see AutomationSummary.md).
 */
public class InitiateDriver {

    private static final Logger logger = LogManager.getLogger(InitiateDriver.class);
    private static InitiateDriver instance;
    private AndroidDriver androidDriver;

    private InitiateDriver() {
    }

    public static InitiateDriver getInstance() {
        if (instance == null) {
            instance = new InitiateDriver();
        }
        return instance;
    }

    public void createDriver() {
        Map<String, String> config = PropertyReader.getInstance().getPropValues("config.properties");

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(config.getOrDefault("DeviceName", "Android Emulator"));
        options.setAppPackage(config.get("AndroidAppPackage"));
        options.setAppActivity(config.get("AndroidAppActivity"));
        options.setCapability("appium:autoGrantPermissions", true);
        options.setCapability("appium:newCommandTimeout", 180);
        // Each test method starts a new session; force a genuine activity restart (not just
        // "bring existing process to foreground") so navigation state (e.g. an open side menu)
        // never leaks from the previous test into this one.
        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:shouldTerminateApp", true);
        options.setNoReset(true);

        try {
            String serverUrl = config.getOrDefault("SeverAddress", "http://127.0.0.1:4723");
            logger.info("Connecting to Appium server at {}", serverUrl);
            androidDriver = new AndroidDriver(new URL(serverUrl), options);
            androidDriver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(2));
            DriverFactory.setDriverForFramework(androidDriver);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL", e);
        }
    }

    public AndroidDriver getAppiumDriver() {
        if (androidDriver == null) {
            throw new RuntimeException("Driver has not been instantiated");
        }
        return androidDriver;
    }

    public void quitDriver() {
        if (androidDriver != null) {
            androidDriver.quit();
        }
    }
}
