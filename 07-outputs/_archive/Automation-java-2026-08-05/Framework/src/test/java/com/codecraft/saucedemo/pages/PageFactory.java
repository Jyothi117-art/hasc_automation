package com.codecraft.saucedemo.pages;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.core.PageManager;
import com.codecraft.saucedemo.pages.web.cart.CartPage;
import com.codecraft.saucedemo.pages.web.checkout.CheckoutPage;
import com.codecraft.saucedemo.pages.web.inventory.InventoryPage;
import com.codecraft.saucedemo.pages.web.login.LoginPage;
import com.codecraft.saucedemo.pages.web.menu.MenuPage;
import com.codecraft.saucedemo.pages.web.orderconfirmation.OrderConfirmationPage;
import com.codecraft.saucedemo.pages.web.productdetail.ProductDetailPage;
import com.microsoft.playwright.Page;

/**
 * Single access point for obtaining a Page Object instance — Page Objects are
 * never {@code new}'d directly in test classes. Per playwright-java-standards.md
 * "PageFactory" section.
 */
public final class PageFactory {

    private PageFactory() {
    }

    public static <T extends BasePage> T getPage(Class<T> clazz) {
        try {
            Page page = PageManager.getPage();
            return clazz.getDeclaredConstructor(Page.class).newInstance(page);
        } catch (Exception e) {
            throw new RuntimeException("Failed to instantiate Page Object: " + clazz.getName(), e);
        }
    }

    /**
     * Standard pattern for popup/new-tab navigation: click the given locator,
     * wait for the new page, register it with {@link PageManager#addPage}, and
     * return a Page Object bound to it.
     */
    public static <T extends BasePage> T clickAndSwitchToNewPage(com.microsoft.playwright.Locator trigger, Class<T> clazz, String pageName) {
        Page current = PageManager.getPage();
        Page newPage = current.context().waitForPage(trigger::click);
        PageManager.addPage(pageName, newPage);
        try {
            return clazz.getDeclaredConstructor(Page.class).newInstance(newPage);
        } catch (Exception e) {
            throw new RuntimeException("Failed to instantiate Page Object for new tab: " + clazz.getName(), e);
        }
    }

    public static LoginPage loginPage() {
        return getPage(LoginPage.class);
    }

    public static InventoryPage inventoryPage() {
        return getPage(InventoryPage.class);
    }

    public static ProductDetailPage productDetailPage() {
        return getPage(ProductDetailPage.class);
    }

    public static CartPage cartPage() {
        return getPage(CartPage.class);
    }

    public static CheckoutPage checkoutPage() {
        return getPage(CheckoutPage.class);
    }

    public static OrderConfirmationPage orderConfirmationPage() {
        return getPage(OrderConfirmationPage.class);
    }

    public static MenuPage menuPage() {
        return getPage(MenuPage.class);
    }
}
