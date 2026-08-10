# Functional Test Cases

---

# Document Information

| Field | Value |
|--------|-------|
| Project Name | SauceDemo (Swag Labs) Test Automation Reference Application |
| Application | SauceDemo / Swag Labs — https://www.saucedemo.com/ |
| Prepared By | AI Functional Test Case Agent |
| Generated Date | 2026-08-05 |
| Source Documents | 01-docs/PDFs/ProductRequirementsDocumentSauceDemo.pdf, 01-docs/PRD/SauceDemo_Understanding_Document-ClaudeCode (1).docx |
| Upstream Inputs | 07-outputs/RequirementAnalysis/RequirementAnalysis.md, 07-outputs/GapAnalysis/GapAnalysis.md |
| Total Test Cases | 52 |

---

# Scope

Functional test cases covering all 7 modules: Authentication, Product Catalog, Product Detail, Cart, Checkout, Order Confirmation, and Navigation/Menu — including the deterministic behaviors of all 6 fixed test personas (standard_user, locked_out_user, problem_user, performance_glitch_user, error_user, visual_user). API, Database, Security, Accessibility, and Performance test cases are out of scope for this agent; UI locators are drawn directly from the documented locator table (RequirementAnalysis.md §12) since this application, unusually, documents exact IDs/CSS classes.

---

# Functional Coverage Summary

| Module | Requirement IDs Covered | Test Cases | Positive | Negative/Exception | Boundary | Alternate/Other |
|--------|--------------------------|------------|----------|---------------------|----------|------------------|
| Authentication | FR-01, FR-02, FR-03, FR-04, FR-05, FR-06, FR-07, FR-08 | 10 | 8 | 2 | 0 | 0 |
| Product Catalog | FR-09, FR-10, FR-11, FR-28, FR-29, FR-30 | 9 | 7 | 2 | 0 | 0 |
| Product Detail | FR-12, FR-13 | 4 | 3 | 0 | 0 | 1 |
| Cart | FR-14, FR-15, FR-16, FR-17, FR-28 | 8 | 5 | 1 | 1 | 1 |
| Checkout | FR-18, FR-19, FR-20, FR-21, FR-22, FR-28, FR-29 | 12 | 4 | 5 | 1 | 2 |
| Order Confirmation | FR-21, FR-23, FR-24 | 3 | 1 | 0 | 1 | 1 |
| Navigation | FR-25, FR-26, FR-27 | 6 | 6 | 0 | 0 | 0 |
| **Total** | FR-01 to FR-30 | **52** | | | | |

---

# Clarifications Required

Carried forward from GapAnalysis.md — directly affect the test cases listed:

| Ref | Open Question | Test Cases Affected |
|-----|----------------|----------------------|
| Conflicting Requirement | Which defect(s) does problem_user actually exhibit — broken images, non-functional Remove button, checkout last-name failure, or sort malfunction? | TC_INVENTORY_007, TC_CART_008, TC_CHECKOUT_011 |
| GAP-FR-01 | Exact inline error message text for the 3 mandatory checkout fields | TC_CHECKOUT_002, TC_CHECKOUT_003, TC_CHECKOUT_004 |
| GAP-FR-02 | Tax calculation formula for Order Overview | TC_CHECKOUT_006 |
| GAP-FR-03 | Exact post-session-timeout UX | TC_LOGIN_010 |
| GAP-FR-04 | 'About' menu destination | TC_MENU_006 |
| GAP-FR-05 (RESOLVED 2026-08-07) | Whether Checkout Step 1 Cancel behaves like Step 2 Cancel — confirmed live: it does not. Step 1 → Cart, Step 2 → Inventory. | TC_CHECKOUT_008, TC_CHECKOUT_009 |
| GAP-BR-01 | Postal Code format/length constraint | TC_CHECKOUT_012 |
| Non-deterministic behavior | error_user's 'random' errors are not suitable for deterministic hard-assertions | TC_INVENTORY_008, TC_CHECKOUT_010 |
| Visual baseline | visual_user's CSS/layout defects require a visual-regression tool/screenshot baseline, not a simple structural assertion | TC_INVENTORY_009 |

---

# Functional Test Cases

## Module: Authentication

