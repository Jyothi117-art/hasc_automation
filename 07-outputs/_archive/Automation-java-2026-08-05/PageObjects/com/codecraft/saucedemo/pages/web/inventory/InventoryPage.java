package com.codecraft.saucedemo.pages.web.inventory;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.base.ILocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.Getter;
import lombok.experimental.Accessors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/**
 * Module: Product Catalog — https://www.saucedemo.com/inventory.html
 */
public class InventoryPage extends BasePage {

    private static final Logger log = LogManager.getLogger(InventoryPage.class);

    public InventoryPage(Page page) {
        super(page);
    }

    /*
     * Locators
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator sortDropdown = $("Product Sort Dropdown", page.locator(".product_sort_container"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator cartBadge = $("Cart Badge", page.locator(".shopping_cart_badge"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator cartLink = $("Shopping Cart Link", page.locator(".shopping_cart_link"));

    private com.microsoft.playwright.Locator items() {
        return page.locator(".inventory_item");
    }

    private com.microsoft.playwright.Locator itemCard(String productName) {
        return items().filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(productName));
    }

    /*
     * Validations
     */

    public int productCount() {
        return items().count();
    }

    public List<String> productNames() {
        return new ArrayList<>(page.locator(".inventory_item_name").allTextContents());
    }

    public List<Double> productPrices() {
        List<Double> prices = new ArrayList<>();
        for (String text : page.locator(".inventory_item_price").allTextContents()) {
            prices.add(Double.parseDouble(text.replace("$", "")));
        }
        return prices;
    }

    public boolean isCartBadgeVisible() {
        return cartBadge().isVisible();
    }

    /**
     * Observational check for problem_user's documented broken/swapped images —
     * returns raw src attributes rather than asserting, since the exact defect is
     * disputed between source PRDs (see GapAnalysis.md Conflicting Requirements).
     */
    @SuppressWarnings("unchecked")
    public List<String> productImageSources() {
        Object result = page.locator(".inventory_item_img img").evaluateAll("imgs => imgs.map(img => img.src)");
        return new ArrayList<>((List<String>) result);
    }

    /*
     * Page Actions
     */

    public InventoryPage sortBy(String label) {
        log.info("Sorting inventory by '{}'", label);
        sortDropdown().selectOption(label);
        return this;
    }

    public InventoryPage addToCart(String productName) {
        log.info("Adding '{}' to cart", productName);
        itemCard(productName).getByRole(AriaRole.BUTTON, new com.microsoft.playwright.Locator.GetByRoleOptions().setName("Add to cart")).click();
        return this;
    }

    public InventoryPage removeFromCart(String productName) {
        log.info("Removing '{}' from cart via Inventory page", productName);
        itemCard(productName).getByRole(AriaRole.BUTTON, new com.microsoft.playwright.Locator.GetByRoleOptions().setName("Remove")).click();
        return this;
    }

    public void openCart() {
        cartLink().click();
    }

    public void captureScreenshot(String name) {
        screenshot(name);
    }

    public void openProductByName() {
        page.locator(".inventory_item_name").first().click();
    }

    public void openProductByImage() {
        page.locator(".inventory_item_img img").first().click();
    }
}
