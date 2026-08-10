# Requirement Analysis Report

---

# 1. Document Information

| Field | Value |
|--------|-------|
| Project Name | SauceDemo (Swag Labs) Test Automation Reference Application |
| Application | SauceDemo / Swag Labs — https://www.saucedemo.com/ |
| Release | Live (public reference/demo application) |
| Version | Current (per docx: "May 2026") |
| Prepared By | AI Requirement Analysis Agent |
| Generated Date | 2026-08-05 |
| Source Documents | 01-docs/PDFs/ProductRequirementsDocumentSauceDemo.pdf, 01-docs/PRD/SauceDemo_Understanding_Document-ClaudeCode (1).docx |

---

# 2. Documents Analysed

## Business Documents
- BRD: Not available (01-docs/BRD is empty)
- PRD: ProductRequirementsDocumentSauceDemo.pdf (Sauce Labs Web Platform/QA Engineering team — problem definition, goals, personas, key features, user stories, technical requirements, key metrics) — analyzed
- FRD: SauceDemo_Understanding_Document-ClaudeCode (1).docx (application understanding document — pages/navigation, pre-configured accounts, functional features, testing scope, UI locators, E2E flow, intentional defects, compatible tooling) — analyzed

## Design Documents
- Figma: Not available for this application. The PDF references "Wireframes... to be attached from the design repository" but none are attached.
- Screenshots: Not available for this application (01-docs/Screenshots contains unrelated Amazon-project files).

## Technical Documents
- API Documentation: Not available — the docx explicitly states "No API endpoints are publicly documented; testing is UI-layer only" (Section 10).
- Swagger/Architecture/Database: Not available. The docx states the app has "no backend persistence" and frontend technology is "React.js Single Page Application (SPA)".

## Supporting Documents
- Business Rules: Extracted from PDF "Technical Requirements" (10 numbered rules with rationale) and docx Sections 3–4.
- Release Notes / Others: Not available.

---

# 3. Executive Summary

SauceDemo (branded "Swag Labs") is Sauce Labs' publicly hosted, purpose-built e-commerce demo application, provided specifically as a stable, deterministic target for QA automation training, framework validation, and cross-browser benchmarking. It is a stateless React SPA with no real backend, no payments, and no account persistence. The application supports six pre-defined, fixed-behavior user accounts sharing one password ("secret_sauce"), each simulating a distinct scenario: normal ("standard_user"), blocked login ("locked_out_user"), UI/functional defects ("problem_user"), artificial delay ("performance_glitch_user"), random runtime errors ("error_user"), and visual/layout defects ("visual_user"). The core journey is Login → Product Catalog (6 items, sortable) → Product Detail → Cart → 2-step Checkout → Order Confirmation → Logout, with a hamburger menu offering All Items, About, Logout, and Reset App State. A 10-minute inactivity session timeout is documented. Both source documents are detailed and largely consistent; one direct conflict was found regarding exactly which defect `problem_user` exhibits (see Section 20).

---

# 4. Business Objectives

- **Business Problem**: QA engineers, SDETs, trainers, and tooling vendors need a stable, side-effect-free e-commerce reference app to build/validate/demonstrate UI automation without the risk of a live production system.
- **Expected Business Outcome**: A dependable, publicly reachable, deterministic app that supports repeatable automated test runs (including in parallel) and stays the "reference standard" automation engineers reach for first.
- **Success Criteria**: Not a numeric target in the PRD; qualitative — automation frameworks can reliably exercise login, catalog, cart, and checkout flows against known positive/negative scenarios.
- **KPIs** (from PDF "Key Metrics"): automated test executions run against SauceDemo (North Star); unique monthly visitors (Awareness); number of distinct frameworks referencing SauceDemo, and users completing a full login-to-checkout automated flow (Adoption); community/GitHub sentiment (Customer Satisfaction); page load time/uptime and defect-injection consistency across releases (Tech Health).
- **Business Constraints**: Must remain stateless (no persisted orders/accounts) to support safe parallel automated execution; must render correctly on Chrome, Firefox, Safari, and Edge (desktop only — no native mobile app, per Non-Goals).

---

# 5. Application Overview

**Modules**: Authentication (Login), Product Catalog (Inventory), Product Detail, Shopping Cart, Checkout (2-step: Customer Information → Order Overview), Order Confirmation, Hamburger Menu/Navigation, Session Management.