| TC ID | Requirement ID | Module | Feature | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Test Type | Design Technique | Automation Candidate | Automation Priority | Suggested Framework | Notes / Assumptions |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_LOGIN_001 | FR-01 | Authentication | Valid Login | Login - Successful Login with standard_user | Verify standard_user can log in with valid credentials and is redirected to the Inventory page. | Browser is at https://www.saucedemo.com/. | Username: standard_user; Password: secret_sauce | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter username 'standard_user' and password 'secret_sauce'.<br>3. Click the Login button. | User is redirected to https://www.saucedemo.com/inventory.html; 6 products are visible. | P1 | Critical | Functional, Smoke, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_LOGIN_002 | FR-02 | Authentication | Locked-Out Account Handling | Login - locked_out_user Is Blocked | Verify locked_out_user cannot log in and receives the documented lock-out error. | Browser is at https://www.saucedemo.com/. | Username: locked_out_user; Password: secret_sauce | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter username 'locked_out_user' and password 'secret_sauce'.<br>3. Click the Login button. | Login is rejected; error banner displays "Sorry, this user has been locked out."; user remains on the Login page. | P1 | Critical | Functional, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_LOGIN_003 | FR-03 | Authentication | Mandatory Field Validation | Login - Blank Username Shows Required Error | Verify login is rejected with the documented error when the username field is blank. | Browser is at https://www.saucedemo.com/. | Username: (blank); Password: secret_sauce | 1. Navigate to https://www.saucedemo.com/.<br>2. Leave the username field blank; enter password 'secret_sauce'.<br>3. Click the Login button. | Error banner displays "Username is required."; user remains on the Login page. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_LOGIN_004 | FR-04 | Authentication | Mandatory Field Validation | Login - Blank Password Shows Required Error | Verify login is rejected with the documented error when the password field is blank. | Browser is at https://www.saucedemo.com/. | Username: standard_user; Password: (blank) | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter username 'standard_user'; leave the password field blank.<br>3. Click the Login button. | Error banner displays "Password is required."; user remains on the Login page. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_LOGIN_005 | FR-05 | Authentication | Invalid Credential Handling | Login - Unknown Credentials Rejected | Verify login is rejected with the exact documented error for a username/password combination that does not match any of the six fixed accounts. | Browser is at https://www.saucedemo.com/. | Username: not_a_real_user; Password: wrong_password | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter an unknown username and password.<br>3. Click the Login button. | Error banner displays "Username and password do not match any user in this service"; user remains on the Login page. | P1 | High | Functional, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_LOGIN_006 | FR-06 | Authentication | Performance Glitch Persona | Login - performance_glitch_user Login Has Artificial Delay | Verify performance_glitch_user logs in successfully but the Inventory page renders only after an artificial ~5s delay. | Browser is at https://www.saucedemo.com/. | Username: performance_glitch_user; Password: secret_sauce | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter username 'performance_glitch_user' and password 'secret_sauce'.<br>3. Click the Login button and measure elapsed time until the Inventory page renders. | User is eventually redirected to the Inventory page; elapsed time is approximately 5 seconds (measurably slower than TC_LOGIN_001). | P2 | Medium | Functional, Performance, Regression | Risk-Based Testing | Yes | Medium | Playwright |  |
| TC_LOGIN_007 | FR-07 | Authentication | Defect-Persona Login | Login - problem_user Logs In Successfully | Verify problem_user authenticates successfully and reaches the Inventory page (defects manifest post-login, covered in Inventory/Cart/Checkout test cases). | Browser is at https://www.saucedemo.com/. | Username: problem_user; Password: secret_sauce | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter username 'problem_user' and password 'secret_sauce'.<br>3. Click the Login button. | User is redirected to the Inventory page (login itself succeeds; see TC_INVENTORY_007/TC_CART_008/TC_CHECKOUT_011 for defect verification). | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_LOGIN_008 | FR-07 | Authentication | Defect-Persona Login | Login - error_user Logs In Successfully | Verify error_user authenticates successfully and reaches the Inventory page. | Browser is at https://www.saucedemo.com/. | Username: error_user; Password: secret_sauce | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter username 'error_user' and password 'secret_sauce'.<br>3. Click the Login button. | User is redirected to the Inventory page. | P3 | Low | Functional, Regression | Equivalence Partitioning | Yes | Low | Playwright |  |
| TC_LOGIN_009 | FR-07 | Authentication | Defect-Persona Login | Login - visual_user Logs In Successfully | Verify visual_user authenticates successfully and reaches the Inventory page. | Browser is at https://www.saucedemo.com/. | Username: visual_user; Password: secret_sauce | 1. Navigate to https://www.saucedemo.com/.<br>2. Enter username 'visual_user' and password 'secret_sauce'.<br>3. Click the Login button. | User is redirected to the Inventory page. | P3 | Low | Functional, Regression | Equivalence Partitioning | Yes | Low | Playwright |  |
| TC_LOGIN_010 | FR-08 | Authentication | Session Timeout | Login - Session Auto-Expires After 10 Minutes of Inactivity | Verify the session automatically expires after 10 minutes of inactivity and the user must re-authenticate. | User is logged in as standard_user on the Inventory page. | Idle time: 10 minutes (Assumption AS-01: exact post-timeout UX) | 1. Log in as standard_user.<br>2. Remain idle (no interaction) for 10 minutes.<br>3. Attempt to perform an action (e.g. click Add to Cart). | Session has expired; user is redirected to the Login page and must re-authenticate. | P2 | Medium | Functional, Regression | Risk-Based Testing | Partial | Low | Playwright | Exact post-timeout UX is not documented (GAP-FR-03); real-time 10-minute wait is impractical for CI — recommend a mocked/reduced timeout in a dedicated environment. |

## Module: Product Catalog

