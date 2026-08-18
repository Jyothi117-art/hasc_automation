package com.codecraft.wdiodemoapp.Login;

import com.codecraft.wdiodemoapp.Utils.Object_Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class LoginPageObjectRepository extends Object_Base {

    public LoginPageObjectRepository(AppiumDriver driver) {
        super(driver);
    }

    @AndroidFindBy(accessibility = "Login-screen")
    public WebElement loginScreen;

    @AndroidFindBy(accessibility = "input-email")
    public WebElement inputEmail;

    @AndroidFindBy(accessibility = "input-password")
    public WebElement inputPassword;

    @AndroidFindBy(accessibility = "button-LOGIN")
    public WebElement loginButton;

    @AndroidFindBy(accessibility = "button-login-container")
    public WebElement loginTabToggle;

    @AndroidFindBy(accessibility = "button-sign-up-container")
    public WebElement signUpTabToggle;

    @AndroidFindBy(id = "com.wdiodemoapp:id/alert_title")
    public WebElement alertTitle;

    @AndroidFindBy(id = "android:id/message")
    public WebElement alertMessage;

    @AndroidFindBy(id = "android:id/button1")
    public WebElement alertOkButton;
}
