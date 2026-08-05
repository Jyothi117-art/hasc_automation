package com.codecraft.saucedemo.pages.web.checkout;

import com.codecraft.saucedemo.base.BasePage;
import com.codecraft.saucedemo.base.ILocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.Getter;
import lombok.experimental.Accessors;

/**
 * Module: Checkout — https://www.saucedemo.com/checkout-step-one.html and checkout-step-two.html
 */
public class CheckoutPage extends BasePage {

    public CheckoutPage(Page page) {
        super(page);
    }

    /*
     * Locators — Step 1 (Customer Information)
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator firstNameInput = $("First Name Input", page.locator("#first-name"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator lastNameInput = $("Last Name Input", page.locator("#last-name"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator postalCodeInput = $("Postal Code Input", page.locator("#postal-code"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator continueButton = $("Continue Button", page.locator("#continue"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator cancelButton = $("Cancel Button", page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")));

    @Getter
    @Accessors(fluent = true)
    private final ILocator errorMessageBanner = $("Error Message Banner", page.locator(".error-message-container"));

    /*
     * Locators — Step 2 (Order Overview)
     */
    @Getter
    @Accessors(fluent = true)
    private final ILocator subtotalLabel = $("Subtotal Label", page.locator(".summary_subtotal_label"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator taxLabel = $("Tax Label", page.locator(".summary_tax_label"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator totalLabel = $("Total Label", page.locator(".summary_total_label"));

    @Getter
    @Accessors(fluent = true)
    private final ILocator finishButton = $("Finish Button", page.locator("#finish"));

    /*
     * Validations
     */

    public boolean isErrorVisible() {
        return errorMessageBanner().isVisible();
    }

    public boolean isOnStepOne() {
        return page.url().contains("checkout-step-one.html");
    }

    public boolean isOnStepTwo() {
        return page.url().contains("checkout-step-two.html");
    }

    public boolean isOnCartPage() {
        return page.url().contains("cart.html");
    }

    public int cartItemCountOnOverview() {
        return page.locator(".cart_item").count();
    }

    /**
     * Structural check: grand total = item total + tax. Exact tax formula is
     * undocumented (GAP-FR-02) — avoids a brittle hardcoded expected value.
     */
    public boolean grandTotalEqualsSubtotalPlusTax() {
        double subtotal = parseCurrency(subtotalLabel().textContent());
        double tax = parseCurrency(taxLabel().textContent());
        double total = parseCurrency(totalLabel().textContent());
        return Math.abs(total - (subtotal + tax)) < 0.01;
    }

    private double parseCurrency(String text) {
        return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
    }

    /*
     * Page Actions
     */

    public CheckoutPage fillCustomerInfo(String firstName, String lastName, String postalCode) {
        firstNameInput().fill(firstName);
        lastNameInput().fill(lastName);
        postalCodeInput().fill(postalCode);
        return this;
    }

    public void continueToStepTwo() {
        continueButton().click();
    }

    public void cancel() {
        cancelButton().click();
    }

    public void finish() {
        finishButton().click();
    }
}
