# Functional Test Cases — Amazon E-Commerce Platform

**Prepared By:** AI Functional Test Case Agent
**Generated Date:** 2026-07-28
**Source Inputs:** RequirementAnalysis.md, GapAnalysis.md, PRD (Amazon_E2E_Test_Requirements)
**Standards Applied:** testing-standards.md, testcase-standards.md, naming-conventions-standards.md

Test Case ID format: `TC_<MODULE>_<SEQ>` per naming-conventions-standards.md.
Assumptions carried from Gap Analysis are marked **[ASSUMPTION]** in Test Data / Expected Result where the PRD did not specify exact behavior.

---

## Module 1: User Registration (REQ-001 – REQ-004)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_REG_001 | REQ-001 | Registration - Valid New User | Verify a new user can register with valid details | User not previously registered | Valid name, email, phone, password | 1. Navigate to Registration page 2. Enter all valid mandatory details 3. Submit | Account is created; user is prompted for OTP/email/mobile verification | P1 | Critical | Positive | Yes |
| TC_REG_002 | REQ-002 | Registration - Missing Mandatory Field | Verify system blocks submission when a mandatory field is empty | On Registration page | Email left blank **[ASSUMPTION: email is mandatory]** | 1. Fill all fields except email 2. Submit | Validation error is displayed; account is not created | P1 | High | Negative | Yes |
| TC_REG_003 | REQ-002 | Registration - Invalid Email Format | Verify system rejects invalid email format | On Registration page | `user@@invalid` **[ASSUMPTION: format rule]** | 1. Enter invalid email 2. Fill remaining fields 3. Submit | Format validation error displayed; account not created | P2 | Medium | Negative | Yes |
| TC_REG_004 | REQ-002 | Registration - Invalid Phone Format | Verify system rejects invalid mobile number format | On Registration page | Alphabetic characters in phone field | 1. Enter invalid phone 2. Submit | Format validation error displayed | P2 | Medium | Negative | Yes |
| TC_REG_005 | REQ-004 | Registration - Duplicate Account | Verify duplicate registration is prevented | An account already exists with given email/phone | Existing registered email | 1. Attempt to register using an already-registered email 2. Submit | System prevents duplicate registration and displays an appropriate message | P2 | High | Negative | Yes |
| TC_REG_006 | REQ-003 | Registration - OTP Verification Success | Verify account activation after correct OTP entry | Registration form submitted successfully | Valid OTP sent to email/mobile | 1. Enter the correct OTP 2. Submit | Account is verified and activated | P1 | Critical | Positive | Yes |
| TC_REG_007 | REQ-003 | Registration - Invalid OTP | Verify system rejects incorrect OTP | Registration form submitted, OTP pending | Incorrect OTP value | 1. Enter incorrect OTP 2. Submit | Error displayed; account remains unverified | P1 | High | Negative | Yes |
| TC_REG_008 | REQ-003 | Registration - Expired OTP | Verify system rejects expired OTP **[ASSUMPTION: OTP has a time-based expiry]** | OTP was generated beyond its validity window | Expired OTP | 1. Wait beyond assumed expiry window 2. Enter the expired OTP 3. Submit | Error indicates OTP expired; option to resend is offered | P3 | Medium | Exception | Partial |
| TC_REG_009 | REQ-002 | Registration - Boundary Password Length | Verify password field boundary handling **[ASSUMPTION: min/max length]** | On Registration page | Password of minimum-1 and maximum+1 assumed length | 1. Enter password below minimum length 2. Submit 3. Repeat with password above maximum length | System rejects both out-of-range values with a validation message | P3 | Medium | Boundary | Yes |
| TC_REG_010 | REQ-002 | Registration - Special/Unicode Characters in Name | Verify system handles special/unicode characters in name field | On Registration page | Name containing special characters / unicode | 1. Enter name with special/unicode characters 2. Submit | System either accepts and stores correctly or shows a clear validation message (behavior to be confirmed) | P4 | Low | Edge Case | Partial |

---

