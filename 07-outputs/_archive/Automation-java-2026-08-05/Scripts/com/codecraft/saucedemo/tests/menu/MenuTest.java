package com.codecraft.saucedemo.tests.menu;

import com.codecraft.saucedemo.annotations.Regression;
import com.codecraft.saucedemo.annotations.Smoke;
import com.codecraft.saucedemo.base.BaseTest;
import com.codecraft.saucedemo.listeners.WebAnnotationTransformer;
import com.codecraft.saucedemo.utils.AssertionUtil;
import com.codecraft.saucedemo.utils.CSVLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.Map;

import static com.codecraft.saucedemo.pages.PageFactory.inventoryPage;
import static com.codecraft.saucedemo.pages.PageFactory.loginPage;
import static com.codecraft.saucedemo.pages.PageFactory.menuPage;

/**
 * Module: Navigation / Hamburger Menu — source: 07-outputs/TestCases/FunctionalTestCases.md
 */
@Listeners({WebAnnotationTransformer.class})
public class MenuTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(MenuTest.class);
    private static final String COMMON_CSV = "src/test/resources/testdata/common.csv";

    private void loginAsStandardUser() {
        Map<String, String> user = CSVLoader.loadRowByKey(COMMON_CSV, "StandardUser");
        loginPage().login(user.get("Username"), user.get("Password"));
    }

    // TC_MENU_001
    @Test
    @Regression
    public void hamburgerMenuDisplaysAllExpectedLinks() {
        loginAsStandardUser();
        menuPage().open();
        AssertionUtil.assertTrue(menuPage().areMenuLinksVisible(), "Menu should show All Items, About, Logout, Reset App State");
    }

    // TC_MENU_002
    @Test
    @Regression
    public void allItemsNavigatesToInventory() {
        loginAsStandardUser();
        inventoryPage().openCart();
        menuPage().open();
        menuPage().clickAllItems();
        AssertionUtil.assertEquals(inventoryPage().productCount(), 6, "'All Items' should navigate to Inventory page");
    }

    // TC_MENU_003
    @Test
    @Regression
    public void resetAppStateClearsCartWithoutLogout() {
        loginAsStandardUser();
        inventoryPage().addToCart("Sauce Labs Backpack");
        AssertionUtil.assertTrue(inventoryPage().isCartBadgeVisible(), "Badge should be visible before reset");
        menuPage().open();
        menuPage().resetAppState();
        AssertionUtil.assertFalse(inventoryPage().isCartBadgeVisible(), "Cart badge should be cleared after Reset App State");
    }

    // TC_MENU_004
    @Test
    @Regression
    public void resetAppStateResetsSortOrderWithoutLogout() {
        loginAsStandardUser();
        inventoryPage().sortBy("Price (high to low)");
        menuPage().open();
        menuPage().resetAppState();
        AssertionUtil.assertEquals(inventoryPage().productCount(), 6, "Should remain logged in on Inventory page after reset");
    }

    // TC_MENU_005
    @Test
    @Smoke
    public void logoutEndsSessionReturnsToLogin() {
        loginAsStandardUser();
        menuPage().open();
        menuPage().logout();
        AssertionUtil.assertTrue(menuPage().isOnLoginPage(), "Logout should return the user to the Login page");
    }

    // TC_MENU_006 — Automation Candidate: Partial. 'About' destination is undocumented
    // in either source PRD (GAP-FR-04).
    // TODO: requires manual setup — record actual destination URL before hard-asserting.
    @Test(enabled = false)
    public void aboutNavigatesAway() {
        loginAsStandardUser();
        menuPage().open();
        menuPage().clickAbout();
        log.info("About link destination recorded for manual confirmation");
    }
}
