# Functional Test Cases — SauceDemo (Swag Labs)

**Inputs consumed:** RequirementAnalysis.md, GapAnalysis.md
**Templates/standards applied:** `02-templates/TestCase.md`, `03-standards/testing-standards.md`, `03-standards/testcase-standards.md`, `03-standards/naming-conventions-standards.md`
**Naming convention:** `TC_<Module>_<Seq>` · **Automation Candidate** column marks feasibility for the Playwright Automation Orchestrator.

---

## Module: Login (LOGIN)

| TC ID | Title | Preconditions | Steps | Test Data | Expected Result | Type | Priority | Automation Candidate |
|---|---|---|---|---|---|---|---|---|
| TC_LOGIN_001 | Valid login with standard_user | App loaded at `/` | 1. Enter username `standard_user` 2. Enter password `secret_sauce` 3. Click Login | standard_user / secret_sauce | Redirected to `/inventory.html`; 6 products visible | Positive | High | Yes |
| TC_LOGIN_002 | Login blocked for locked_out_user | App loaded at `/` | 1. Enter username `locked_out_user` 2. Enter password `secret_sauce` 3. Click Login | locked_out_user / secret_sauce | Error banner: "Sorry, this user has been locked out."; user remains on login page (BR-02) | Negative | High | Yes |
| TC_LOGIN_003 | Blank username shows required error | App loaded at `/` | 1. Leave username blank 2. Enter password `secret_sauce` 3. Click Login | (blank) / secret_sauce | Error: "Username is required" | Negative | High | Yes |
| TC_LOGIN_004 | Blank password shows required error | App loaded at `/` | 1. Enter username `standard_user` 2. Leave password blank 3. Click Login | standard_user / (blank) | Error: "Password is required" | Negative | High | Yes |
| TC_LOGIN_005 | Both fields blank shows username error first (Assumption — GAP-02) | App loaded at `/` | 1. Leave both fields blank 2. Click Login | (blank) / (blank) | Error: "Username is required" takes precedence | Negative | Medium | Yes |
| TC_LOGIN_006 | Invalid credentials rejected | App loaded at `/` | 1. Enter username `standard_user` 2. Enter password `wrong_pass` 3. Click Login | standard_user / wrong_pass | Error: "Username and password do not match any user in this service" | Negative | High | Yes |
| TC_LOGIN_007 | Login with problem_user succeeds despite known UI defects | App loaded at `/` | 1. Login as `problem_user` | problem_user / secret_sauce | Redirected to inventory page (login itself succeeds); UI defects verified separately in TC_INV_010 | Positive | Medium | Yes |
| TC_LOGIN_008 | Login with performance_glitch_user has ~5s delay | App loaded at `/` | 1. Login as `performance_glitch_user` 2. Measure time to inventory page render | performance_glitch_user / secret_sauce | Inventory page renders after an artificial ≥5s delay (BR-06) | Performance/Functional | Medium | Yes |
| TC_LOGIN_009 | Login with error_user succeeds (baseline for later error scenarios) | App loaded at `/` | 1. Login as `error_user` | error_user / secret_sauce | Redirected to inventory page successfully | Positive | Low | Yes |
| TC_LOGIN_010 | Login with visual_user succeeds despite layout defects | App loaded at `/` | 1. Login as `visual_user` | visual_user / secret_sauce | Redirected to inventory page; visual defects verified separately (out of automated functional scope — see BR-11) | Positive | Low | Partial |
| TC_LOGIN_011 | Direct URL access to inventory without login (GAP-06, Assumption) | Not logged in | 1. Navigate directly to `/inventory.html` | — | Assumed redirect to login page `/` | Negative/Security | Medium | Yes |
| TC_LOGIN_012 | Session auto-expires after 10 minutes of inactivity | Logged in as standard_user, on inventory page | 1. Remain idle for 10+ minutes 2. Attempt any interaction | — | Session expires; user is redirected/prompted to re-authenticate | Non-Functional | Low | Partial (long-running — needs clock manipulation in automation) |

## Module: Inventory / Product Catalog (INV)

