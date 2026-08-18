package com.codecraft.wdiodemoapp.Swipe;

import com.codecraft.wdiodemoapp.Utils.Object_Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class SwipePageObjectRepository extends Object_Base {

    public SwipePageObjectRepository(AppiumDriver driver) {
        super(driver);
    }

    @AndroidFindBy(accessibility = "Swipe-screen")
    public WebElement swipeScreen;

    // Plain `id=` (AppiumBy.id) auto-prefixes the current app package when the resource-id has
    // no colon, which breaks these deliberately unprefixed React Native resource-ids — use xpath
    // to match the literal value instead (found live: resource-id="Carousel", no package prefix).
    @AndroidFindBy(xpath = "//*[@resource-id='Carousel']")
    public WebElement carousel;

    @AndroidFindBy(xpath = "//*[@resource-id='__CAROUSEL_ITEM_0__']")
    public WebElement carouselItem0;

    @AndroidFindBy(xpath = "//*[@resource-id='__CAROUSEL_ITEM_1__']")
    public WebElement carouselItem1;
}