| TC ID | Requirement ID | Module | Feature | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Test Type | Design Technique | Automation Candidate | Automation Priority | Suggested Framework | Notes / Assumptions |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_INVENTORY_001 | FR-09 | Product Catalog | Product Display | Inventory - Exactly 6 Products Displayed with Full Details | Verify the Inventory page displays exactly 6 products, each with name, description, image, and price. | User is logged in as standard_user. | N/A | 1. Log in as standard_user.<br>2. Observe the Inventory page. | Exactly 6 products are displayed, each showing name, description, image, and price. | P1 | Critical | Functional, Smoke, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_INVENTORY_002 | FR-10 | Product Catalog | Sorting | Inventory - Sort by Name (A to Z) | Verify selecting 'Name (A to Z)' reorders products alphabetically ascending. | User is logged in and on the Inventory page. | Sort option: 'Name (A to Z)' | 1. Open the product sort dropdown.<br>2. Select 'Name (A to Z)'.<br>3. Read the displayed product names in order. | Products are displayed in ascending alphabetical order by name. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_INVENTORY_003 | FR-10 | Product Catalog | Sorting | Inventory - Sort by Name (Z to A) | Verify selecting 'Name (Z to A)' reorders products alphabetically descending. | User is logged in and on the Inventory page. | Sort option: 'Name (Z to A)' | 1. Open the product sort dropdown.<br>2. Select 'Name (Z to A)'.<br>3. Read the displayed product names in order. | Products are displayed in descending alphabetical order by name. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_INVENTORY_004 | FR-10 | Product Catalog | Sorting | Inventory - Sort by Price (Low to High) | Verify selecting 'Price (low to high)' reorders products ascending by price. | User is logged in and on the Inventory page. | Sort option: 'Price (low to high)' | 1. Open the product sort dropdown.<br>2. Select 'Price (low to high)'.<br>3. Read the displayed product prices in order. | Products are displayed in ascending order by price. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_INVENTORY_005 | FR-10 | Product Catalog | Sorting | Inventory - Sort by Price (High to Low) | Verify selecting 'Price (high to low)' reorders products descending by price. | User is logged in and on the Inventory page. | Sort option: 'Price (high to low)' | 1. Open the product sort dropdown.<br>2. Select 'Price (high to low)'.<br>3. Read the displayed product prices in order. | Products are displayed in descending order by price. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_INVENTORY_006 | FR-11 | Product Catalog | Add to Cart | Inventory - Add to Cart Updates Badge in Real Time | Verify adding a product to the cart from the Inventory page updates the cart badge immediately without a page reload. | User is logged in and on the Inventory page; cart is empty. | One in-catalog product (e.g. 'Sauce Labs Backpack') | 1. Note the current cart badge state (absent/zero).<br>2. Click 'Add to cart' on a product.<br>3. Observe the cart badge without reloading the page. | Cart badge appears/increments to 1 immediately; the button changes to 'Remove'. | P1 | Critical | Functional, Smoke, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_INVENTORY_007 | FR-28 | Product Catalog | Defect Verification | Inventory - problem_user Sees Broken/Incorrect Product Images | Verify problem_user's Inventory page renders incorrect or swapped product images, as documented in both source PRDs. | User is logged in as problem_user. | Username: problem_user; Password: secret_sauce | 1. Log in as problem_user.<br>2. Observe the product images on the Inventory page. | Product images are visibly incorrect/swapped compared to the standard_user Inventory page. | P2 | Medium | Functional, Regression | Error Guessing | Partial | Medium | Playwright | Confirmed by both PDF and docx (RequirementAnalysis §7.2); the cart-Remove-button part of this persona's defect is disputed between sources — see TC_CART_008. |
| TC_INVENTORY_008 | FR-29 | Product Catalog | Defect Verification | Inventory - error_user Sort Interaction May Throw a Random Error | Verify (or document) error_user's non-deterministic error behavior when interacting with the sort dropdown, per the docx. | User is logged in as error_user. | Username: error_user; Password: secret_sauce | 1. Log in as error_user.<br>2. Interact with the product sort dropdown repeatedly (multiple sort selections).<br>3. Observe for any runtime error/console error/broken UI state. | Application either sorts correctly or exhibits a runtime error/broken state consistent with error_user's documented random-error behavior; no assertion should assume a single deterministic outcome. | P3 | Low | Functional, Regression | Error Guessing | Partial | Low | Playwright | Behavior is explicitly documented as 'random' (docx §8) — not suitable for a deterministic pass/fail assertion; recommend logging/observing rather than hard-asserting. |
| TC_INVENTORY_009 | FR-30 | Product Catalog | Defect Verification | Inventory - visual_user Shows CSS/Layout Defects | Verify visual_user's Inventory page renders reproducible CSS/layout defects (misaligned elements, wrong fonts, overlapping components). | User is logged in as visual_user. | Username: visual_user; Password: secret_sauce | 1. Log in as visual_user.<br>2. Observe layout, fonts, and element alignment on the Inventory page.<br>3. Optionally capture a screenshot for visual-regression comparison against a standard_user baseline. | Visible CSS/layout defects are present (e.g. misaligned elements, incorrect fonts, overlapping components) compared to the standard_user Inventory page. | P3 | Low | Functional, Regression | Error Guessing | Partial | Low | Playwright | Suited to visual-regression tooling (e.g. screenshot diffing) rather than a simple structural assertion; confirmed by both PDF and docx with no cross-source conflict. |

