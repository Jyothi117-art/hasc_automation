package com.codecraft.wdiodemoapp.Login;

import com.codecraft.wdiodemoapp.Utils.Base;
import com.codecraft.wdiodemoapp.Utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage extends Base {

    private final LoginPageObjectRepository repo;

    public LoginPage() {
        repo = new LoginPageObjectRepository(DriverFactory.getDriverForFramework());
    }

    public boolean isLoginScreenDisplayed() {
        waitUntilElementIsVisible(repo.loginScreen);
        return isElementVisible(repo.loginScreen);
    }

    public void enterEmail(String email) {
        waitUntilElementIsVisible(repo.inputEmail);
        repo.inputEmail.clear();
        repo.inputEmail.sendKeys(email);
        hideKeyboard();
    }

    public void enterPassword(String password) {
        waitUntilElementIsVisible(repo.inputPassword);
        repo.inputPassword.clear();
        repo.inputPassword.sendKeys(password);
        hideKeyboard();
    }

    public void tapLoginButton() {
        waitUntilElementIsClickable(repo.loginButton);
        repo.loginButton.click();
    }

    public void openSignUpTab() {
        waitUntilElementIsClickable(repo.signUpTabToggle);
        repo.signUpTabToggle.click();
    }

    public void openLoginTab() {
        waitUntilElementIsClickable(repo.loginTabToggle);
        repo.loginTabToggle.click();
    }

    public boolean isSuccessAlertDisplayed() {
        try {
            waitUntilElementIsVisible(repo.alertTitle);
            return repo.alertTitle.getText().equalsIgnoreCase("Success")
                    && repo.alertMessage.getText().toLowerCase().contains("logged in");
        } catch (Exception e) {
            return false;
        }
    }

    public void dismissAlert() {
        waitUntilElementIsClickable(repo.alertOkButton);
        repo.alertOkButton.click();
    }

    public boolean isValidationMessageDisplayed(String partialText) {
        try {
            List<WebElement> matches = driver.findElements(
                    By.xpath("//*[contains(@text,'" + partialText + "')]"));
            return !matches.isEmpty();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
