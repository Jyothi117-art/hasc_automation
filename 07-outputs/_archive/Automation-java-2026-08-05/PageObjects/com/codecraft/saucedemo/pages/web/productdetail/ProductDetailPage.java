package com.codecraft.saucedemo.pages.web.productdetail;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.base.ILocator;
import com.microsoft.playwright.Page;
import lombok.Getter;
import lombok.experimental.Accessors;

/**
 * Module: Product Detail — https://www.saucedemo.com/inventory-item.html?id=&lt;N&gt;
 */
public class ProductDetailPage extends BasePage {

    public ProductDetailPage(Page page) {
        super(page);
    }

    /*
     * Locators
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator productName = $("Product Name", page.locator(".inventory_details_name"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator productDescription = $("Product Description", page.locator(".inventory_details_desc"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator productPrice = $("Product Price", page.locator(".inventory_details_price"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator addToCartButton = $("Add to Cart Button", page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Add to cart")));

    @Getter
    @Accessors(fluent = true)
    private final ILocator backToProductsButton = $("Back to Products Button", page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Back to products")));

    /*
     * Validations
     */

    public boolean isDetailVisible() {
        return productName().isVisible() && productDescription().isVisible() && productPrice().isVisible();
    }

    /*
     * Page Actions
     */

    public ProductDetailPage addToCart() {
        addToCartButton().click();
        return this;
    }

    public void backToProducts() {
        backToProductsButton().click();
    }
}