## Module 2: Login (REQ-005 – REQ-008)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_LOGIN_001 | REQ-005 | Login - Valid Credentials | Verify successful login with valid credentials | Registered and verified account exists | Valid username/email + password | 1. Navigate to Login page 2. Enter valid credentials 3. Submit | User is redirected to Dashboard/Home page | P1 | Critical | Positive | Yes |
| TC_LOGIN_002 | REQ-007 | Login - Invalid Password | Verify system rejects login with incorrect password | Registered account exists | Valid email + incorrect password | 1. Enter valid email 2. Enter incorrect password 3. Submit | Error message displayed; user remains on Login page | P1 | High | Negative | Yes |
| TC_LOGIN_003 | REQ-007 | Login - Unregistered Email | Verify system rejects login with an unregistered email | No account exists for the given email | Unregistered email + any password | 1. Enter unregistered email 2. Submit | Error message indicates invalid credentials; no account details are disclosed | P1 | High | Negative | Yes |
| TC_LOGIN_004 | REQ-007 | Login - Empty Credentials | Verify system blocks login when fields are blank | On Login page | Blank email and password | 1. Leave both fields blank 2. Submit | Mandatory field validation error displayed | P2 | Medium | Negative | Yes |
| TC_LOGIN_005 | REQ-007 | Login - Repeated Invalid Attempts | Verify system behavior after repeated invalid login attempts **[ASSUMPTION: lockout policy exists]** | Registered account exists | Incorrect password entered multiple times | 1. Enter incorrect password N times **[ASSUMPTION: N to be confirmed]** | Account is locked/throttled or a warning is shown (behavior to be confirmed with BA) | P1 | High | Exception | Partial |
| TC_LOGIN_006 | REQ-006 | Login - OTP/MFA Verification Success | Verify successful login when OTP/MFA is required | Valid credentials entered; OTP/MFA triggered **[ASSUMPTION: conditional trigger]** | Valid OTP | 1. Enter valid credentials 2. Enter correct OTP/MFA code | User is granted dashboard access | P1 | Critical | Positive | Yes |
| TC_LOGIN_007 | REQ-006 | Login - Invalid OTP/MFA | Verify login is blocked with incorrect OTP/MFA code | Valid credentials entered; OTP/MFA triggered | Incorrect OTP code | 1. Enter valid credentials 2. Enter incorrect OTP | Error displayed; dashboard access denied | P1 | High | Negative | Yes |
| TC_LOGIN_008 | REQ-008 | Login - Dashboard Access Verification | Verify dashboard loads correctly after successful login | Login successful | N/A | 1. Complete successful login | Dashboard/Home page displays expected user-specific content | P2 | Medium | Positive | Yes |
| TC_LOGIN_009 | REQ-007 | Login - SQL Injection / Special Characters in Login Fields | Verify system safely handles special characters/injection attempts in login fields | On Login page | `' OR '1'='1` in email/password fields | 1. Enter injection-style string in email/password 2. Submit | Login is rejected safely with no application error exposed; no unauthorized access granted | P1 | Critical | Security | Yes |
| TC_LOGIN_010 | REQ-005 | Login - Browser Refresh During Login | Verify application state after refreshing the browser mid-login | On Login page, credentials entered but not submitted | Valid credentials entered | 1. Enter credentials 2. Refresh browser before submit | Form resets safely; no partial/erroneous session is created | P4 | Low | Edge Case | No |

---