**Integrations**: None. No payment gateway, no real inventory/order backend, no account registration/password reset (all explicitly listed as Non-Goals in the PDF).

**External Systems**: None documented. The docx notes SauceDemo is verified to work with Selenium, Playwright, Cypress, WebdriverIO and various CI/cloud-execution platforms (Sauce Labs, BrowserStack, LambdaTest) — these are consumers of the app, not integrations the app depends on.

---

# 6. Functional Modules

| Module | Features | Priority |
|--------|----------|----------|
| Authentication (Login) | Valid login, locked-out account handling, blank-field validation, wrong-credential handling, performance-delay login, session timeout (10 min) | P1 |
| Product Catalog (Inventory) | Display 6 products (name, description, image, price), 4 sort options, add-to-cart from catalog | P1 |
| Product Detail | View enlarged product, add-to-cart, back-to-products navigation | P2 |
| Shopping Cart | Add/remove items, real-time badge count, cross-page persistence, continue shopping / checkout navigation | P1 |
| Checkout | Step 1 customer info + mandatory-field validation, Step 2 order overview (items, tax, total), finish/cancel | P1 |
| Order Confirmation | Success message, cart cleared, "Back Home" navigation | P1 |
| Hamburger Menu / Navigation | All Items, About, Logout, Reset App State | P2 |
| Intentional Defect Users | problem_user, performance_glitch_user, error_user, visual_user reproducible behaviors | P2 |

---

# 7. Business Workflows

### 7.1 Authentication Workflow
- **Primary Flow**: User enters a valid username (one of the six fixed accounts) + password "secret_sauce" → redirected to Inventory page.
- **Alternate Flow**: `performance_glitch_user` logs in successfully but with an artificial ~5s delay before the Inventory page renders.
- **Exception Flow**: `locked_out_user` → blocked with "Sorry, this user has been locked out." before ever reaching Inventory. Blank username → "Username is required." Blank password → "Password is required." Wrong/unknown credentials → "Username and password do not match any user in this service" (exact string per PDR Technical Requirement 1).

### 7.2 Product Catalog Workflow
- **Primary Flow**: After login, Inventory page displays 6 fixed products; user may sort (Name A-Z/Z-A, Price Low-High/High-Low) and add any item to cart.
- **Exception Flow**: `problem_user` sees incorrect/swapped product images (per both sources) and, per the docx only, possible sort malfunction. `error_user` may throw random errors on sort interaction (docx).

### 7.3 Product Detail Workflow
- **Primary Flow**: Click product name/image from Inventory → detail page (`inventory-item.html?id=<N>`) shows description, price, add-to-cart → "Back to Products" returns to Inventory.
- **Alternate/Exception Flow**: Not documented beyond the above.

### 7.4 Cart Workflow
- **Primary Flow**: Add item(s) from Inventory or Detail page → cart badge updates in real time → open Cart page → remove item(s) if needed → "Continue Shopping" (back to Inventory) or "Checkout".
- **Exception Flow**: `problem_user`'s "Remove" cart button is documented as non-functional in the PDF (Technical Requirement 6) — this is not corroborated by the docx, which instead attributes `problem_user`'s defect to the checkout last-name field and sorting; see Section 20 conflict.

### 7.5 Checkout Workflow
- **Primary Flow**: Cart → Checkout → Step 1 (First Name, Last Name, Postal Code, all mandatory) → Continue → Step 2 (Order Overview: cart items, item total, tax, grand total) → Finish → Order Confirmation (success message, cart cleared) → Back Home → Inventory.
- **Alternate Flow**: The PDF (docx §2.6, describing Step 2/Order Overview) explicitly states "'Cancel' returns to the cart" — but this documented claim is about **Step 2**, and does not match live behavior (see below). Step 1's Cancel behavior was not documented at all and was assumed by analogy. **Confirmed against the live application on 2026-08-07**: it's the reverse of what the documentation implies — Step 1 Cancel returns to the **Cart** page, while Step 2 Cancel actually returns to the **Inventory** page, contradicting the PDF's explicit (but apparently stale) documentation for Step 2. GAP-FR-05 is resolved with this finding.
- **Exception Flow**: Blank First Name/Last Name/Postal Code on Step 1 → inline error message (exact text not specified in either source — gap). `error_user` may throw random errors during checkout interactions (docx). `problem_user`'s last-name field "may fail" during checkout (docx only).

