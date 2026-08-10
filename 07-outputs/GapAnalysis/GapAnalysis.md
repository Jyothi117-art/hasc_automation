# Requirement Gap Report — SauceDemo (Swag Labs)

**Input:** RequirementAnalysis.md · **Date:** 2026-08-10

---

| Gap ID | Category | Description | Severity | Recommendation |
|---|---|---|---|---|
| GAP-01 | Requirement Conflict | Business PRD Technical Requirement #3 mandates "stable `data-test`/id attributes on every interactive element," but the actual documented locators are a mix of `id` (`#user-name`, `#login-button`) and CSS classes (`.btn_inventory`, `.shopping_cart_badge`), not `data-test` attributes. | Major | Confirm with stakeholders whether `data-test` was aspirational/future-facing or whether the existing id/class selectors satisfy the "stable locator" intent. Test cases in this cycle validate against the *actual* documented selectors. |
| GAP-02 | Missing Acceptance Criteria | No documented expected error message text for a *blank username* vs *blank password* individually — only "Username is required" / "Password is required" are named, with no confirmation of exact wording/casing or which field's error takes precedence if both are blank. | Minor | Add explicit expected-text and precedence rule to the requirement doc; test case TC assumes username-blank error takes precedence, flagged as an assumption. |
| GAP-03 | Missing Validation Detail | Checkout Step 1 field validation is documented as "shows inline error message when any field is missing" but does not specify per-field error text (e.g., is it one generic error or three distinct ones for First Name / Last Name / Postal Code?). | Minor | Test cases assume a single inline error banner reading "Error: First Name is required" (etc., per first missing field in DOM order) based on known SauceDemo behavior; needs confirmation. |
| GAP-04 | Missing Non-Functional Detail | No defined page-load / response-time SLA outside of the deliberate `performance_glitch_user` ~5s delay. "Page load time" is listed only as a Tech Health metric with no target threshold. | Minor | Flag as a performance test scenario without a hard pass/fail threshold until a target is provided. |
| GAP-05 | Missing Requirement | No documented behavior for what happens if a user attempts checkout with an **empty cart** (i.e., clicking "Checkout" from the cart page with zero items). | Major | Added as a negative/edge functional test case (assumed behavior: checkout proceeds to Step 1 regardless, since no cart-empty guard is documented) — needs product confirmation. |
| GAP-06 | Missing Requirement | No documented behavior for **direct URL access** to protected pages (e.g., navigating straight to `/inventory.html` or `/cart.html` without logging in). | Major | Added as a security/negative test case with an assumed expected result (redirect to login) — needs confirmation, since no auth-guard behavior is specified. |
| GAP-07 | Missing Requirement | No documented behavior for the **product detail page's own "Add to cart" button** interacting with an item already in the cart (does the button toggle to "Remove"? per the inventory page it does — detail page behavior isn't explicitly confirmed). | Minor | Assumed to mirror inventory page's toggle behavior; flagged as assumption in the corresponding test case. |
| GAP-08 | Missing Alternate Flow | No documented behavior for using the "Back to Products" button (Product Detail page) or "Cancel" button (Checkout Step 2) with **existing cart-cleanup expectations** — e.g., does Cancel from Checkout Step 2 preserve the cart, and where does it return the user? | Minor | Understanding doc states "Cancel returns to the cart" for Step 2 — but Cart-page-level "Checkout" → Step 1 → does *that* Cancel also return to Cart? Assumed yes, consistent with standard SauceDemo behavior; flagged as assumption. |
| GAP-09 | Missing Exception Handling | `error_user`'s "random functional errors" (BR-10) has no documented trigger condition, frequency, or determinism — makes it inherently difficult to write a deterministic, repeatable test case against. | Major | Test case for `error_user` is written as an exploratory/observational scenario rather than a strict pass/fail assertion, with the gap noted explicitly. |
| GAP-10 | Missing Accessibility Requirement | No accessibility (WCAG) requirements stated anywhere in either source document. | Major | Out of scope for this cycle's functional test cases; flagged for a future Accessibility Test Case cycle (no orchestrator currently wired for this — see framework gap). |
| GAP-11 | Missing Security Requirement | No security requirements beyond credential matching (BR-01/BR-02) — no session-fixation, XSS, or input-sanitization requirements documented for the checkout form fields. | Minor | Out of scope for this cycle; flagged for a future Security Test Case cycle. |

---

## Summary

- **11 gaps identified** — 4 Major, 7 Minor.
- No gaps blocked test case generation entirely; all were resolved with an explicit, documented assumption where generation proceeded.
- Recommend product/business confirmation on GAP-01, GAP-05, GAP-06, and GAP-09 (the four Major items) before the next regression cycle, since each affects a currently-assumed expected result rather than a documented one.