## Module 3: Product Search (REQ-009 – REQ-011)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_SEARCH_001 | REQ-009 | Search - Valid Keyword | Verify search returns relevant results for a valid keyword | User on Home/Search page | Valid product keyword (e.g., "laptop") | 1. Enter keyword in search bar 2. Submit search | Relevant product results are displayed | P1 | Critical | Positive | Yes |
| TC_SEARCH_002 | REQ-009 | Search - No Matching Results | Verify system handles a search with no matching products | User on Search page | Nonsensical/unavailable keyword | 1. Enter a keyword with no matching products 2. Submit | A "no results found" message is displayed; no application error occurs | P2 | Medium | Negative | Yes |
| TC_SEARCH_003 | REQ-009 | Search - Empty Search Query | Verify system behavior when search is submitted with an empty query | User on Search page | Blank search field | 1. Leave search field blank 2. Submit | System either shows default/popular products or a validation prompt (behavior to be confirmed) | P3 | Low | Edge Case | Partial |
| TC_SEARCH_004 | REQ-011 | Search - Autosuggestions Displayed | Verify search suggestions appear while typing | User on Search page | Partial keyword (e.g., "lap") | 1. Begin typing a partial keyword | Relevant suggestions are displayed in a dropdown | P2 | Medium | Positive | Yes |
| TC_SEARCH_005 | REQ-010 | Search - Category Navigation | Verify user can navigate to a product category | User on Home page | Valid category (e.g., "Electronics") | 1. Click on a category from navigation menu | Category page displays products belonging to that category only | P2 | Medium | Positive | Yes |
| TC_SEARCH_006 | REQ-011 | Search - Apply Filters | Verify filters narrow down search results correctly | Search results displayed | Filter criteria (e.g., price range, brand) | 1. Apply one or more filters | Displayed results match the applied filter criteria | P2 | Medium | Positive | Yes |
| TC_SEARCH_007 | REQ-011 | Search - Apply Sorting | Verify sorting changes result order correctly | Search results displayed | Sort option (e.g., Price Low-to-High) | 1. Select a sort option | Results are reordered according to the selected sort criteria | P2 | Medium | Positive | Yes |
| TC_SEARCH_008 | REQ-009 | Search - Special Characters in Query | Verify system safely handles special characters in the search field | User on Search page | `<script>`, `%`, `&` etc. | 1. Enter special characters as search query 2. Submit | System handles input safely without error or script execution | P2 | High | Security | Yes |

---

## Module 4: Product Details (REQ-012 – REQ-013)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_PDP_001 | REQ-012 | Product Details - Image, Price, Ratings Display | Verify product details page displays image, price, ratings, and reviews | Product exists in catalog | Valid product ID | 1. Navigate to a product's details page | Product image, price, ratings, and reviews are displayed correctly | P2 | Medium | Positive | Yes |
| TC_PDP_002 | REQ-013 | Product Details - Stock Availability Display | Verify in-stock product shows correct availability | Product is in stock | In-stock product | 1. Open product details page | "In Stock" status and delivery estimate are displayed | P2 | Medium | Positive | Yes |
| TC_PDP_003 | REQ-013 | Product Details - Out of Stock Handling | Verify out-of-stock product is clearly indicated and cannot be added to cart | Product is out of stock | Out-of-stock product | 1. Open product details page 2. Attempt to add to cart | "Out of Stock" is displayed; Add to Cart is disabled or blocked | P1 | High | Negative | Yes |
| TC_PDP_004 | REQ-013 | Product Details - Delivery Estimate Display | Verify delivery availability/estimate is shown correctly | Product exists with delivery info | Valid pincode/address | 1. Open product details page 2. Check delivery estimate section | Estimated delivery date/availability is displayed | P3 | Medium | Positive | Yes |
| TC_PDP_005 | REQ-012 | Product Details - No Reviews Available | Verify page handles a product with no reviews gracefully | Product has zero reviews | Product with no reviews | 1. Open product details page | Reviews section shows an appropriate "no reviews yet" message, no error | P3 | Low | Edge Case | Partial |

---

