package com.codecraft.wdiodemoapp.LoginTests;

import com.codecraft.wdiodemoapp.FrameWork.TestBase;
import com.codecraft.wdiodemoapp.Pages;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends TestBase {

    @Test(description = "TC-AUTH-001: Login screen renders expected elements", groups = {"smoke", "regression"})
    public void verifyLoginScreenRendersExpectedElements() {
        Pages.NavigationPage().goToLoginTab();
        Assert.assertTrue(Pages.LoginPage().isLoginScreenDisplayed(), "Login screen should render");
    }

    @Test(description = "TC-AUTH-002: Valid credentials submit successfully", groups = {"smoke", "regression"})
    public void verifyValidCredentialsLoginSucceeds() {
        Pages.NavigationPage().goToLoginTab();
        Pages.LoginPage().enterEmail(Pages.LoginPage().generateRandomEmail());
        Pages.LoginPage().enterPassword("Passw0rd!");
        Pages.LoginPage().tapLoginButton();
        Assert.assertTrue(Pages.LoginPage().isSuccessAlertDisplayed(),
                "A native 'Success' / 'You are logged in!' alert should appear on valid submission");
        Pages.LoginPage().dismissAlert();
    }

    @Test(description = "TC-AUTH-003 (adjusted): Empty field submission shows inline validation messages "
            + "— actual app behavior is inline text ('Please enter a valid email address' / "
            + "'Please enter at least 8 characters'), not a popup alert as the source test case assumed; "
            + "verified live and corrected here.", groups = {"regression"})
    public void verifyEmptyFieldSubmissionShowsValidationMessages() {
        Pages.NavigationPage().goToLoginTab();
        Pages.LoginPage().tapLoginButton();
        Assert.assertTrue(Pages.LoginPage().isValidationMessageDisplayed("valid email address"),
                "Email validation message should be displayed for empty email field");
        Assert.assertTrue(Pages.LoginPage().isValidationMessageDisplayed("at least 8 characters"),
                "Password validation message should be displayed for empty password field");
    }

    @Test(description = "TC-AUTH-004: Invalid-format email shows validation message", groups = {"regression"})
    public void verifyInvalidFormatEmailShowsValidationMessage() {
        Pages.NavigationPage().goToLoginTab();
        Pages.LoginPage().enterEmail("not-an-email");
        Pages.LoginPage().enterPassword("Passw0rd!");
        Pages.LoginPage().tapLoginButton();
        Assert.assertTrue(Pages.LoginPage().isValidationMessageDisplayed("valid email address"),
                "Email validation message should be displayed for malformed email");
    }

    @Test(description = "TC-AUTH-006: Navigate to Sign Up tab from Login", groups = {"regression"})
    public void verifyNavigateToSignUpTab() {
        Pages.NavigationPage().goToLoginTab();
        Pages.LoginPage().openSignUpTab();
        Pages.LoginPage().openLoginTab();
        Assert.assertTrue(Pages.LoginPage().isLoginScreenDisplayed(),
                "Should be able to toggle back to the Login tab after visiting Sign Up");
    }
}
