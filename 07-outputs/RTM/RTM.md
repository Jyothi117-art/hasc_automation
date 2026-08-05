# Requirement Traceability Matrix (RTM)

---

# Document Information

| Field | Value |
|--------|-------|
| Project Name | SauceDemo (Swag Labs) Test Automation Reference Application |
| Application | SauceDemo / Swag Labs — https://www.saucedemo.com/ |
| Prepared By | AI Test Plan Orchestrator (RTM generation) |
| Generated Date | 2026-08-05 |
| Source Documents | 07-outputs/RequirementAnalysis/RequirementAnalysis.md, 07-outputs/TestCases/FunctionalTestCases.md |
| Total Requirements | 30 (FR-01 to FR-30) |
| Requirements Covered | 30 / 30 (100%) |

---

# Traceability Matrix

| Requirement ID | Requirement Description | Module | Priority | Test Case IDs | Test Case Count | Test Types | Automation Candidate | Coverage Status |
|---|---|---|---|---|---|---|---|---|
| FR-01 | System shall authenticate standard_user/secret_sauce and redirect to Inventory | Authentication | P1 | TC_LOGIN_001 | 1 | Functional, Regression, Smoke | Yes | Covered |
| FR-02 | System shall block locked_out_user with lock-out error | Authentication | P1 | TC_LOGIN_002 | 1 | Functional, Regression | Yes | Covered |
| FR-03 | System shall show 'Username is required.' when username is blank | Authentication | P2 | TC_LOGIN_003 | 1 | Functional, Regression | Yes | Covered |
| FR-04 | System shall show 'Password is required.' when password is blank | Authentication | P2 | TC_LOGIN_004 | 1 | Functional, Regression | Yes | Covered |
| FR-05 | System shall show mismatch error for unknown/incorrect credentials | Authentication | P1 | TC_LOGIN_005 | 1 | Functional, Regression | Yes | Covered |
| FR-06 | System shall introduce ~5s delay for performance_glitch_user before Inventory renders | Authentication | P2 | TC_LOGIN_006 | 1 | Functional, Performance, Regression | Yes | Covered |
| FR-07 | System shall allow problem_user, error_user, visual_user to log in successfully | Authentication | P2 | TC_LOGIN_007, TC_LOGIN_008, TC_LOGIN_009 | 3 | Functional, Regression | Yes | Covered |
| FR-08 | System shall auto-expire session after 10 minutes of inactivity | Authentication | P2 | TC_LOGIN_010 | 1 | Functional, Regression | Partial | Covered |
| FR-09 | System shall display exactly 6 products with name, description, image, price | Product Catalog | P1 | TC_INVENTORY_001 | 1 | Functional, Regression, Smoke | Yes | Covered |
| FR-10 | System shall support sorting by Name (A-Z, Z-A) and Price (Low-High, High-Low) | Product Catalog | P1 | TC_INVENTORY_002, TC_INVENTORY_003, TC_INVENTORY_004, TC_INVENTORY_005 | 4 | Functional, Regression | Yes | Covered |
| FR-11 | System shall allow adding a product to cart from Inventory page | Product Catalog | P1 | TC_INVENTORY_006 | 1 | Functional, Regression, Smoke | Yes | Covered |
| FR-12 | System shall display enlarged product view on click of name/image | Product Detail | P2 | TC_PRODUCTDETAIL_001, TC_PRODUCTDETAIL_002, TC_PRODUCTDETAIL_003 | 3 | Functional, Regression | Yes | Covered |
| FR-13 | System shall return to Inventory via 'Back to Products' | Product Detail | P3 | TC_PRODUCTDETAIL_004 | 1 | Functional, Regression | Yes | Covered |
| FR-14 | System shall update cart badge count in real time (no reload) | Cart | P1 | TC_CART_001, TC_CART_002 | 2 | Functional, Regression, Smoke | Yes | Covered |
| FR-15 | System shall allow removing individual items from Cart page | Cart | P1 | TC_CART_003 | 1 | Functional, Regression | Yes | Covered |
| FR-16 | System shall allow removing individual items from Inventory page | Cart | P2 | TC_CART_004 | 1 | Functional, Regression | Yes | Covered |
| FR-17 | System shall persist cart contents across pages during the session | Cart | P1 | TC_CART_005, TC_CART_006, TC_CART_007 | 3 | Functional, Regression | Yes | Covered |
| FR-18 | System shall navigate from Cart to Checkout Step 1 via 'Checkout' button | Checkout | P1 | TC_CHECKOUT_001 | 1 | Functional, Regression, Smoke | Yes | Covered |
| FR-19 | System shall require First Name, Last Name, Postal Code on Step 1 | Checkout | P1 | TC_CHECKOUT_002, TC_CHECKOUT_003, TC_CHECKOUT_004, TC_CHECKOUT_005, TC_CHECKOUT_012 | 5 | Functional, Regression, Smoke | Yes | Covered |
| FR-20 | System shall display Step 2 Order Overview with items, tax, grand total | Checkout | P1 | TC_CHECKOUT_006 | 1 | Functional, Regression | Yes | Covered |
| FR-21 | System shall complete purchase via 'Finish', clear cart, navigate to Confirmation | Checkout | P1 | TC_CHECKOUT_007, TC_ORDERCONFIRM_003 | 2 | Functional, Regression, Smoke | Yes | Covered |
| FR-22 | System shall return to Cart via 'Cancel' from checkout flow | Checkout | P2 | TC_CHECKOUT_008, TC_CHECKOUT_009 | 2 | Functional, Regression | Yes | Covered |
| FR-23 | System shall display success message and 'Back Home' button | Order Confirmation | P1 | TC_ORDERCONFIRM_001 | 1 | Functional, Regression, Smoke | Yes | Covered |
| FR-24 | System shall navigate to Inventory via 'Back Home' | Order Confirmation | P2 | TC_ORDERCONFIRM_002 | 1 | Functional, Regression | Yes | Covered |
| FR-25 | System shall provide hamburger menu with All Items, About, Logout, Reset App State | Navigation | P2 | TC_MENU_001, TC_MENU_002, TC_MENU_006 | 3 | Functional, Regression | Partial/Yes | Covered |
| FR-26 | 'Reset App State' shall clear cart and reset sort order without logout | Navigation | P2 | TC_MENU_003, TC_MENU_004 | 2 | Functional, Regression | Yes | Covered |
| FR-27 | 'Logout' shall end session and return to Login page | Navigation | P1 | TC_MENU_005 | 1 | Functional, Regression, Smoke | Yes | Covered |
| FR-28 | problem_user shall exhibit reproducible UI/functional defects (conflict flagged) | Defect Simulation | P2 | TC_INVENTORY_007, TC_CART_008, TC_CHECKOUT_011 | 3 | Functional, Regression | Partial | Covered |
| FR-29 | error_user shall exhibit random runtime errors on sort/cart/checkout | Defect Simulation | P3 | TC_INVENTORY_008, TC_CHECKOUT_010 | 2 | Functional, Regression | Partial | Covered |
| FR-30 | visual_user shall exhibit reproducible CSS/layout/visual defects | Defect Simulation | P3 | TC_INVENTORY_009 | 1 | Functional, Regression | Partial | Covered |

---

# Module-Level Rollup

| Module | Requirements | Test Cases | Coverage |
|--------|---------------|------------|----------|
| Authentication | 8 | 10 | Full |
| Product Catalog | 3 | 6 | Full |
| Product Detail | 2 | 4 | Full |
| Cart | 4 | 7 | Full |
| Checkout | 5 | 11 | Full |
| Order Confirmation | 2 | 2 | Full |
| Navigation | 3 | 6 | Full |
| Defect Simulation | 3 | 6 | Full |

---

# Notes

- FR-28 (problem_user) is traced to test cases across three modules (Product Catalog, Cart, Checkout) since the documented defect conflict spans multiple pages; see GapAnalysis.md Conflicting Requirements.
- This RTM covers Functional Test Cases only. API, Database, Security, Accessibility, and Performance requirements are out of scope for this PRD (no API/DB exists; see Gap Analysis) and are not traced here.
- All 30 functional requirements have at least one traced test case — no 'Not Covered' requirements were identified.