## Module 5: Cart Management (REQ-014 – REQ-018)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_CART_001 | REQ-014 | Cart - Add Single Product | Verify a product can be added to the cart | Product available in stock | One valid product | 1. Open product 2. Click "Add to Cart" | Product is added to cart; cart count increments | P1 | Critical | Positive | Yes |
| TC_CART_002 | REQ-015 | Cart - Add Multiple Products | Verify multiple different products can be added to the cart | Multiple products in stock | 3 distinct products | 1. Add first product to cart 2. Add second product 3. Add third product | All three products appear in the cart with correct details | P1 | Critical | Positive | Yes |
| TC_CART_003 | REQ-016 | Cart - Increase Quantity | Verify quantity of a cart item can be increased | Product already in cart | Existing cart item | 1. Open cart 2. Increase quantity of an item | Quantity updates; cart total recalculates correctly | P1 | High | Positive | Yes |
| TC_CART_004 | REQ-016 | Cart - Decrease Quantity | Verify quantity of a cart item can be decreased | Product in cart with quantity > 1 | Existing cart item, qty=2 | 1. Open cart 2. Decrease quantity | Quantity updates; cart total recalculates correctly | P1 | High | Positive | Yes |
| TC_CART_005 | REQ-016 | Cart - Quantity Boundary (Zero) | Verify decreasing quantity to zero removes the item **[ASSUMPTION]** | Product in cart with quantity = 1 | Existing cart item, qty=1 | 1. Decrease quantity below 1 | Item is removed from cart, or a minimum-quantity message is shown | P3 | Medium | Boundary | Yes |
| TC_CART_006 | REQ-016 | Cart - Quantity Exceeds Available Stock | Verify system prevents quantity from exceeding available stock | Product with limited stock | Quantity greater than available stock | 1. Attempt to set quantity higher than stock | System restricts quantity and/or displays a stock-limit message | P2 | High | Negative | Yes |
| TC_CART_007 | REQ-017 | Cart - Remove Product | Verify a product can be removed from the cart | Product in cart | Existing cart item | 1. Open cart 2. Click "Remove" on an item | Item is removed; cart total recalculates | P1 | High | Positive | Yes |
| TC_CART_008 | REQ-018 | Cart - Total Calculation Accuracy | Verify cart total is calculated correctly for multiple items | Multiple items in cart with known prices/quantities | Known product prices and quantities | 1. Add multiple items with known prices 2. View cart total | Cart total equals the sum of (price × quantity) for all items **[ASSUMPTION: tax/shipping formula unconfirmed]** | P1 | Critical | Positive | Yes |
| TC_CART_009 | REQ-014 | Cart - Empty Cart State | Verify empty cart is handled and displayed correctly | No items added to cart | Empty cart | 1. Navigate to cart with no items added | An "empty cart" message is displayed; checkout option is disabled | P2 | Medium | Edge Case | Yes |
| TC_CART_010 | REQ-018 | Cart - Persistence After Browser Refresh | Verify cart items persist after a page/browser refresh | Items already added to cart | Existing cart items | 1. Add items to cart 2. Refresh browser | Cart items remain intact after refresh **[ASSUMPTION: persistence behavior]** | P3 | Medium | Edge Case | Partial |

---

## Module 6: Checkout (REQ-019 – REQ-022)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_CHK_001 | REQ-019 | Checkout - Proceed from Cart | Verify user can proceed to checkout from a non-empty cart | Cart has at least one item | Valid cart with items | 1. Open cart 2. Click "Proceed to Checkout" | User is navigated to the checkout page | P1 | Critical | Positive | Yes |
| TC_CHK_002 | REQ-019 | Checkout - Blocked with Empty Cart | Verify checkout cannot proceed with an empty cart | Cart is empty | Empty cart | 1. Attempt to access checkout directly with an empty cart | User is redirected/blocked with an appropriate message | P2 | Medium | Negative | Yes |
| TC_CHK_003 | REQ-020 | Checkout - Add New Shipping Address | Verify a new shipping address can be added | User on Checkout page | Valid address details | 1. Click "Add Address" 2. Enter valid address details 3. Save | New address is saved and available for selection | P1 | Critical | Positive | Yes |
| TC_CHK_004 | REQ-021 | Checkout - Invalid/Incomplete Address | Verify system rejects an incomplete shipping address | User on Add Address form | Address missing mandatory fields **[ASSUMPTION: mandatory fields]** | 1. Leave a mandatory address field blank 2. Save | Validation error displayed; address not saved | P1 | High | Negative | Yes |
| TC_CHK_005 | REQ-020 | Checkout - Select Existing Address | Verify user can select a previously saved address | At least one saved address exists | Existing saved address | 1. On Checkout page, select a saved address | Selected address is applied to the order | P2 | Medium | Positive | Yes |
| TC_CHK_006 | REQ-022 | Checkout - Select Delivery Preference | Verify user can select a delivery preference/speed | User on Checkout page with address selected | Delivery option (e.g., Standard/Express) | 1. Select a delivery preference | Selected delivery option and its impact on cost/date are reflected on the order summary | P2 | Medium | Positive | Yes |
| TC_CHK_007 | REQ-021 | Checkout - Unsupported Delivery Location | Verify system handles an address in an unsupported delivery area **[ASSUMPTION]** | Address entered is in a non-serviceable area | Address outside serviceable pincode | 1. Enter an address outside the serviceable area | System displays a clear message that delivery is unavailable | P2 | Medium | Negative | Yes |
| TC_CHK_008 | REQ-019 | Checkout - Browser Back Navigation | Verify application state is consistent when navigating back from checkout | User midway through checkout | N/A | 1. Proceed to checkout 2. Click browser Back button | Cart/checkout state remains consistent; no data loss or duplicate order occurs | P3 | Medium | Edge Case | No |

