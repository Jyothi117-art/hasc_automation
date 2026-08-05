# Requirement Traceability Matrix (RTM)

---

# Document Information

| Field | Value |
|--------|-------|
| Project Name | Amazon E-Commerce E2E Test Requirements |
| Application | Amazon-like E-Commerce Web Application |
| Prepared By | AI Test Plan Orchestrator (RTM generation) |
| Generated Date | 2026-07-31 |
| Source Documents | 07-outputs/RequirementAnalysis/RequirementAnalysis.md, 07-outputs/TestCases/FunctionalTestCases.md |
| Total Requirements | 30 (FR-01 to FR-30) |
| Requirements Covered | 30 / 30 (100%) |

---

# Traceability Matrix

| Requirement ID | Requirement Description | Module | Priority | Test Case IDs | Test Case Count | Test Types | Automation Candidate | Coverage Status |
|---|---|---|---|---|---|---|---|---|
| FR-01 | System shall allow new user registration with mandatory field validation | Registration | P1 | TC_REGISTRATION_001, TC_REGISTRATION_002, TC_REGISTRATION_003, TC_REGISTRATION_004, TC_REGISTRATION_005, TC_REGISTRATION_006, TC_REGISTRATION_010, TC_E2E_002 | 8 | End-to-End, Functional, Regression, Smoke | Partial/Yes | Covered |
| FR-02 | System shall verify user via OTP/email/mobile | Registration | P1 | TC_REGISTRATION_008, TC_REGISTRATION_009, TC_E2E_002 | 3 | End-to-End, Functional, Regression, Smoke | Yes | Covered |
| FR-03 | System shall prevent duplicate account registration | Registration | P1 | TC_REGISTRATION_007 | 1 | Functional, Regression | Yes | Covered |
| FR-04 | System shall authenticate user with valid credentials | Login | P1 | TC_LOGIN_001, TC_LOGIN_009, TC_E2E_001 | 3 | End-to-End, Functional, Regression, Smoke | Yes | Covered |
| FR-05 | System shall support OTP/MFA verification | Login | P1 | TC_LOGIN_005, TC_LOGIN_006 | 2 | Functional, Regression | Yes | Covered |
| FR-06 | System shall reject invalid login attempts | Login | P1 | TC_LOGIN_002, TC_LOGIN_003, TC_LOGIN_004, TC_LOGIN_008 | 4 | Functional, Regression, Security-adjacent | Partial/Yes | Covered |
| FR-07 | System shall grant dashboard access after successful login | Login | P1 | TC_LOGIN_007 | 1 | Functional, Smoke | Yes | Covered |
| FR-08 | System shall support keyword-based product search | Product Search | P2 | TC_SEARCH_001, TC_SEARCH_002, TC_SEARCH_007 | 3 | Functional, Regression, Smoke | Yes | Covered |
| FR-09 | System shall support category navigation | Product Search | P2 | TC_SEARCH_003 | 1 | Functional, Regression | Yes | Covered |
| FR-10 | System shall support filters, sorting, and search suggestions | Product Search | P2 | TC_SEARCH_004, TC_SEARCH_005, TC_SEARCH_006 | 3 | Functional, Regression | Partial/Yes | Covered |
| FR-11 | System shall display product images, price, ratings, reviews | Product Details | P2 | TC_PRODUCTDETAILS_001, TC_PRODUCTDETAILS_005, TC_PRODUCTDETAILS_006 | 3 | Functional, Regression, Smoke | Partial/Yes | Covered |
| FR-12 | System shall display stock and delivery availability | Product Details | P2 | TC_PRODUCTDETAILS_002, TC_PRODUCTDETAILS_003, TC_PRODUCTDETAILS_004 | 3 | Functional, Regression | Partial/Yes | Covered |
| FR-13 | System shall allow adding single/multiple products to cart | Cart Management | P1 | TC_CART_001, TC_CART_002, TC_CART_008, TC_CART_009, TC_E2E_001, TC_E2E_002 | 6 | End-to-End, Functional, Regression, Smoke | Partial/Yes | Covered |
| FR-14 | System shall allow updating product quantities in cart | Cart Management | P1 | TC_CART_003, TC_CART_005, TC_CART_006 | 3 | Functional, Regression | Yes | Covered |
| FR-15 | System shall allow removing products from cart | Cart Management | P1 | TC_CART_004 | 1 | Functional, Regression | Yes | Covered |
| FR-16 | System shall validate and display accurate cart totals | Cart Management | P1 | TC_CART_007 | 1 | Functional, Regression | Yes | Covered |
| FR-17 | System shall allow proceeding to checkout from cart | Checkout | P1 | TC_CHECKOUT_001, TC_CHECKOUT_002, TC_E2E_001, TC_E2E_002 | 4 | End-to-End, Functional, Regression, Smoke | Yes | Covered |
| FR-18 | System shall allow adding/selecting a shipping address | Checkout | P1 | TC_CHECKOUT_003, TC_CHECKOUT_004, TC_CHECKOUT_009 | 3 | Functional, Regression | Partial/Yes | Covered |
| FR-19 | System shall validate the shipping address | Checkout | P1 | TC_CHECKOUT_005, TC_CHECKOUT_006, TC_CHECKOUT_007 | 3 | Functional, Regression | Partial/Yes | Covered |
| FR-20 | System shall allow selecting delivery preferences | Checkout | P2 | TC_CHECKOUT_008 | 1 | Functional, Regression | Yes | Covered |
| FR-21 | System shall allow applying coupon codes | Coupons and Offers | P2 | TC_COUPON_001, TC_COUPON_002, TC_COUPON_003, TC_COUPON_007 | 4 | Functional, Regression | Partial/Yes | Covered |
| FR-22 | System shall display applicable promotional offers | Coupons and Offers | P2 | TC_COUPON_005 | 1 | Functional, Regression | Partial | Covered |
| FR-23 | System shall validate discount calculations | Coupons and Offers | P2 | TC_COUPON_004, TC_COUPON_006 | 2 | Functional, Regression | Partial | Covered |
| FR-24 | System shall support Credit/Debit Card, UPI, Net Banking, Wallet payments | Payment | P1 | TC_PAYMENT_001, TC_PAYMENT_002, TC_PAYMENT_003, TC_PAYMENT_004, TC_PAYMENT_010, TC_E2E_001, TC_E2E_002 | 7 | End-to-End, Functional, Regression, Smoke | Partial/Yes | Covered |
| FR-25 | System shall handle successful and failed payment outcomes | Payment | P1 | TC_PAYMENT_005, TC_PAYMENT_006, TC_PAYMENT_007, TC_PAYMENT_009, TC_E2E_003 | 5 | End-to-End, Functional, Regression | Partial/Yes | Covered |
| FR-26 | System shall generate an order upon successful payment | Payment | P1 | TC_PAYMENT_008, TC_E2E_003 | 2 | End-to-End, Functional, Regression | Partial | Covered |
| FR-27 | System shall display order summary | Order Confirmation | P1 | TC_ORDERCONFIRMATION_001, TC_ORDERCONFIRMATION_005, TC_ORDERCONFIRMATION_006, TC_E2E_001, TC_E2E_002 | 5 | End-to-End, Functional, Regression, Smoke | Partial/Yes | Covered |
| FR-28 | System shall send email/SMS confirmation | Order Confirmation | P1 | TC_ORDERCONFIRMATION_002, TC_ORDERCONFIRMATION_003, TC_ORDERCONFIRMATION_004 | 3 | Functional, Regression | Partial | Covered |
| FR-29 | System shall allow user logout | Logout | P2 | TC_LOGOUT_001, TC_LOGOUT_005 | 2 | Functional, Regression, Smoke | Partial/Yes | Covered |
| FR-30 | System shall securely close the session on logout | Logout | P2 | TC_LOGOUT_002, TC_LOGOUT_003, TC_LOGOUT_004 | 3 | Functional, Regression, Security-adjacent | Partial | Covered |

---

# Module-Level Rollup

| Module | Requirements | Test Cases | Coverage |
|--------|---------------|------------|----------|
| Registration | 3 | 12 | Full |
| Login | 4 | 10 | Full |
| Product Search | 3 | 7 | Full |
| Product Details | 2 | 6 | Full |
| Cart Management | 4 | 11 | Full |
| Checkout | 4 | 11 | Full |
| Coupons and Offers | 3 | 7 | Full |
| Payment | 3 | 14 | Full |
| Order Confirmation | 2 | 8 | Full |
| Logout | 2 | 5 | Full |

---

# Notes

- End-to-End test cases (TC_E2E_001-003) trace to multiple requirements simultaneously and are counted once per requirement they exercise; see `07-outputs/TestCases/FunctionalTestCases.md` for full step detail.
- This RTM covers Functional Test Cases only (per the current scope: FunctionalTestCaseOrchestrator). UI, API, Database, Security, Accessibility, and Performance requirements are not in scope for this PRD (see Gap Analysis) and are therefore not traced here.
- No 'Not Covered' requirements were identified — all 30 functional requirements have at least one traced test case.
