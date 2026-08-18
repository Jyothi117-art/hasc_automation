package com.codecraft.wdiodemoapp.Forms;

import com.codecraft.wdiodemoapp.Utils.Object_Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class FormsPageObjectRepository extends Object_Base {

    public FormsPageObjectRepository(AppiumDriver driver) {
        super(driver);
    }

    @AndroidFindBy(accessibility = "Forms-screen")
    public WebElement formsScreen;

    @AndroidFindBy(accessibility = "text-input")
    public WebElement textInput;

    @AndroidFindBy(accessibility = "input-text-result")
    public WebElement textInputResult;

    @AndroidFindBy(accessibility = "switch")
    public WebElement switchControl;

    @AndroidFindBy(accessibility = "switch-text")
    public WebElement switchText;

    @AndroidFindBy(accessibility = "Dropdown")
    public WebElement dropdown;

    // Plain `id=` auto-prefixes the app package when the resource-id has no colon, which breaks
    // this deliberately unprefixed value — use xpath to match it literally instead.
    @AndroidFindBy(xpath = "//*[@resource-id='text_input']")
    public WebElement dropdownValue;

    @AndroidFindBy(accessibility = "button-Active")
    public WebElement buttonActive;

    @AndroidFindBy(accessibility = "button-Inactive")
    public WebElement buttonInactive;
}