## Module: Product Detail

| TC ID | Requirement ID | Module | Feature | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Test Type | Design Technique | Automation Candidate | Automation Priority | Suggested Framework | Notes / Assumptions |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_PRODUCTDETAIL_001 | FR-12 | Product Detail | Navigation | Product Detail - Clicking Product Name Opens Detail Page | Verify clicking a product's name on the Inventory page navigates to its Product Detail page with full details. | User is logged in and on the Inventory page. | One in-catalog product | 1. Click a product's name on the Inventory page. | Product Detail page opens (URL matches inventory-item.html?id=<N>) showing description, price, and an Add to Cart button. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_PRODUCTDETAIL_002 | FR-12 | Product Detail | Navigation | Product Detail - Clicking Product Image Opens Detail Page | Verify clicking a product's image on the Inventory page navigates to its Product Detail page. | User is logged in and on the Inventory page. | One in-catalog product | 1. Click a product's image on the Inventory page. | Product Detail page opens showing the same product's description, price, and Add to Cart button. | P3 | Low | Functional, Regression | Equivalence Partitioning | Yes | Low | Playwright |  |
| TC_PRODUCTDETAIL_003 | FR-12 | Product Detail | Add to Cart | Product Detail - Add to Cart Updates Badge | Verify adding a product to the cart from its Product Detail page updates the cart badge. | User is logged in and on a Product Detail page; cart is empty. | One in-catalog product | 1. Open a product's Detail page.<br>2. Click 'Add to cart'.<br>3. Observe the cart badge. | Cart badge increments to 1; the button changes to 'Remove'. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_PRODUCTDETAIL_004 | FR-13 | Product Detail | Navigation | Product Detail - Back to Products Returns to Inventory | Verify the 'Back to Products' button returns the user to the Inventory page. | User is logged in and on a Product Detail page. | N/A | 1. Open a product's Detail page.<br>2. Click 'Back to Products'. | User is returned to the Inventory page (inventory.html) with all 6 products visible. | P3 | Low | Functional, Regression | State Transition Testing | Yes | Low | Playwright |  |

## Module: Cart

| TC ID | Requirement ID | Module | Feature | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Test Type | Design Technique | Automation Candidate | Automation Priority | Suggested Framework | Notes / Assumptions |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_CART_001 | FR-14 | Cart | Add to Cart | Cart - Single Item Added Appears on Cart Page | Verify a single item added to the cart appears correctly on the Cart page. | User is logged in as standard_user; cart is empty. | One in-catalog product (e.g. 'Sauce Labs Backpack') | 1. Add a product to the cart from the Inventory page.<br>2. Click the shopping cart icon.<br>3. Observe the Cart page. | The added product appears on the Cart page with correct name, description, quantity (1), and price. | P1 | Critical | Functional, Smoke, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_CART_002 | FR-14 | Cart | Add to Cart | Cart - Multiple Items Added Independently Appear on Cart Page | Verify multiple different items added to the cart all appear correctly on the Cart page. | User is logged in as standard_user; cart is empty. | Two or more distinct in-catalog products | 1. Add Product A to the cart.<br>2. Add Product B to the cart.<br>3. Open the Cart page. | Both products appear on the Cart page; cart badge shows count 2. | P1 | High | Functional, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_CART_003 | FR-15 | Cart | Remove from Cart | Cart - Remove Item from Cart Page | Verify removing an item from the Cart page removes it and decrements the badge. | Cart contains at least one item. | N/A | 1. Open the Cart page.<br>2. Click 'Remove' on an item.<br>3. Observe the cart contents and badge. | Item is removed from the Cart page; badge count decrements accordingly (badge disappears if cart becomes empty). | P1 | High | Functional, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_CART_004 | FR-16 | Cart | Remove from Inventory | Cart - Remove Item Directly from Inventory Page | Verify an item already in the cart can be removed directly from the Inventory page (button toggles to 'Remove'). | An item has been added to the cart from the Inventory page. | N/A | 1. Add a product to the cart from the Inventory page (button now reads 'Remove').<br>2. Click 'Remove' on the same product on the Inventory page.<br>3. Observe the cart badge. | The button reverts to 'Add to cart'; cart badge decrements accordingly. | P2 | Medium | Functional, Regression | State Transition Testing | Yes | Medium | Playwright |  |
| TC_CART_005 | FR-17 | Cart | Cart Persistence | Cart - Contents Persist Across Inventory/Detail/Cart Navigation | Verify cart contents persist as the user navigates between Inventory, Product Detail, and Cart pages within the same session. | An item has been added to the cart. | N/A | 1. Add a product to the cart from the Inventory page.<br>2. Navigate to a Product Detail page and back to Inventory.<br>3. Open the Cart page. | The previously added product is still present in the cart throughout navigation. | P2 | Medium | Functional, Regression | State Transition Testing | Yes | Medium | Playwright |  |
| TC_CART_006 | FR-17 | Cart | Navigation | Cart - Continue Shopping Returns to Inventory | Verify the 'Continue Shopping' button on the Cart page returns the user to the Inventory page. | User is on the Cart page. | N/A | 1. Open the Cart page.<br>2. Click 'Continue Shopping'. | User is returned to the Inventory page with cart contents unchanged. | P3 | Low | Functional, Regression | State Transition Testing | Yes | Low | Playwright |  |
| TC_CART_007 | FR-17 | Cart | Boundary | Cart - Empty Cart Displays Correctly | Verify the Cart page renders correctly with zero items and no application error. | Cart is empty (no items added, or all items removed). | N/A | 1. Ensure the cart is empty.<br>2. Open the Cart page. | Cart page displays with no line items and no cart badge; no application error occurs. | P3 | Low | Functional, Regression | Boundary Value Analysis | Yes | Low | Playwright |  |
| TC_CART_008 | FR-28 | Cart | Defect Verification | Cart - problem_user's Remove Button Behavior | Verify (or document) whether problem_user's cart 'Remove' button is non-functional, per the PDF's documented defect (disputed by the docx — see Gap Analysis conflict). | User is logged in as problem_user with at least one item in the cart. | Username: problem_user; Password: secret_sauce | 1. Log in as problem_user and add a product to the cart.<br>2. Open the Cart page.<br>3. Click 'Remove' on the item. | Per the PDF: the item is NOT removed (button is non-functional). Per the docx: this defect is not confirmed for problem_user. Record actual observed behavior and reconcile with the Gap Analysis conflict before hard-asserting either outcome. | P2 | Medium | Functional, Regression | Error Guessing | Partial | Medium | Playwright | Direct conflict between source PRDs (GapAnalysis.md Conflicting Requirements) — do not automate a hard assertion until confirmed against the live application. |

