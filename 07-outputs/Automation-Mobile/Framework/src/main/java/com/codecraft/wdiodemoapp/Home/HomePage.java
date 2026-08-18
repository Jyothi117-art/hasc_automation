package com.codecraft.wdiodemoapp.Home;

import com.codecraft.wdiodemoapp.Utils.Base;
import com.codecraft.wdiodemoapp.Utils.DriverFactory;
import org.openqa.selenium.By;

public class HomePage extends Base {

    private final HomePageObjectRepository repo;

    public HomePage() {
        repo = new HomePageObjectRepository(DriverFactory.getDriverForFramework());
    }

    public boolean isHomeScreenDisplayed() {
        waitUntilElementIsVisible(repo.homeScreen);
        return isElementVisible(repo.homeScreen);
    }

    public boolean isIntroductoryContentDisplayed() {
        return !driver.findElements(By.xpath("//*[@text='WEBDRIVER']")).isEmpty()
                && !driver.findElements(By.xpath("//*[contains(@text,'Demo app for the appium-boilerplate')]")).isEmpty();
    }
}
