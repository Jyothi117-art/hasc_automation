package com.codecraft.saucedemo.tests.productdetail;

import com.codecraft.saucedemo.annotations.Regression;
import com.codecraft.saucedemo.base.BaseTest;
import com.codecraft.saucedemo.listeners.WebAnnotationTransformer;
import com.codecraft.saucedemo.utils.AssertionUtil;
import com.codecraft.saucedemo.utils.CSVLoader;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.Map;

import static com.codecraft.saucedemo.pages.PageFactory.inventoryPage;
import static com.codecraft.saucedemo.pages.PageFactory.loginPage;
import static com.codecraft.saucedemo.pages.PageFactory.productDetailPage;

/**
 * Module: Product Detail — source: 07-outputs/TestCases/FunctionalTestCases.md
 */
@Listeners({WebAnnotationTransformer.class})
public class ProductDetailTest extends BaseTest {

    private static final String COMMON_CSV = "src/test/resources/testdata/common.csv";

    private void loginAsStandardUser() {
        Map<String, String> user = CSVLoader.loadRowByKey(COMMON_CSV, "StandardUser");
        loginPage().login(user.get("Username"), user.get("Password"));
    }

    // TC_PRODUCTDETAIL_001
    @Test
    @Regression
    public void clickingProductNameOpensDetailPage() {
        loginAsStandardUser();
        inventoryPage().openProductByName();
        AssertionUtil.assertTrue(productDetailPage().isDetailVisible(), "Product Detail page should show name/description/price");
    }

    // TC_PRODUCTDETAIL_002
    @Test
    @Regression
    public void clickingProductImageOpensDetailPage() {
        loginAsStandardUser();
        inventoryPage().openProductByImage();
        AssertionUtil.assertTrue(productDetailPage().isDetailVisible(), "Product Detail page should open via product image click");
    }

    // TC_PRODUCTDETAIL_003
    @Test
    @Regression
    public void addToCartFromDetailUpdatesBadge() {
        loginAsStandardUser();
        inventoryPage().openProductByName();
        productDetailPage().addToCart();
        AssertionUtil.assertTrue(inventoryPage().isCartBadgeVisible(), "Cart badge should appear after adding from Detail page");
    }

    // TC_PRODUCTDETAIL_004
    @Test
    @Regression
    public void backToProductsReturnsToInventory() {
        loginAsStandardUser();
        inventoryPage().openProductByName();
        productDetailPage().backToProducts();
        AssertionUtil.assertEquals(inventoryPage().productCount(), 6, "Should return to Inventory page with all 6 products");
    }
}