## Module: Checkout

| TC ID | Requirement ID | Module | Feature | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Test Type | Design Technique | Automation Candidate | Automation Priority | Suggested Framework | Notes / Assumptions |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_CHECKOUT_001 | FR-18 | Checkout | Navigation | Checkout - Checkout Button Navigates to Step 1 | Verify clicking 'Checkout' on the Cart page navigates to Checkout Step 1 (Customer Information). | Cart contains at least one item. | N/A | 1. Open the Cart page with at least one item.<br>2. Click 'Checkout'. | User is navigated to checkout-step-one.html (Customer Information form). | P1 | Critical | Functional, Smoke, Regression | State Transition Testing | Yes | High | Playwright |  |
| TC_CHECKOUT_002 | FR-19 | Checkout | Mandatory Field Validation | Checkout - Blank First Name Blocked | Verify Checkout Step 1 is rejected with an inline error when First Name is blank. | User is on Checkout Step 1. | First Name: (blank); Last Name: Doe; Postal Code: 12345 | 1. Leave First Name blank; fill Last Name and Postal Code.<br>2. Click 'Continue'. | An inline error message is displayed; user remains on Checkout Step 1. | P1 | High | Functional, Regression | Equivalence Partitioning | Yes | High | Playwright | Exact error string not documented (GAP-FR-01); assert error visibility, not exact text, until confirmed. |
| TC_CHECKOUT_003 | FR-19 | Checkout | Mandatory Field Validation | Checkout - Blank Last Name Blocked | Verify Checkout Step 1 is rejected with an inline error when Last Name is blank. | User is on Checkout Step 1. | First Name: Jane; Last Name: (blank); Postal Code: 12345 | 1. Fill First Name and Postal Code; leave Last Name blank.<br>2. Click 'Continue'. | An inline error message is displayed; user remains on Checkout Step 1. | P1 | High | Functional, Regression | Equivalence Partitioning | Yes | High | Playwright | Exact error string not documented (GAP-FR-01). |
| TC_CHECKOUT_004 | FR-19 | Checkout | Mandatory Field Validation | Checkout - Blank Postal Code Blocked | Verify Checkout Step 1 is rejected with an inline error when Postal Code is blank. | User is on Checkout Step 1. | First Name: Jane; Last Name: Doe; Postal Code: (blank) | 1. Fill First Name and Last Name; leave Postal Code blank.<br>2. Click 'Continue'. | An inline error message is displayed; user remains on Checkout Step 1. | P1 | High | Functional, Regression | Equivalence Partitioning | Yes | High | Playwright | Exact error string not documented (GAP-FR-01). |
| TC_CHECKOUT_005 | FR-19 | Checkout | Navigation | Checkout - Valid Step 1 Submission Proceeds to Step 2 | Verify submitting valid First Name, Last Name, and Postal Code on Step 1 navigates to Step 2 (Order Overview). | User is on Checkout Step 1; cart contains at least one item. | First Name: Jane; Last Name: Doe; Postal Code: 12345 | 1. Fill First Name, Last Name, and Postal Code with valid values.<br>2. Click 'Continue'. | User is navigated to checkout-step-two.html (Order Overview). | P1 | Critical | Functional, Smoke, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_CHECKOUT_006 | FR-20 | Checkout | Order Overview | Checkout - Step 2 Displays Correct Items, Tax, and Total | Verify the Order Overview page displays the correct cart items, item total, tax, and grand total. | User has completed Checkout Step 1 with items in the cart. | One or more cart items with known prices | 1. Complete Checkout Step 1 with valid data.<br>2. Observe the Order Overview page. | All cart items are listed with correct price; item total, tax, and grand total are displayed (grand total = item total + tax). | P1 | High | Functional, Regression | Decision Table Testing | Yes | High | Playwright | Exact tax formula is not documented (GAP-FR-02); assert grand total = item total + displayed tax rather than a hardcoded expected amount. |
| TC_CHECKOUT_007 | FR-21 | Checkout | Order Completion | Checkout - Finish Completes Purchase and Clears Cart | Verify clicking 'Finish' on the Order Overview page completes the purchase, clears the cart, and navigates to Order Confirmation. | User is on Checkout Step 2 (Order Overview). | N/A | 1. On the Order Overview page, click 'Finish'. | User is navigated to checkout-complete.html; a success message is shown; the cart badge is cleared. | P1 | Critical | Functional, Smoke, Regression | State Transition Testing | Yes | High | Playwright |  |
| TC_CHECKOUT_008 | FR-22 | Checkout | Alternate Flow | Checkout - Cancel on Step 1 Returns to Cart | Verify clicking 'Cancel' on Checkout Step 1 returns the user to the Cart page. | User is on Checkout Step 1. | N/A | 1. On Checkout Step 1, click 'Cancel'. | User is returned to the Cart page with cart contents unchanged. | P2 | Medium | Functional, Regression | State Transition Testing | Yes | Medium | Playwright | Confirmed against the live application on 2026-08-07 (GAP-FR-05 resolved) — Step 1 Cancel returns to Cart; Step 2 Cancel returns to Inventory instead (see TC_CHECKOUT_009). The two Cancel buttons do NOT behave identically. |
| TC_CHECKOUT_009 | FR-22 | Checkout | Alternate Flow | Checkout - Cancel on Step 2 Returns to Inventory | Verify clicking 'Cancel' on the Order Overview page returns the user to the Inventory page. | User is on Checkout Step 2 (Order Overview). | N/A | 1. On the Order Overview page, click 'Cancel'. | User is returned to the Inventory page (inventory.html); cart contents unchanged. | P2 | Medium | Functional, Regression | State Transition Testing | Yes | Medium | Playwright | Confirmed against the live application on 2026-08-07 — unlike Step 1 Cancel (which returns to Cart), Step 2 Cancel returns to Inventory, not Cart. This resolves GAP-FR-05: the two Cancel buttons do NOT behave identically. |
| TC_CHECKOUT_010 | FR-29 | Checkout | Defect Verification | Checkout - error_user May Throw a Random Error During Checkout | Verify (or document) error_user's non-deterministic error behavior during checkout interactions, per the docx. | User is logged in as error_user with items in the cart. | Username: error_user; Password: secret_sauce | 1. Log in as error_user and add a product to the cart.<br>2. Proceed through the checkout flow (Step 1 -> Step 2 -> Finish).<br>3. Observe for any runtime error or broken state at each step. | Checkout either completes normally or exhibits a runtime error consistent with error_user's documented random-error behavior; do not hard-assert a single deterministic outcome. | P3 | Low | Functional, Regression | Error Guessing | Partial | Low | Playwright | Behavior is explicitly documented as 'random' (docx §8) — recommend logging/observing rather than hard-asserting. |
| TC_CHECKOUT_011 | FR-28 | Checkout | Defect Verification | Checkout - problem_user's Last Name Field May Fail | Verify (or document) whether problem_user's Last Name field fails during checkout, per the docx's documented defect (not corroborated by the PDF — see Gap Analysis conflict). | User is logged in as problem_user with items in the cart. | Username: problem_user; Password: secret_sauce; First Name: Jane; Last Name: Doe; Postal Code: 12345 | 1. Log in as problem_user and add a product to the cart.<br>2. Proceed to Checkout Step 1 and fill in valid First Name, Last Name, and Postal Code.<br>3. Click 'Continue' and observe whether the Last Name field is accepted. | Per the docx: the Last Name field 'may fail'. Per the PDF: this specific defect is not mentioned for problem_user. Record actual observed behavior and reconcile with the Gap Analysis conflict before hard-asserting either outcome. | P2 | Medium | Functional, Regression | Error Guessing | Partial | Medium | Playwright | Direct conflict between source PRDs (GapAnalysis.md Conflicting Requirements) — do not automate a hard assertion until confirmed against the live application. |
| TC_CHECKOUT_012 | FR-19 | Checkout | Boundary | Checkout - Postal Code Accepts Long/Alphanumeric Value Without Error | Verify the Postal Code field accepts an unusually long or alphanumeric value without causing an application error, given the exact format constraint is undocumented. | User is on Checkout Step 1. | Postal Code: 'A1B2C3-LONGCODE-0001' (Assumption — format unconfirmed, GAP-BR-01) | 1. Fill First Name and Last Name with valid values.<br>2. Enter a long alphanumeric value in Postal Code.<br>3. Click 'Continue'. | Application either accepts the value and proceeds to Step 2, or shows a clear format validation message; no application crash or unhandled error occurs. | P3 | Low | Functional, Regression | Boundary Value Analysis | Yes | Low | Playwright | Postal Code format/length rule is not documented (GAP-BR-01). |