### 7.6 Order Confirmation Workflow
- **Primary Flow**: Successful Finish → confirmation page with success message and "Back Home" button → returns to Products/Inventory page; cart is cleared.
- **Exception Flow**: Not documented (e.g., no failure/error path is described for this step, consistent with there being no real backend/payment processing).

### 7.7 Hamburger Menu / Navigation Workflow
- **Primary Flow**: Menu icon accessible from any page after login → All Items (Inventory), About, Logout, Reset App State.
- **Notes**: "Reset App State" clears the cart and resets sort order without logging out (both sources agree). "Logout" ends the session and returns to Login. "About" destination is not detailed in either source beyond the label (gap).

### 7.8 Session Management Workflow
- **Primary Flow**: Session auto-expires after 10 minutes of inactivity (docx Section 1 and 4.1); user is presumably returned to the Login page (exact post-timeout behavior/redirect is stated as "auto-logout" but the precise UX — silent redirect vs. a warning — is not detailed; gap).

---

# 8. User Roles

The application does not have traditional roles/permissions (no Admin/Guest hierarchy). Instead it defines six **fixed test-user personas**, all with identical permissions once logged in, differentiated only by simulated behavior:

| Username | Password | Behavior |
|----------|----------|----------|
| standard_user | secret_sauce | Fully functional — happy-path testing |
| locked_out_user | secret_sauce | Login blocked with lock-out error |
| problem_user | secret_sauce | UI/functional defects post-login (see Section 20 conflict) |
| performance_glitch_user | secret_sauce | ~5s artificial delay on login/page loads |
| error_user | secret_sauce | Random runtime errors on sort/cart/checkout interactions |
| visual_user | secret_sauce | CSS/layout/visual defects |

No Admin, Seller, or Support roles exist — consistent with the PRD's explicit Non-Goal of "no account management/persistence."

---

# 9. Business Rules

Explicitly stated (numbered per PDF "Technical Requirements", cross-referenced with docx):
1. Login accepts only the six predefined usernames with shared password "secret_sauce"; any other combination → "Username and password do not match any user in this service."
2. `locked_out_user` always receives "Sorry, this user has been locked out." before reaching Inventory.
3. Inventory page exposes stable `data-test`/`id` locators on every interactive element.
4. Cart badge updates in real time (no full page reload) as items are added/removed.
5. Checkout Step 1 validates First Name, Last Name, Postal Code as mandatory; blank submission shows an inline error.
6. `problem_user` renders broken product images and (per PDF only) a non-functional cart "Remove" button.
7. `performance_glitch_user` introduces an artificial ~5s delay after login before Inventory renders.
8. "Reset App State" clears the cart and resets sort order without requiring logout.
9. The application is stateless server-side — no persisted orders/accounts — so parallel automated runs never collide.
10. All pages must render correctly on Chrome, Firefox, Safari, and Edge (desktop).

Additional business rules from the docx:
- Blank username at login → "Username is required."
- Blank password at login → "Password is required."
- Session auto-expires after 10 minutes of inactivity.
- Order Overview (Checkout Step 2) displays item total, tax, and grand total.
- `error_user` introduces random functional errors on sort dropdown, cart interactions, and checkout.
- `visual_user` shows CSS/layout defects (misaligned elements, wrong fonts, overlapping components).

Not documented (gap): exact tax calculation formula/rate; exact inline error message text for the three checkout mandatory fields; exact post-timeout UX (silent redirect vs. warning banbanner); "About" menu destination. (Resolved 2026-08-07: whether "Cancel" behaves identically on both checkout steps — confirmed it does not; see §7.5.)

---

# 10. Functional Requirements

