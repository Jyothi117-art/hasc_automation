package com.codecraft.wdiodemoapp.Forms;

import com.codecraft.wdiodemoapp.Utils.Base;
import com.codecraft.wdiodemoapp.Utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FormsPage extends Base {

    private final FormsPageObjectRepository repo;

    public FormsPage() {
        repo = new FormsPageObjectRepository(DriverFactory.getDriverForFramework());
    }

    public boolean isFormsScreenDisplayed() {
        waitUntilElementIsVisible(repo.formsScreen);
        return isElementVisible(repo.formsScreen);
    }

    public void typeText(String text) {
        waitUntilElementIsVisible(repo.textInput);
        repo.textInput.clear();
        repo.textInput.sendKeys(text);
        hideKeyboard();
    }

    public String getTypedResult() {
        waitUntilElementIsVisible(repo.textInputResult);
        return repo.textInputResult.getText();
    }

    public boolean isSwitchOn() {
        return repo.switchControl.getAttribute("checked").equalsIgnoreCase("true");
    }

    public void toggleSwitch() {
        waitUntilElementIsClickable(repo.switchControl);
        repo.switchControl.click();
    }

    public String getSwitchText() {
        return repo.switchText.getText();
    }

    public void openDropdown() {
        waitUntilElementIsClickable(repo.dropdown);
        repo.dropdown.click();
    }

    public void selectDropdownOption(String optionText) {
        openDropdown();
        WebElement option = driver.findElement(By.xpath("//*[@text='" + optionText + "']"));
        waitUntilElementIsClickable(option);
        option.click();
    }

    public String getDropdownValue() {
        return repo.dropdownValue.getText();
    }

    public void tapActiveButton() {
        waitUntilElementIsClickable(repo.buttonActive);
        repo.buttonActive.click();
    }

    public void tapInactiveButton() {
        waitUntilElementIsClickable(repo.buttonInactive);
        repo.buttonInactive.click();
    }
}