| TC ID | Title | Preconditions | Steps | Test Data | Expected Result | Type | Priority | Automation Candidate |
|---|---|---|---|---|---|---|---|---|
| TC_INV_001 | All 6 products are displayed | Logged in as standard_user | 1. Land on inventory page | — | Exactly 6 product cards visible, each with name, description, image, price, "Add to cart" button | Positive | High | Yes |
| TC_INV_002 | Sort by Name (A–Z) | Logged in as standard_user | 1. Select "Name (A to Z)" from sort dropdown | — | Products reorder alphabetically ascending by name | Positive | High | Yes |
| TC_INV_003 | Sort by Name (Z–A) | Logged in as standard_user | 1. Select "Name (Z to A)" | — | Products reorder alphabetically descending | Positive | High | Yes |
| TC_INV_004 | Sort by Price (Low–High) | Logged in as standard_user | 1. Select "Price (low to high)" | — | Products reorder ascending by price | Positive | High | Yes |
| TC_INV_005 | Sort by Price (High–Low) | Logged in as standard_user | 1. Select "Price (high to low)" | — | Products reorder descending by price | Positive | High | Yes |
| TC_INV_006 | Add single item to cart from inventory page | Logged in as standard_user | 1. Click "Add to cart" on one product | — | Cart badge shows "1"; button changes to "Remove" | Positive | High | Yes |
| TC_INV_007 | Add multiple items to cart | Logged in as standard_user | 1. Click "Add to cart" on 3 different products | — | Cart badge shows "3"; all 3 buttons show "Remove" | Positive | High | Yes |
| TC_INV_008 | Remove item from cart via inventory page | Logged in as standard_user, 1 item in cart | 1. Click "Remove" on the added product | — | Cart badge disappears/shows "0"; button reverts to "Add to cart" | Positive | High | Yes |
| TC_INV_009 | Navigate to product detail page | Logged in as standard_user | 1. Click a product's name or image | — | Product Detail page loads at `/inventory-item.html?id=<N>` with enlarged view | Positive | Medium | Yes |
| TC_INV_010 | problem_user sees broken/swapped product images (BR-05) | Logged in as problem_user | 1. Land on inventory page 2. Inspect product images | — | At least one product image is broken or mismatched vs. standard_user's view | Negative/Visual | Medium | Partial (image-diff needed) |
| TC_INV_011 | error_user may show random sort/cart errors (GAP-09 — exploratory) | Logged in as error_user | 1. Use sort dropdown and add-to-cart repeatedly across multiple attempts | — | Behavior is non-deterministic per BR-10; log any error encountered rather than asserting a fixed outcome | Negative/Exploratory | Low | No (non-deterministic) |
| TC_INV_012 | Cart badge hidden when cart is empty | Logged in as standard_user, no items added | 1. Observe cart icon | — | No badge/count is shown when cart is empty | Positive | Low | Yes |

## Module: Shopping Cart (CART)

| TC ID | Title | Preconditions | Steps | Test Data | Expected Result | Type | Priority | Automation Candidate |
|---|---|---|---|---|---|---|---|---|
| TC_CART_001 | Cart page displays all added items | Logged in as standard_user, 2 items added | 1. Click cart icon | — | Cart page shows both items with name, description, quantity, unit price | Positive | High | Yes |
| TC_CART_002 | Remove item from cart page | Logged in as standard_user, cart open with 1+ items | 1. Click "Remove" on an item in the cart page | — | Item disappears from cart; badge count decrements | Positive | High | Yes |
| TC_CART_003 | "Continue Shopping" returns to inventory | Cart page open | 1. Click "Continue Shopping" | — | Navigates back to `/inventory.html`; cart contents persist | Positive | Medium | Yes |
| TC_CART_004 | "Checkout" proceeds to Checkout Step 1 | Cart page open, 1+ items in cart | 1. Click "Checkout" | — | Navigates to `/checkout-step-one.html` | Positive | High | Yes |
| TC_CART_005 | Checkout with an empty cart (GAP-05, Assumption) | Logged in as standard_user, cart empty | 1. Navigate directly to `/cart.html` 2. Click "Checkout" | — | Assumed: proceeds to Checkout Step 1 regardless of empty cart (no documented guard) | Negative/Edge | Medium | Yes |
| TC_CART_006 | Cart persists across page navigation within session | Logged in as standard_user, 1 item added | 1. Add item 2. Navigate to Product Detail and back 3. Return to cart | — | Item remains in cart throughout session (BR-08 statelessness is server-side only; client session state persists) | Positive | Medium | Yes |
| TC_CART_007 | problem_user's Remove button is non-functional (BR-05) | Logged in as problem_user, 1 item added | 1. Open cart 2. Click "Remove" | — | Item is NOT removed (defect reproduced) — used for negative/defect-detection validation | Negative | Medium | Yes |

## Module: Checkout (CHK)