---

## Module 7: Coupons and Offers (REQ-023 – REQ-025)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_COUP_001 | REQ-023 | Coupon - Apply Valid Coupon Code | Verify a valid coupon code applies the correct discount | User at checkout/cart with eligible order | Valid, active coupon code | 1. Enter a valid coupon code 2. Apply | Discount is applied and reflected in the order total | P1 | Critical | Positive | Yes |
| TC_COUP_002 | REQ-023 | Coupon - Invalid Coupon Code | Verify system rejects an invalid/non-existent coupon code | User at checkout/cart | Invalid coupon string | 1. Enter an invalid coupon code 2. Apply | Error message displayed; no discount applied | P1 | High | Negative | Yes |
| TC_COUP_003 | REQ-023 | Coupon - Expired Coupon Code | Verify system rejects an expired coupon code | Coupon exists but is past its expiry date | Expired coupon code | 1. Enter an expired coupon code 2. Apply | Error indicates the coupon has expired; no discount applied | P2 | Medium | Negative | Yes |
| TC_COUP_004 | REQ-023 | Coupon - Below Minimum Order Value | Verify coupon is rejected if order does not meet minimum value **[ASSUMPTION: minimum order rule exists]** | Cart total below assumed minimum | Coupon requiring minimum order value | 1. Apply coupon with cart total below minimum | Error indicates minimum order value not met | P2 | Medium | Negative | Yes |
| TC_COUP_005 | REQ-024 | Offers - Applicable Promotional Offer Displayed | Verify eligible promotional offers are displayed to the user | An active promotional offer exists for the product/cart | Eligible cart/product | 1. View cart/product eligible for a promotional offer | Offer is clearly displayed with applicable terms | P2 | Medium | Positive | Yes |
| TC_COUP_006 | REQ-025 | Coupon - Discount Calculation Accuracy | Verify the discount amount is calculated correctly against cart total | Valid coupon applied | Known cart total and known coupon percentage/value | 1. Apply coupon 2. Verify computed discount and final total | Discount and final total match expected calculation **[ASSUMPTION: exact formula pending BA confirmation]** | P1 | Critical | Positive | Yes |
| TC_COUP_007 | REQ-023 | Coupon - Remove Applied Coupon | Verify a user can remove an already-applied coupon | Coupon currently applied to cart | Cart with applied coupon | 1. Click "Remove Coupon" | Coupon is removed and cart total reverts to pre-discount value | P3 | Medium | Positive | Yes |
| TC_COUP_008 | REQ-023 | Coupon - Multiple Coupons Combined | Verify system behavior when attempting to apply a second coupon **[ASSUMPTION: stacking not supported]** | One coupon already applied | Second valid coupon code | 1. With one coupon applied, attempt to apply a second | System either replaces, rejects, or stacks per business rule (behavior to be confirmed) | P3 | Medium | Exception | Partial |

---

