package com.codecraft.saucedemo.pages.web.orderconfirmation;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.base.ILocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.Getter;
import lombok.experimental.Accessors;

/**
 * Module: Order Confirmation — https://www.saucedemo.com/checkout-complete.html
 */
public class OrderConfirmationPage extends BasePage {

    public OrderConfirmationPage(Page page) {
        super(page);
    }

    /*
     * Locators
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator completeHeader = $("Complete Header", page.locator(".complete-header"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator backHomeButton = $("Back Home Button", page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Back Home")));

    /*
     * Validations
     */

    public boolean isSuccessMessageVisible() {
        return completeHeader().isVisible();
    }

    public boolean isOnConfirmationPage() {
        return page.url().contains("checkout-complete.html");
    }

    /*
     * Page Actions
     */

    public void backHome() {
        backHomeButton().click();
    }
}
