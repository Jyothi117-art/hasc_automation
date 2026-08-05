package com.codecraft.saucedemo.tests.login;

import com.codecraft.saucedemo.annotations.Regression;
import com.codecraft.saucedemo.annotations.Smoke;
import com.codecraft.saucedemo.annotations.TestDataSource;
import com.codecraft.saucedemo.base.BaseTest;
import com.codecraft.saucedemo.listeners.WebAnnotationTransformer;
import com.codecraft.saucedemo.reports.ExtentReportManager;
import com.codecraft.saucedemo.utils.AssertionUtil;
import com.codecraft.saucedemo.utils.TestDataArgumentsProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.lang.reflect.Method;
import java.util.Map;

import static com.codecraft.saucedemo.pages.PageFactory.loginPage;

/**
 * Module: Authentication — source: 07-outputs/TestCases/FunctionalTestCases.md
 * Target: https://www.saucedemo.com/ (live, public application)
 */
@Listeners({WebAnnotationTransformer.class})
public class LoginTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(LoginTest.class);
    private static final String CSV = "src/test/resources/testdata/login.csv";

    // TC_LOGIN_001
    @Test
    @Smoke
    @TestDataSource(value = CSV, type = "csv", key = "ValidLogin")
    public void validLoginRedirectsToInventory(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().isOnInventoryPage(), "User should be redirected to the Inventory page");
        ExtentReportManager.pass("Login successful, redirected to Inventory");
    }

    // TC_LOGIN_002
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "LockedOutLogin")
    public void lockedOutUserIsBlocked(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.softAssertTrue(loginPage().isErrorVisible(), "Lock-out error should be visible");
        AssertionUtil.softAssertTrue(loginPage().errorText().contains("Sorry, this user has been locked out."),
                "Error text should match documented lock-out message");
        AssertionUtil.assertAll();
    }

    // TC_LOGIN_003
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "BlankUsername")
    public void blankUsernameShowsRequiredError(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().errorText().contains("Username is required"), "Should show 'Username is required.'");
    }

    // TC_LOGIN_004
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "BlankPassword")
    public void blankPasswordShowsRequiredError(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().errorText().contains("Password is required"), "Should show 'Password is required.'");
    }

    // TC_LOGIN_005
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "InvalidCredentials")
    public void unknownCredentialsRejected(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().errorText().contains("Username and password do not match any user in this service"),
                "Should show the documented mismatch error");
    }

    // TC_LOGIN_006
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "PerformanceGlitchLogin")
    public void performanceGlitchUserLoginHasDelay(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        long start = System.currentTimeMillis();
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().isOnInventoryPage(), "Should eventually reach Inventory page");
        long elapsedMs = System.currentTimeMillis() - start;
        AssertionUtil.assertTrue(elapsedMs > 3000, "performance_glitch_user should be measurably slower (~5s documented delay)");
    }

    // TC_LOGIN_007
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "ProblemUserLogin")
    public void problemUserLogsInSuccessfully(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().isOnInventoryPage(),
                "problem_user login itself should succeed (defects manifest post-login — see InventoryTest/CartTest/CheckoutTest)");
    }

    // TC_LOGIN_008
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "ErrorUserLogin")
    public void errorUserLogsInSuccessfully(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().isOnInventoryPage(), "error_user login itself should succeed");
    }

    // TC_LOGIN_009
    @Test
    @Regression
    @TestDataSource(value = CSV, type = "csv", key = "VisualUserLogin")
    public void visualUserLogsInSuccessfully(Method method) {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        AssertionUtil.assertTrue(loginPage().isOnInventoryPage(), "visual_user login itself should succeed");
    }

    // TC_LOGIN_010 — Automation Candidate: Partial. A real 10-minute wait is impractical
    // for CI (GAP-FR-03). Kept as a manual/long-running check, excluded from default runs.
    // TODO: requires manual setup — run separately or with a mocked/reduced timeout.
    @Test(enabled = false)
    @TestDataSource(value = CSV, type = "csv", key = "SessionTimeoutLogin")
    public void sessionAutoExpiresAfterTenMinutes(Method method) throws InterruptedException {
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        loginPage().login(data.get("Username"), data.get("Password"));
        Thread.sleep(10 * 60 * 1000L);
        AssertionUtil.assertTrue(loginPage().isErrorVisible() || !loginPage().isOnInventoryPage(),
                "Session should have expired, requiring re-authentication");
    }
}
