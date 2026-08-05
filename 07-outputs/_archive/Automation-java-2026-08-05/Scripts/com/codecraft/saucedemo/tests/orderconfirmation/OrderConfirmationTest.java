package com.codecraft.saucedemo.tests.orderconfirmation;

import com.codecraft.saucedemo.annotations.Regression;
import com.codecraft.saucedemo.annotations.Smoke;
import com.codecraft.saucedemo.annotations.TestDataSource;
import com.codecraft.saucedemo.base.BaseTest;
import com.codecraft.saucedemo.listeners.WebAnnotationTransformer;
import com.codecraft.saucedemo.utils.AssertionUtil;
import com.codecraft.saucedemo.utils.CSVLoader;
import com.codecraft.saucedemo.utils.TestDataArgumentsProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.lang.reflect.Method;
import java.util.Map;

import static com.codecraft.saucedemo.pages.PageFactory.cartPage;
import static com.codecraft.saucedemo.pages.PageFactory.checkoutPage;
import static com.codecraft.saucedemo.pages.PageFactory.inventoryPage;
import static com.codecraft.saucedemo.pages.PageFactory.loginPage;
import static com.codecraft.saucedemo.pages.PageFactory.orderConfirmationPage;

/**
 * Module: Order Confirmation — source: 07-outputs/TestCases/FunctionalTestCases.md
 */
@Listeners({WebAnnotationTransformer.class})
public class OrderConfirmationTest extends BaseTest {

    private static final String COMMON_CSV = "src/test/resources/testdata/common.csv";
    private static final String CHECKOUT_CSV = "src/test/resources/testdata/checkout.csv";
    private static final String BACKPACK = "Sauce Labs Backpack";

    private void completeCheckout(Method method) {
        Map<String, String> user = CSVLoader.loadRowByKey(COMMON_CSV, "StandardUser");
        loginPage().login(user.get("Username"), user.get("Password"));
        inventoryPage().addToCart(BACKPACK);
        inventoryPage().openCart();
        cartPage().checkout();
        Map<String, String> data = TestDataArgumentsProvider.resolve(method);
        checkoutPage().fillCustomerInfo(data.get("FirstName"), data.get("LastName"), data.get("PostalCode"));
        checkoutPage().continueToStepTwo();
        checkoutPage().finish();
    }

    // TC_ORDERCONFIRM_001
    @Test
    @Smoke
    @TestDataSource(value = CHECKOUT_CSV, type = "csv", key = "ValidCustomer")
    public void successMessageDisplayedAfterCheckout(Method method) {
        completeCheckout(method);
        AssertionUtil.assertTrue(orderConfirmationPage().isSuccessMessageVisible(), "Success message should be displayed");
    }

    // TC_ORDERCONFIRM_002
    @Test
    @Regression
    @TestDataSource(value = CHECKOUT_CSV, type = "csv", key = "ValidCustomer")
    public void backHomeNavigatesToInventory(Method method) {
        completeCheckout(method);
        orderConfirmationPage().backHome();
        AssertionUtil.assertEquals(inventoryPage().productCount(), 6, "Back Home should navigate to Inventory page");
    }

    // TC_ORDERCONFIRM_003
    @Test
    @Regression
    @TestDataSource(value = CHECKOUT_CSV, type = "csv", key = "ValidCustomer")
    public void cartIsEmptyAfterOrderCompletion(Method method) {
        completeCheckout(method);
        orderConfirmationPage().backHome();
        AssertionUtil.assertFalse(inventoryPage().isCartBadgeVisible(), "Cart badge should be cleared after order completion");
    }
}