## Module: Order Confirmation

| TC ID | Requirement ID | Module | Feature | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Test Type | Design Technique | Automation Candidate | Automation Priority | Suggested Framework | Notes / Assumptions |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_ORDERCONFIRM_001 | FR-23 | Order Confirmation | Success Message | Order Confirmation - Success Message Displayed After Checkout | Verify the Order Confirmation page displays a success message after completing checkout. | User has just completed 'Finish' on Checkout Step 2. | N/A | 1. Complete the checkout flow through 'Finish'.<br>2. Observe the Order Confirmation page (checkout-complete.html). | A success message/header ('.complete-header') is displayed confirming order completion. | P1 | Critical | Functional, Smoke, Regression | Equivalence Partitioning | Yes | High | Playwright |  |
| TC_ORDERCONFIRM_002 | FR-24 | Order Confirmation | Navigation | Order Confirmation - Back Home Navigates to Inventory | Verify the 'Back Home' button on the Order Confirmation page navigates to the Inventory/Products page. | User is on the Order Confirmation page. | N/A | 1. On the Order Confirmation page, click 'Back Home'. | User is navigated to the Inventory page (inventory.html). | P2 | Medium | Functional, Regression | State Transition Testing | Yes | Medium | Playwright |  |
| TC_ORDERCONFIRM_003 | FR-21 | Order Confirmation | Cart State | Order Confirmation - Cart Is Empty After Order Completion | Verify the cart badge is cleared/empty after a successful checkout completion. | User has just completed checkout with items that were in the cart. | N/A | 1. Complete the checkout flow through 'Finish'.<br>2. Click 'Back Home'.<br>3. Observe the cart badge on the Inventory page. | No cart badge is displayed (cart is empty) on the Inventory page. | P1 | High | Functional, Regression | State Transition Testing | Yes | High | Playwright |  |

