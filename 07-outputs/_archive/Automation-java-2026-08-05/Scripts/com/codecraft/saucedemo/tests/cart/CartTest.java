package com.codecraft.saucedemo.tests.cart;

import com.codecraft.saucedemo.annotations.Regression;
import com.codecraft.saucedemo.annotations.Smoke;
import com.codecraft.saucedemo.base.BaseTest;
import com.codecraft.saucedemo.listeners.WebAnnotationTransformer;
import com.codecraft.saucedemo.utils.AssertionUtil;
import com.codecraft.saucedemo.utils.CSVLoader;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.Map;

import static com.codecraft.saucedemo.pages.PageFactory.cartPage;
import static com.codecraft.saucedemo.pages.PageFactory.inventoryPage;
import static com.codecraft.saucedemo.pages.PageFactory.loginPage;
import static com.codecraft.saucedemo.pages.PageFactory.productDetailPage;

/**
 * Module: Cart — source: 07-outputs/TestCases/FunctionalTestCases.md
 */
@Listeners({WebAnnotationTransformer.class})
public class CartTest extends BaseTest {

    private static final String COMMON_CSV = "src/test/resources/testdata/common.csv";
    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    private void loginAs(String key) {
        Map<String, String> user = CSVLoader.loadRowByKey(COMMON_CSV, key);
        loginPage().login(user.get("Username"), user.get("Password"));
    }

    // TC_CART_001
    @Test
    @Smoke
    public void singleItemAddedAppearsOnCartPage() {
        loginAs("StandardUser");
        inventoryPage().addToCart(BACKPACK);
        inventoryPage().openCart();
        AssertionUtil.assertTrue(cartPage().isItemInCart(BACKPACK), "Added item should appear on Cart page");
    }

    // TC_CART_002
    @Test
    @Regression
    public void multipleItemsAddedAppearOnCartPage() {
        loginAs("StandardUser");
        inventoryPage().addToCart(BACKPACK);
        inventoryPage().addToCart(BIKE_LIGHT);
        inventoryPage().openCart();
        AssertionUtil.softAssertTrue(cartPage().isItemInCart(BACKPACK), "Backpack should be in cart");
        AssertionUtil.softAssertTrue(cartPage().isItemInCart(BIKE_LIGHT), "Bike Light should be in cart");
        AssertionUtil.softAssertEquals(cartPage().itemCount(), 2, "Cart should contain exactly 2 items");
        AssertionUtil.assertAll();
    }

    // TC_CART_003
    @Test
    @Regression
    public void removeItemFromCartPage() {
        loginAs("StandardUser");
        inventoryPage().addToCart(BACKPACK);
        inventoryPage().openCart();
        cartPage().removeItem(BACKPACK);
        AssertionUtil.assertFalse(cartPage().isItemInCart(BACKPACK), "Item should be removed from Cart page");
    }

    // TC_CART_004
    @Test
    @Regression
    public void removeItemDirectlyFromInventoryPage() {
        loginAs("StandardUser");
        inventoryPage().addToCart(BACKPACK);
        AssertionUtil.assertTrue(inventoryPage().isCartBadgeVisible(), "Badge should be visible after add");
        inventoryPage().removeFromCart(BACKPACK);
        AssertionUtil.assertFalse(inventoryPage().isCartBadgeVisible(), "Badge should disappear after remove");
    }

    // TC_CART_005
    @Test
    @Regression
    public void cartPersistsAcrossNavigation() {
        loginAs("StandardUser");
        inventoryPage().addToCart(BACKPACK);
        inventoryPage().openProductByName();
        productDetailPage().backToProducts();
        inventoryPage().openCart();
        AssertionUtil.assertTrue(cartPage().isItemInCart(BACKPACK), "Cart item should persist across Inventory/Detail navigation");
    }

    // TC_CART_006
    @Test
    @Regression
    public void continueShoppingReturnsToInventory() {
        loginAs("StandardUser");
        inventoryPage().openCart();
        cartPage().continueShopping();
        AssertionUtil.assertEquals(inventoryPage().productCount(), 6, "Should return to Inventory page");
    }

    // TC_CART_007
    @Test
    @Regression
    public void emptyCartDisplaysCorrectly() {
        loginAs("StandardUser");
        inventoryPage().openCart();
        AssertionUtil.assertEquals(cartPage().itemCount(), 0, "Cart should be empty with no items added");
    }

    // TC_CART_008 — Automation Candidate: Partial. Conflict between source PRDs on
    // problem_user's exact defect (see GapAnalysis.md Conflicting Requirements).
    // TODO: requires manual setup — confirm live behavior before hard-asserting.
    @Test(enabled = false)
    public void problemUserRemoveButtonBehavior() {
        loginAs("ProblemUser");
        inventoryPage().addToCart(BACKPACK);
        inventoryPage().openCart();
        cartPage().removeItem(BACKPACK);
        // Deliberately not asserting removal succeeded or failed until the conflict is resolved.
    }
}
