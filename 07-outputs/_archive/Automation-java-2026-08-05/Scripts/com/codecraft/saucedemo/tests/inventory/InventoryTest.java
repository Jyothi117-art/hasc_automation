package com.codecraft.saucedemo.tests.inventory;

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

import java.util.List;
import java.util.Map;

import static com.codecraft.saucedemo.pages.PageFactory.inventoryPage;
import static com.codecraft.saucedemo.pages.PageFactory.loginPage;

/**
 * Module: Product Catalog — source: 07-outputs/TestCases/FunctionalTestCases.md
 */
@Listeners({WebAnnotationTransformer.class})
public class InventoryTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(InventoryTest.class);
    private static final String COMMON_CSV = "src/test/resources/testdata/common.csv";

    private void loginAs(String key) {
        Map<String, String> user = CSVLoader.loadRowByKey(COMMON_CSV, key);
        loginPage().login(user.get("Username"), user.get("Password"));
    }

    // TC_INVENTORY_001
    @Test
    @Smoke
    public void sixProductsDisplayedWithFullDetails() {
        loginAs("StandardUser");
        AssertionUtil.assertEquals(inventoryPage().productCount(), 6, "Inventory should display exactly 6 products");
    }

    // TC_INVENTORY_002
    @Test
    @Regression
    public void sortByNameAToZ() {
        loginAs("StandardUser");
        inventoryPage().sortBy("Name (A to Z)");
        List<String> names = inventoryPage().productNames();
        List<String> sorted = names.stream().sorted().toList();
        AssertionUtil.assertEquals(names, sorted, "Products should be sorted ascending by name");
    }

    // TC_INVENTORY_003
    @Test
    @Regression
    public void sortByNameZToA() {
        loginAs("StandardUser");
        inventoryPage().sortBy("Name (Z to A)");
        List<String> names = inventoryPage().productNames();
        List<String> sorted = names.stream().sorted(java.util.Comparator.reverseOrder()).toList();
        AssertionUtil.assertEquals(names, sorted, "Products should be sorted descending by name");
    }

    // TC_INVENTORY_004
    @Test
    @Regression
    public void sortByPriceLowToHigh() {
        loginAs("StandardUser");
        inventoryPage().sortBy("Price (low to high)");
        List<Double> prices = inventoryPage().productPrices();
        List<Double> sorted = prices.stream().sorted().toList();
        AssertionUtil.assertEquals(prices, sorted, "Products should be sorted ascending by price");
    }

    // TC_INVENTORY_005
    @Test
    @Regression
    public void sortByPriceHighToLow() {
        loginAs("StandardUser");
        inventoryPage().sortBy("Price (high to low)");
        List<Double> prices = inventoryPage().productPrices();
        List<Double> sorted = prices.stream().sorted(java.util.Comparator.reverseOrder()).toList();
        AssertionUtil.assertEquals(prices, sorted, "Products should be sorted descending by price");
    }

    // TC_INVENTORY_006
    @Test
    @Smoke
    public void addToCartUpdatesBadge() {
        loginAs("StandardUser");
        AssertionUtil.assertFalse(inventoryPage().isCartBadgeVisible(), "Cart badge should not be visible with empty cart");
        inventoryPage().addToCart("Sauce Labs Backpack");
        AssertionUtil.assertTrue(inventoryPage().isCartBadgeVisible(), "Cart badge should appear after adding an item");
    }

    // TC_INVENTORY_007 — Automation Candidate: Partial. Conflict between source PRDs on
    // problem_user's exact defect (see GapAnalysis.md Conflicting Requirements).
    // TODO: requires manual setup — confirm live behavior before hard-asserting.
    @Test(enabled = false)
    public void problemUserSeesBrokenImages() {
        loginAs("ProblemUser");
        List<String> sources = inventoryPage().productImageSources();
        log.info("problem_user image sources (compare against standard_user baseline): {}", sources);
    }

    // TC_INVENTORY_008 — Automation Candidate: Partial. error_user's errors are
    // explicitly documented as "random" — not suitable for a deterministic assertion.
    // TODO: requires manual setup — observe/log outcomes across multiple runs.
    @Test(enabled = false)
    public void errorUserSortMayThrowRandomError() {
        loginAs("ErrorUser");
        inventoryPage().sortBy("Price (high to low)");
        inventoryPage().sortBy("Name (A to Z)");
    }

    // TC_INVENTORY_009 — Automation Candidate: Partial. visual_user's defects need a
    // visual-regression baseline/tool, not a simple structural assertion.
    // TODO: requires manual setup — integrate screenshot diffing against a standard_user baseline.
    @Test(enabled = false)
    public void visualUserShowsCssLayoutDefects() {
        loginAs("VisualUser");
        inventoryPage().captureScreenshot("visual_user-inventory");
    }
}
