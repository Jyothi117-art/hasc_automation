package com.codecraft.wdiodemoapp.Drag;

import com.codecraft.wdiodemoapp.Utils.Object_Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class DragPageObjectRepository extends Object_Base {

    public DragPageObjectRepository(AppiumDriver driver) {
        super(driver);
    }

    @AndroidFindBy(accessibility = "Drag-drop-screen")
    public WebElement dragScreen;

    @AndroidFindBy(accessibility = "renew")
    public WebElement renewButton;

    @AndroidFindBy(accessibility = "button-Retry")
    public WebElement retryButton;

    // Puzzle piece/slot ids follow the pattern {l|c|r}{1|2|3} (3x3 grid),
    // located dynamically in DragPage via By.xpath(contains(@content-desc,...))
}