## Module: Navigation

| TC ID | Requirement ID | Module | Feature | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Test Type | Design Technique | Automation Candidate | Automation Priority | Suggested Framework | Notes / Assumptions |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_MENU_001 | FR-25 | Navigation | Menu Display | Menu - Hamburger Menu Displays All Expected Links | Verify opening the hamburger menu displays All Items, About, Logout, and Reset App State. | User is logged in (any page post-login). | N/A | 1. Click the hamburger menu icon.<br>2. Observe the menu items. | Menu displays exactly: All Items, About, Logout, Reset App State. | P2 | Medium | Functional, Regression | Equivalence Partitioning | Yes | Medium | Playwright |  |
| TC_MENU_002 | FR-25 | Navigation | Navigation | Menu - All Items Navigates to Inventory | Verify selecting 'All Items' from the hamburger menu navigates to the Inventory page. | User is logged in on a page other than Inventory (e.g. Cart). | N/A | 1. Open the hamburger menu.<br>2. Click 'All Items'. | User is navigated to the Inventory page. | P3 | Low | Functional, Regression | State Transition Testing | Yes | Low | Playwright |  |
| TC_MENU_003 | FR-26 | Navigation | Reset App State | Menu - Reset App State Clears the Cart Without Logout | Verify 'Reset App State' clears the cart contents without logging the user out. | User is logged in with at least one item in the cart. | N/A | 1. Add one or more products to the cart.<br>2. Open the hamburger menu and click 'Reset App State'.<br>3. Observe the cart badge and login state. | Cart badge is cleared (cart is empty); user remains logged in on the current page. | P2 | Medium | Functional, Regression | State Transition Testing | Yes | Medium | Playwright |  |
| TC_MENU_004 | FR-26 | Navigation | Reset App State | Menu - Reset App State Resets Sort Order Without Logout | Verify 'Reset App State' resets the product sort order to default without logging the user out. | User is logged in with a non-default sort order applied on Inventory. | Sort applied: 'Price (high to low)' | 1. On the Inventory page, select a non-default sort order.<br>2. Open the hamburger menu and click 'Reset App State'.<br>3. Observe the sort dropdown and product order. | Sort order resets to the default; user remains logged in. | P3 | Low | Functional, Regression | State Transition Testing | Yes | Low | Playwright |  |
| TC_MENU_005 | FR-27 | Navigation | Logout | Menu - Logout Ends Session and Returns to Login | Verify selecting 'Logout' from the hamburger menu ends the session and returns the user to the Login page. | User is logged in. | N/A | 1. Open the hamburger menu.<br>2. Click 'Logout'. | User is redirected to the Login page (https://www.saucedemo.com/); session is ended. | P1 | Critical | Functional, Smoke, Regression | State Transition Testing | Yes | High | Playwright |  |
| TC_MENU_006 | FR-25 | Navigation | About Link | Menu - About Navigates Away from the Application | Verify (or document) where the 'About' menu link navigates to, since the exact destination is undocumented. | User is logged in. | N/A | 1. Open the hamburger menu.<br>2. Click 'About'.<br>3. Observe the resulting URL/page. | Browser navigates away from the SauceDemo app (exact destination to be recorded and confirmed — GAP-FR-04); no application error occurs. | P4 | Low | Functional, Regression | Equivalence Partitioning | Partial | Low | Playwright | 'About' destination is not documented in either source (GAP-FR-04). |

---

# Traceability Summary (Requirement -> Test Case)

| Requirement ID | Test Case IDs |
|-----------------|----------------|
| FR-01 | TC_LOGIN_001 |
| FR-02 | TC_LOGIN_002 |
| FR-03 | TC_LOGIN_003 |
| FR-04 | TC_LOGIN_004 |
| FR-05 | TC_LOGIN_005 |
| FR-06 | TC_LOGIN_006 |
| FR-07 | TC_LOGIN_007, TC_LOGIN_008, TC_LOGIN_009 |
| FR-08 | TC_LOGIN_010 |
| FR-09 | TC_INVENTORY_001 |
| FR-10 | TC_INVENTORY_002, TC_INVENTORY_003, TC_INVENTORY_004, TC_INVENTORY_005 |
| FR-11 | TC_INVENTORY_006 |
| FR-12 | TC_PRODUCTDETAIL_001, TC_PRODUCTDETAIL_002, TC_PRODUCTDETAIL_003 |
| FR-13 | TC_PRODUCTDETAIL_004 |
| FR-14 | TC_CART_001, TC_CART_002 |
| FR-15 | TC_CART_003 |
| FR-16 | TC_CART_004 |
| FR-17 | TC_CART_005, TC_CART_006, TC_CART_007 |
| FR-18 | TC_CHECKOUT_001 |
| FR-19 | TC_CHECKOUT_002, TC_CHECKOUT_003, TC_CHECKOUT_004, TC_CHECKOUT_005, TC_CHECKOUT_012 |
| FR-20 | TC_CHECKOUT_006 |
| FR-21 | TC_CHECKOUT_007, TC_ORDERCONFIRM_003 |
| FR-22 | TC_CHECKOUT_008, TC_CHECKOUT_009 |
| FR-23 | TC_ORDERCONFIRM_001 |
| FR-24 | TC_ORDERCONFIRM_002 |
| FR-25 | TC_MENU_001, TC_MENU_002, TC_MENU_006 |
| FR-26 | TC_MENU_003, TC_MENU_004 |
| FR-27 | TC_MENU_005 |
| FR-28 | TC_INVENTORY_007, TC_CART_008, TC_CHECKOUT_011 |
| FR-29 | TC_INVENTORY_008, TC_CHECKOUT_010 |
| FR-30 | TC_INVENTORY_009 |

---

# Automation Recommendation Summary

- Automation Candidate = Yes: 44
- Automation Candidate = Partial (non-deterministic personas, disputed defect behavior, or impractical real-time waits): 8
- Automation Candidate = No: 0
- Recommended framework: Playwright, using the exact locators documented in RequirementAnalysis.md §12 — this application is an unusually strong automation-first candidate since real IDs/CSS classes are already known and the target site is live and public.
- Highest-value automation-first candidates: Login (all personas), Cart, and Checkout happy-path — stable, deterministic, and directly executable against https://www.saucedemo.com/ today.

---

# Assumptions Register

| ID | Assumption | Used In |
|----|------------|---------|
| AS-01 | Post-session-timeout, user is redirected to Login and must re-authenticate | TC_LOGIN_010 |

All assumptions above are also recorded in RequirementAnalysis.md (Section 17) and GapAnalysis.md (Assumptions section). Given this application is live and public, most assumptions can be closed quickly by a direct check against https://www.saucedemo.com/ rather than a stakeholder cycle.

---

# Risks

- The `problem_user` conflict (TC_INVENTORY_007, TC_CART_008, TC_CHECKOUT_011) must be resolved against the live application before any hard pass/fail assertion is trusted for that persona.
- `error_user`'s documented 'random' error behavior (TC_INVENTORY_008, TC_CHECKOUT_010) is not suitable for deterministic automated assertions — treat as observational/logging-only test cases.
- SauceDemo 'may be updated without notice' (source docx) — locator-based automation should be run on a recurring smoke schedule to catch breakage early.

---

# Open Questions

See the Clarification Questions table in GapAnalysis.md for the full list. No new open questions beyond those already logged were identified during test case generation.
