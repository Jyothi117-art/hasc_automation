package com.codecraft.saucedemo.pages.web.cart;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.base.ILocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.Getter;
import lombok.experimental.Accessors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Module: Cart — https://www.saucedemo.com/cart.html
 */
public class CartPage extends BasePage {

    private static final Logger log = LogManager.getLogger(CartPage.class);

    public CartPage(Page page) {
        super(page);
    }

    /*
     * Locators
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator checkoutButton = $("Checkout Button", page.locator("#checkout"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator continueShoppingButton = $("Continue Shopping Button", page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Continue Shopping")));

    private Locator items() {
        return page.locator(".cart_item");
    }

    private Locator itemRow(String productName) {
        return items().filter(new Locator.FilterOptions().setHasText(productName));
    }

    /*
     * Validations
     */

    public boolean isItemInCart(String productName) {
        return itemRow(productName).count() > 0;
    }

    public int itemCount() {
        return items().count();
    }

    /*
     * Page Actions
     */

    public CartPage removeItem(String productName) {
        log.info("Removing '{}' from Cart page", productName);
        itemRow(productName).getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove")).click();
        return this;
    }

    public void checkout() {
        checkoutButton().click();
    }

    public void continueShopping() {
        continueShoppingButton().click();
    }
}