| TC ID | Title | Preconditions | Steps | Test Data | Expected Result | Type | Priority | Automation Candidate |
|---|---|---|---|---|---|---|---|---|
| TC_CHK_001 | Complete checkout with all valid information | Logged in, cart has 1+ items, on Checkout Step 1 | 1. Enter First Name, Last Name, Postal Code 2. Click Continue | John / Doe / 12345 | Navigates to Checkout Step 2 with order summary, item total, tax, grand total displayed | Positive | High | Yes |
| TC_CHK_002 | Blank First Name shows inline error | On Checkout Step 1 | 1. Leave First Name blank; fill Last Name, Postal Code 2. Click Continue | (blank) / Doe / 12345 | Inline error shown; user remains on Step 1 (GAP-03 assumption on exact text) | Negative | High | Yes |
| TC_CHK_003 | Blank Last Name shows inline error | On Checkout Step 1 | 1. Fill First Name, Postal Code; leave Last Name blank 2. Click Continue | John / (blank) / 12345 | Inline error shown; user remains on Step 1 | Negative | High | Yes |
| TC_CHK_004 | Blank Postal Code shows inline error | On Checkout Step 1 | 1. Fill First Name, Last Name; leave Postal Code blank 2. Click Continue | John / Doe / (blank) | Inline error shown; user remains on Step 1 | Negative | High | Yes |
| TC_CHK_005 | All fields blank shows inline error | On Checkout Step 1 | 1. Leave all fields blank 2. Click Continue | (blank) / (blank) / (blank) | Inline error shown for first missing field per DOM order (Assumption, GAP-03) | Negative | Medium | Yes |
| TC_CHK_006 | Order Overview totals are calculated correctly | On Checkout Step 2 with known cart contents | 1. Review item total, tax, and total | — | Item total = sum of unit prices; tax calculated correctly; total = item total + tax | Positive | High | Yes |
| TC_CHK_007 | "Cancel" on Checkout Step 2 returns to Cart/Inventory | On Checkout Step 2 | 1. Click "Cancel" | — | Returns to inventory page; cart contents preserved (per documented behavior) | Positive | Medium | Yes |
| TC_CHK_008 | "Finish" completes the order | On Checkout Step 2, valid data | 1. Click "Finish" | — | Navigates to Order Confirmation page; cart is cleared | Positive | High | Yes |
| TC_CHK_009 | problem_user checkout may fail at Last Name field (BR-05, Assumption) | Logged in as problem_user, on Checkout Step 1 | 1. Fill all fields including Last Name 2. Click Continue | John / Doe / 12345 | Assumed: Last Name field behaves incorrectly per PRD's noted "checkout last-name field may fail" — exact failure mode not specified; log actual behavior | Negative | Medium | Partial |

## Module: Order Confirmation (CONF)

| TC ID | Title | Preconditions | Steps | Test Data | Expected Result | Type | Priority | Automation Candidate |
|---|---|---|---|---|---|---|---|---|
| TC_CONF_001 | Confirmation page shows success message | Checkout just completed | 1. Observe confirmation page | — | `.complete-header` displays a success message | Positive | High | Yes |
| TC_CONF_002 | "Back Home" returns to inventory with empty cart | On confirmation page | 1. Click "Back Home" | — | Navigates to `/inventory.html`; cart badge shows no count (cart cleared per BR checkout completion) | Positive | High | Yes |

## Module: Navigation / Hamburger Menu (MENU)

| TC ID | Title | Preconditions | Steps | Test Data | Expected Result | Type | Priority | Automation Candidate |
|---|---|---|---|---|---|---|---|---|
| TC_MENU_001 | Hamburger menu opens and shows all options | Logged in, any page | 1. Click hamburger icon | — | Menu overlay shows: All Items, About, Logout, Reset App State | Positive | Medium | Yes |
| TC_MENU_002 | "Logout" ends session and returns to login | Logged in, menu open | 1. Click "Logout" | — | Session ends; redirected to `/` login page | Positive | High | Yes |
| TC_MENU_003 | "Reset App State" clears cart without logout (BR-07) | Logged in, 2+ items in cart | 1. Open menu 2. Click "Reset App State" | — | Cart is cleared and sort order resets; user remains logged in on current page | Positive | Medium | Yes |
| TC_MENU_004 | "All Items" navigates back to inventory | Logged in, on Cart or Detail page | 1. Open menu 2. Click "All Items" | — | Navigates to `/inventory.html` | Positive | Low | Yes |
| TC_MENU_005 | Post-logout, browser Back does not restore session | Just logged out | 1. Click browser Back button | — | Assumed: still shows login page or redirects to it — protected pages are not restored from cache (related to GAP-06) | Negative/Security | Low | Yes |

---

## Summary

- **Total test cases:** 47
- **By type:** 29 Positive, 11 Negative, 2 Negative/Security, 1 Negative/Visual, 1 Negative/Exploratory, 1 Negative/Edge, 1 Performance/Functional, 1 Non-Functional
- **Automation candidates:** 42 Yes, 4 Partial (varying reasons — see individual rows), 1 No (non-deterministic `error_user` scenario, TC_INV_011)
- Test cases TC_LOGIN_005, TC_LOGIN_011, TC_CART_005, TC_CHK_005, TC_CHK_009, TC_MENU_005 rely on an explicit assumption documented in GapAnalysis.md rather than a confirmed requirement — flagged individually above.