## Module 8: Payment (REQ-026 – REQ-028)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_PAY_001 | REQ-026 | Payment - Successful Card Payment | Verify successful order placement using a valid Credit/Debit Card | User at payment step with valid order | Valid test card details | 1. Select Card payment method 2. Enter valid card details 3. Confirm payment | Payment succeeds; order is generated and confirmation is shown | P1 | Critical | Positive | Yes |
| TC_PAY_002 | REQ-026 | Payment - Successful UPI Payment | Verify successful order placement using UPI | User at payment step with valid order | Valid UPI ID | 1. Select UPI payment method 2. Enter valid UPI ID 3. Confirm payment | Payment succeeds; order is generated | P1 | Critical | Positive | Yes |
| TC_PAY_003 | REQ-026 | Payment - Successful Net Banking Payment | Verify successful order placement using Net Banking | User at payment step with valid order | Valid test bank account | 1. Select Net Banking 2. Choose bank 3. Complete authentication 4. Confirm | Payment succeeds; order is generated | P1 | Critical | Positive | Yes |
| TC_PAY_004 | REQ-026 | Payment - Successful Wallet Payment | Verify successful order placement using a Wallet | User at payment step; wallet has sufficient balance | Wallet with sufficient balance | 1. Select Wallet payment 2. Confirm payment | Payment succeeds; order is generated; wallet balance is debited | P1 | Critical | Positive | Yes |
| TC_PAY_005 | REQ-027 | Payment - Declined Card Payment | Verify system handles a declined card payment gracefully | User at payment step | Card configured to be declined (test data) | 1. Select Card payment 2. Enter card details that will be declined 3. Confirm | Payment fails with a clear error message; no order is generated; cart/order state remains recoverable | P1 | Critical | Negative | Yes |
| TC_PAY_006 | REQ-027 | Payment - Invalid Card Details | Verify system rejects invalid card number/CVV/expiry format | User at payment step | Invalid card number format | 1. Enter an invalid card number 2. Submit | Format validation error displayed before payment is attempted | P2 | High | Negative | Yes |
| TC_PAY_007 | REQ-027 | Payment - Expired Card | Verify system rejects an expired card | User at payment step | Card with expiry date in the past | 1. Enter an expired card's details 2. Submit | Error indicates the card has expired; payment is not processed | P2 | High | Negative | Yes |
| TC_PAY_008 | REQ-027 | Payment - Insufficient Wallet Balance | Verify system rejects payment when wallet balance is insufficient | Wallet balance lower than order total | Wallet with insufficient balance | 1. Select Wallet payment 2. Confirm | Error indicates insufficient balance; payment is not processed | P2 | High | Negative | Yes |
| TC_PAY_009 | REQ-027 | Payment - Gateway Timeout/Network Failure | Verify system behavior when the payment gateway times out **[ASSUMPTION: retry/recovery flow]** | Payment gateway simulated as unresponsive | Any valid payment method | 1. Initiate payment 2. Simulate gateway timeout | User is informed of the failure; order is not duplicated; retry option is offered (behavior to be confirmed) | P1 | Critical | Exception | Partial |
| TC_PAY_010 | REQ-028 | Payment - Order Generated on Success | Verify an order record is generated immediately after successful payment | Payment completed successfully | N/A | 1. Complete a successful payment | Order is created with correct items, address, and amount | P1 | Critical | Positive | Yes |
| TC_PAY_011 | REQ-027 | Payment - Duplicate Submission Prevention | Verify multiple rapid clicks on "Pay Now" do not create duplicate orders/charges | User at payment confirmation step | N/A | 1. Click "Pay Now" multiple times in rapid succession | Only a single payment/order is processed | P1 | Critical | Negative | Yes |

---

## Module 9: Order Confirmation (REQ-029 – REQ-030)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_ORD_001 | REQ-029 | Order Confirmation - Summary Accuracy | Verify order summary reflects correct items, quantities, address, and total | Order successfully placed | Completed order | 1. View order confirmation page | Items, quantities, shipping address, and total match what was ordered | P1 | Critical | Positive | Yes |
| TC_ORD_002 | REQ-030 | Order Confirmation - Email Notification | Verify order confirmation email is sent after successful order | Order successfully placed; valid email on file | Valid registered email | 1. Complete an order 2. Check inbox for confirmation email | Confirmation email is received with correct order details | P2 | High | Positive | Yes |
| TC_ORD_003 | REQ-030 | Order Confirmation - SMS Notification | Verify order confirmation SMS is sent after successful order | Order successfully placed; valid phone on file | Valid registered phone number | 1. Complete an order 2. Check SMS for confirmation | Confirmation SMS is received with correct order details | P2 | High | Positive | Yes |
| TC_ORD_004 | REQ-030 | Order Confirmation - Notification Failure Handling | Verify system behavior if email/SMS delivery fails **[ASSUMPTION: fallback behavior]** | Notification service simulated as unavailable | Order placed while notification service is down | 1. Complete an order while notification service is unavailable | Order is still confirmed within the app; notification failure does not block order completion | P3 | Medium | Exception | Partial |
| TC_ORD_005 | REQ-029 | Order Confirmation - Order ID Uniqueness | Verify each order is assigned a unique order ID/number | Multiple orders placed | Two or more completed orders | 1. Place two separate orders 2. Compare order IDs | Each order has a distinct, unique identifier | P2 | Medium | Positive | Yes |