| Req ID | Module | Description | Priority |
|--------|--------|-------------|----------|
| FR-01 | Authentication | System shall authenticate `standard_user`/`secret_sauce` and redirect to Inventory | P1 |
| FR-02 | Authentication | System shall block `locked_out_user` with "Sorry, this user has been locked out." | P1 |
| FR-03 | Authentication | System shall show "Username is required." when username is blank | P2 |
| FR-04 | Authentication | System shall show "Password is required." when password is blank | P2 |
| FR-05 | Authentication | System shall show "Username and password do not match any user in this service" for unknown/incorrect credentials | P1 |
| FR-06 | Authentication | System shall introduce a ~5s delay for `performance_glitch_user` before rendering Inventory | P2 |
| FR-07 | Authentication | System shall allow `problem_user`, `error_user`, `visual_user` to log in successfully (defects manifest post-login) | P2 |
| FR-08 | Authentication | System shall auto-expire the session after 10 minutes of inactivity | P2 |
| FR-09 | Product Catalog | System shall display exactly 6 products with name, description, image, and price | P1 |
| FR-10 | Product Catalog | System shall support sorting by Name (A-Z, Z-A) and Price (Low-High, High-Low) | P1 |
| FR-11 | Product Catalog | System shall allow adding a product to the cart directly from the Inventory page | P1 |
| FR-12 | Product Detail | System shall display an enlarged product view (description, price, add-to-cart) on click of product name/image | P2 |
| FR-13 | Product Detail | System shall return to the Inventory page via "Back to Products" | P3 |
| FR-14 | Cart | System shall update the cart badge count in real time as items are added/removed (no page reload) | P1 |
| FR-15 | Cart | System shall allow removing individual items from the Cart page | P1 |
| FR-16 | Cart | System shall allow removing individual items directly from the Inventory page | P2 |
| FR-17 | Cart | System shall persist cart contents across pages during the session until checkout or removal | P1 |
| FR-18 | Checkout | System shall navigate from Cart to Checkout Step 1 via the "Checkout" button | P1 |
| FR-19 | Checkout | System shall require First Name, Last Name, and Postal Code on Step 1, showing an inline error if any is blank | P1 |
| FR-20 | Checkout | System shall display Step 2 (Order Overview) with cart items, item total, tax, and grand total after valid Step 1 submission | P1 |
| FR-21 | Checkout | System shall complete the purchase via "Finish", clear the cart, and navigate to Order Confirmation | P1 |
| FR-22 | Checkout | System shall return to the Cart page via "Cancel" from the checkout flow | P2 |
| FR-23 | Order Confirmation | System shall display a success message and a "Back Home" button after checkout completion | P1 |
| FR-24 | Order Confirmation | System shall navigate to the Inventory/Products page via "Back Home" | P2 |
| FR-25 | Navigation | System shall provide a hamburger menu (accessible on every page after login) with All Items, About, Logout, Reset App State | P2 |
| FR-26 | Navigation | "Reset App State" shall clear the cart and reset sort order without logging out | P2 |
| FR-27 | Navigation | "Logout" shall end the session and return the user to the Login page | P1 |
| FR-28 | Defect Simulation | `problem_user` shall exhibit reproducible UI/functional defects (see Section 20 for conflicting detail) | P2 |
| FR-29 | Defect Simulation | `error_user` shall exhibit random runtime errors on sort/cart/checkout interactions | P3 |
| FR-30 | Defect Simulation | `visual_user` shall exhibit reproducible CSS/layout/visual defects | P3 |

---

# 11. Non-Functional Requirements

- **Performance**: `performance_glitch_user` used to validate wait/timeout handling (~5s artificial delay); no numeric page-load SLA stated for other users beyond "Tech Health" tracking of page load time/uptime.
- **Security**: None stated beyond the fixed credential set; no password policy, no account lockout beyond the single documented `locked_out_user` account, no CSRF/XSS-specific requirements documented.
- **Accessibility**: Not documented — no WCAG/ARIA requirement stated in either source.
- **Availability**: Implied via "Tech Health Metrics" (page load time and uptime/availability of saucedemo.com) but no SLA number given.
- **Compatibility**: Explicitly required — "must render correctly on Chrome, Firefox, Safari, and Edge (desktop)" (Business Rule 10); no mobile/native app support (Non-Goal).
- **Statelessness/Concurrency**: Explicitly required — no server-side persistence, enabling safe parallel automated execution (Business Rule 9).

---

# 12. UI Analysis

No Figma file or screenshot is available for this application. However, the docx provides an explicit, unusually detailed **locator table** (Section 6) and **URL map** (Section 2), which substitutes for a design artifact and is treated as authoritative for automation:

| Page | URL |
|------|-----|
| Login | https://www.saucedemo.com/ |
| Inventory | https://www.saucedemo.com/inventory.html |
| Product Detail | https://www.saucedemo.com/inventory-item.html?id=<N> |
| Cart | https://www.saucedemo.com/cart.html |
| Checkout Step 1 | https://www.saucedemo.com/checkout-step-one.html |
| Checkout Step 2 | https://www.saucedemo.com/checkout-step-two.html |
| Order Confirmation | https://www.saucedemo.com/checkout-complete.html |

| Element | Locator Type | Locator Value |
|---|---|---|
| Username field | ID | `#user-name` |
| Password field | ID | `#password` |
| Login button | ID | `#login-button` |
| Error message banner | CSS | `.error-message-container` |
| Hamburger menu button | ID | `#react-burger-menu-btn` |
| Logout link | ID | `#logout_sidebar_link` |
| Reset App State link | ID | `#reset_sidebar_link` |
| Product sort dropdown | CSS | `.product_sort_container` |
| Add to Cart button | CSS | `.btn_inventory` |
| Shopping cart icon/link | CSS | `.shopping_cart_link` |
| Cart badge (item count) | CSS | `.shopping_cart_badge` |
| Checkout button (cart page) | ID | `#checkout` |
| First Name field | ID | `#first-name` |
| Last Name field | ID | `#last-name` |
| Postal Code field | ID | `#postal-code` |
| Continue button (checkout step 1) | ID | `#continue` |
| Finish button (checkout step 2) | ID | `#finish` |
| Order confirmation header | CSS | `.complete-header` |

---

# 13. API Analysis

Not applicable. The docx explicitly states: "No API endpoints are publicly documented; testing is UI-layer only" (Section 10).

---

# 14. Database Analysis

Not applicable. The application has "no backend persistence — data resets on each new login session" (docx Section 10); it is a stateless React SPA.

---

# 15. Integration Analysis

None. No payment gateway, no email/SMS, no ERP/CRM. The only "integration" surface is with third-party test tools/frameworks that exercise the app (Selenium, Playwright, Cypress, WebdriverIO, and cloud grids Sauce Labs/BrowserStack/LambdaTest) — these consume the app; they are not dependencies of it.

---

# 16. Validation Rules

Explicitly stated:
- Login: username required, password required, credentials must match one of six fixed accounts.
- Checkout Step 1: First Name, Last Name, Postal Code all mandatory; blank submission → inline error.

Not documented (gap): exact inline error message text for each checkout field; whether Postal Code accepts alphanumeric/international formats or any specific length limit; maximum length for username/password fields (though these are fixed test-account values in practice).

---

# 17. Assumptions