---

## Module 10: Logout (REQ-031 – REQ-032)

| Test Case ID | Requirement ID | Test Scenario | Objective | Preconditions | Test Data | Test Steps | Expected Result | Priority | Severity | Type | Automation Candidate |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_LOGOUT_001 | REQ-031 | Logout - Successful Logout | Verify user can log out successfully from the application | User is logged in | Active session | 1. Click "Logout" | User is redirected to the login/home page; session is terminated | P2 | Medium | Positive | Yes |
| TC_LOGOUT_002 | REQ-032 | Logout - Session Invalidated | Verify session is securely invalidated after logout | User has just logged out | Post-logout browser state | 1. Log out 2. Use browser Back button to return to an authenticated page | User is redirected to login; authenticated content is not accessible | P1 | High | Security | Yes |
| TC_LOGOUT_003 | REQ-032 | Logout - Session Timeout (Auto-Logout) | Verify session expires automatically after prolonged inactivity **[ASSUMPTION: timeout duration]** | User logged in and idle | Idle session beyond assumed timeout | 1. Leave session idle beyond the assumed timeout duration 2. Attempt an action | User is logged out automatically and prompted to log in again | P3 | Medium | Exception | Partial |
| TC_LOGOUT_004 | REQ-031 | Logout - Direct URL Access Post-Logout | Verify authenticated pages cannot be accessed via direct URL after logout | User has logged out | Bookmarked/direct authenticated URL | 1. Log out 2. Directly navigate to an authenticated-only URL | User is redirected to the login page | P1 | High | Security | Yes |

---

## Functional Coverage Summary

| Module | Total Test Cases | Positive | Negative | Boundary/Edge | Exception/Security |
|---|---:|---:|---:|---:|---:|
| User Registration | 10 | 2 | 4 | 3 | 1 |
| Login | 10 | 4 | 4 | 0 | 2 |
| Product Search | 8 | 5 | 2 | 1 | 1 (embedded above) |
| Product Details | 5 | 3 | 1 | 1 | 0 |
| Cart Management | 10 | 6 | 2 | 2 | 0 |
| Checkout | 8 | 5 | 2 | 1 | 0 |
| Coupons and Offers | 8 | 4 | 3 | 0 | 1 |
| Payment | 11 | 5 | 5 | 0 | 1 |
| Order Confirmation | 5 | 4 | 0 | 0 | 1 |
| Logout | 4 | 1 | 0 | 1 | 2 |
| **Total** | **79** | | | | |

---

## Clarifications Required

All items marked **[ASSUMPTION]** above correspond one-to-one with the Gap Analysis Report (07-outputs/GapAnalysis/GapAnalysis.md). Key clarifications needed before automation/final sign-off:

1. Exact mandatory fields and format rules for Registration/Checkout/Payment.
2. Login lockout policy and OTP/MFA trigger conditions.
3. Cart quantity limits and cart total/discount calculation formula.
4. Guest checkout support.
5. Coupon stacking, expiry, and minimum-order rules.
6. Payment failure/timeout recovery behavior.
7. Notification (email/SMS) fallback behavior.
8. Session timeout duration for auto-logout.

---

## Automation Recommendations

High-value, high-frequency, stable-flow candidates for early automation: Login (TC_LOGIN_001/002/006), Cart Add/Update/Remove (TC_CART_001-004/007), Checkout happy path (TC_CHK_001/003), Payment happy paths (TC_PAY_001-004/010), and Order Confirmation summary (TC_ORD_001). Recommended framework: Playwright or Selenium with POM, per automation-standards.md.