| Assumption | Reason |
|-----------|--------|
| Post-timeout, the user is redirected to the Login page and must re-authenticate | docx states "auto-logout" without detailing the exact UX |
| "About" navigates away from the SPA (e.g., to a Sauce Labs marketing/info page) rather than within the app | Neither source specifies the destination |
| Checkout Step 1 inline error messages follow the pattern "Error: <Field> is required" (consistent with SauceDemo's known public behavior) though the exact string is not stated in either source document | Neither source quotes the exact checkout validation error text (only login error text is quoted exactly) |

These are assumptions only — not confirmed requirements. They should be verified against the live application before finalizing exact-string assertions in automation.

**Resolved (no longer an assumption)**: "Cancel behaves identically on both Checkout Step 1 and Step 2" was verified against the live application on 2026-08-07 and found to be **false** — Step 1 Cancel returns to Cart; Step 2 Cancel returns to Inventory. See §7.5 and GapAnalysis.md GAP-FR-05.

---

# 18. Dependencies

| Dependency | Type |
|-----------|------|
| Public availability of https://www.saucedemo.com/ | External (Sauce Labs-hosted) |
| JavaScript enabled in the test browser (docx Section 10: "requires JavaScript to be enabled") | Client/Environment |
| Stable network access to saucedemo.com from the test execution environment (CI runners, cloud grids) | Infrastructure |

No internal dependencies (no DB, no API, no third-party payment/notification integration).

---

# 19. Risks

| Risk | Type |
|------|------|
| `problem_user`'s exact defect is described inconsistently between the two source documents (see Section 20) | Requirement Risk |
| SauceDemo "is maintained by Sauce Labs and may be updated without notice" (docx Section 10) — automation and test cases could break without warning | Technical/External Risk |
| No API access means all test cases are UI-layer only; UI changes (even cosmetic) can break locator-based automation | Technical Risk |
| 10-minute session timeout could cause flaky failures in long-running or paused automated suites/debug sessions | Testing Risk |
| Exact checkout error message text and tax calculation are undocumented, risking incorrect exact-match assertions in automation | Requirement Risk |

---

# 20. Ambiguities

- **Conflicting Requirement (flagged per framework rule — not resolved by assumption)**: The PDF (Technical Requirement 6) states `problem_user` exhibits "intentionally render[ed] broken product images and a non-functional 'remove' cart button." The docx (Sections 3 and 8) states `problem_user` "Logs in successfully but exhibits UI defects (e.g. broken/wrong images, checkout failures)" and separately "Product images are incorrect/swapped; checkout last-name field may fail; sort may not function" — it does **not** mention a non-functional cart Remove button, and instead attributes an additional defect (checkout last-name field failure, sort malfunction) not mentioned in the PDF. **Recommendation**: confirm against the live application (https://www.saucedemo.com/) which specific defects `problem_user` currently exhibits before writing exact-match automation assertions; test cases below cover both documented possibilities and are flagged for verification.
- **Missing Information**: exact checkout field error message text; tax calculation formula; exact post-session-timeout UX; "About" menu destination; Postal Code format/length constraints.
- **Missing Screens**: No Figma/wireframe was actually attached despite being referenced in the PDF ("Reference wireframes... to be attached from the design repository").

---

# 21. Requirement Traceability

Requirement → Module → Feature → Business Rule → Workflow mapping is established in Section 10 (Functional Requirements) and Section 7 (Business Workflows). A full Requirement Traceability Matrix (RTM) is produced as a separate deliverable (`07-outputs/RTM/RTM.md`).

---

# 22. Testing Impact Analysis

- **Functional Testing Scope**: All 8 modules — full coverage recommended (current request scope).
- **API Testing Scope**: Not testable — no API is publicly documented.
- **UI Testing Scope**: Testable at a detailed level — the docx's locator table (Section 12 above) makes this application unusually automation-ready compared to a typical PRD-only spec.
- **Regression Scope**: Login, Cart, Checkout (business-critical, most frequently exercised in training/demo use).
- **Security Scope**: Minimal — no password policy or account-lockout-beyond-one-account behavior to test; not a priority per the PRD's Non-Goals.
- **Accessibility Scope**: Not requested; not documented. Could be a future addition given the app's public/training role.
- **Performance Scope**: `performance_glitch_user` gives a deterministic, built-in performance/timeout test hook — recommended for inclusion in Performance-adjacent functional scenarios.
- **Visual Regression Scope**: `visual_user` gives a deterministic, built-in visual-regression test hook.

---

# 23. AI Recommendations

- Verify the `problem_user` defect conflict (Section 20) directly against https://www.saucedemo.com/ before finalizing automation assertions tied to that persona.
- Obtain or confirm the exact checkout inline validation error strings and the tax rate/formula used in Order Overview, ideally by inspecting the live app, to avoid brittle "contains text" vs. exact-match assertion mismatches.
- Because full locator IDs/classes are already documented, this PRD is an excellent automation-first candidate — recommend prioritizing Login, Cart, and Checkout for immediate, high-fidelity Playwright automation (not just recommendation-level, but implementable now).
- Consider adding a dedicated session-timeout test using a mocked/reduced timeout in a test environment, since waiting a real 10 minutes per test run is impractical for CI.

---

# 24. Summary

- **Overall Requirement Quality**: High — exact URLs, exact locators, exact login error strings, and a fixed, deterministic set of test personas are documented.
- **Completeness Score**: High (all core flows and 6 personas documented); a few UX details remain unconfirmed (checkout error text, tax formula, timeout UX).
- **Ambiguity Score**: Low-Medium — one direct cross-document conflict (`problem_user` defect) and a handful of minor unconfirmed details.
- **Testability Score**: High — UI-layer automation is immediately actionable given the documented locators and deterministic personas.
- **Risk Score**: Low — main risks are external (site changes without notice) rather than requirement-driven.

**Conclusion**: This PRD is sufficient to proceed directly to Functional Test Case generation and Playwright automation with real, documented locators — a notable contrast to a typical early-stage PRD. The one cross-document conflict on `problem_user` behavior is flagged rather than silently resolved, and should be confirmed against the live site before automation assertions are treated as final.
