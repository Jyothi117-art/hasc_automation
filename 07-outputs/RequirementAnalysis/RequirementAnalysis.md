# Requirement Analysis — SauceDemo (Swag Labs)

**Sources correlated:**
- `01-docs/PDFs/ProductRequirementsDocumentSauceDemo.pdf` (Business PRD — problem, goals, personas, technical requirements)
- `01-docs/PRD/SauceDemo_Understanding_Document-ClaudeCode (1).docx` (Application Understanding — pages, accounts, locators, flows)

**Date:** 2026-08-10 · **Prepared by:** Functional Test Case Orchestrator (Requirement Analysis step)

---

## 1. Requirement Summary

SauceDemo ("Swag Labs") is a stateless, publicly-hosted e-commerce **React SPA** built by Sauce Labs purely as a QA/automation training and framework-validation target — not a real store. Its core purpose is to give SDETs, automation trainers, and tooling vendors a stable, reproducible surface (login → catalog → cart → checkout) with fixed, well-documented user personas that each simulate a specific behavior or defect class.

Because the application is intentionally side-effect-free (no real backend, no persisted orders/accounts, no payments), functional correctness is defined almost entirely by **deterministic UI behavior per persona**, not by business transaction outcomes.

---

## 2. Business Workflow

```
Login (persona-gated)
   ↓
Inventory / Product Catalog (browse, sort, add to cart)
   ↓ (optional detour)
Product Detail Page
   ↓
Shopping Cart (review, remove items)
   ↓
Checkout Step 1 — Customer Information (First Name, Last Name, Postal Code)
   ↓
Checkout Step 2 — Order Overview (item total, tax, grand total)
   ↓
Order Confirmation ("Back Home")
   ↓
Hamburger Menu (Logout / Reset App State / About) — reachable from any authenticated page
```

Session auto-expires after 10 minutes of inactivity, forcing re-authentication.

---

## 3. Business Rules

| ID | Rule |
|---|---|
| BR-01 | Only 6 predefined usernames are valid, all sharing password `secret_sauce`. Any other combination → "Username and password do not match any user in this service." |
| BR-02 | `locked_out_user` must never reach the inventory page — always blocked with "Sorry, this user has been locked out." |
| BR-03 | Cart badge count must update in real time (no full page reload) as items are added/removed. |
| BR-04 | Checkout Step 1 requires First Name, Last Name, and Postal Code — all mandatory; blank submission shows inline field-level errors. |
| BR-05 | `problem_user` intentionally renders broken product images and a non-functional cart "remove" button. |
| BR-06 | `performance_glitch_user` introduces an artificial ~5s delay after login before the inventory page renders. |
| BR-07 | "Reset App State" clears the cart and resets sort order without requiring logout. |
| BR-08 | Application must remain stateless server-side — no persisted orders/accounts — so parallel automated runs never collide. |
| BR-09 | Product catalog is fixed at exactly 6 items; does not vary between sessions. |
| BR-10 | `error_user` introduces random functional errors on sort, cart-add, and checkout interactions. |
| BR-11 | `visual_user` introduces CSS/layout defects (misalignment, wrong fonts, overlapping elements) without functional breakage. |

---

## 4. User Roles / Personas

| Persona | Password | Behavior |
|---|---|---|
| `standard_user` | secret_sauce | Fully functional — happy-path baseline |
| `locked_out_user` | secret_sauce | Blocked at login (BR-02) |
| `problem_user` | secret_sauce | UI defects: broken images, checkout/remove issues (BR-05) |
| `performance_glitch_user` | secret_sauce | ~5s artificial delay (BR-06) |
| `error_user` | secret_sauce | Random functional errors — sort/cart/checkout (BR-10) |
| `visual_user` | secret_sauce | Visual/layout defects only (BR-11) |

No account registration, password reset, or profile management exists (explicit Non-Goal in the PRD) — all 6 accounts are fixed/seeded.

---

## 5. Screens / Navigation

| # | Page | URL | Key elements |
|---|---|---|---|
| 1 | Login | `/` | `#user-name`, `#password`, `#login-button`, `.error-message-container` |
| 2 | Inventory (Products) | `/inventory.html` | 6 product cards, `.product_sort_container`, `.btn_inventory`, `.shopping_cart_link`, `.shopping_cart_badge`, `#react-burger-menu-btn` |
| 3 | Product Detail | `/inventory-item.html?id=<N>` | enlarged view, "Back to Products" |
| 4 | Cart | `/cart.html` | line items, remove buttons, `#checkout`, "Continue Shopping" |
| 5 | Checkout Step 1 | `/checkout-step-one.html` | `#first-name`, `#last-name`, `#postal-code`, `#continue` |
| 6 | Checkout Step 2 | `/checkout-step-two.html` | order summary, tax, total, `#finish`, "Cancel" |
| 7 | Order Confirmation | `/checkout-complete.html` | `.complete-header`, "Back Home" |
| — | Hamburger Menu (overlay) | any authenticated page | All Items, About, Logout (`#logout_sidebar_link`), Reset App State (`#reset_sidebar_link`) |

---

## 6. Validations Identified

- Login: required-field validation on username and password independently ("Username is required" / "Password is required"), plus credential-mismatch and locked-account error paths.
- Checkout Step 1: all three fields mandatory, inline error on blank submission.
- Sort dropdown: 4 fixed orderings (Name A–Z, Name Z–A, Price Low–High, Price High–Low) — correctness of resulting order is a validation point.

## 7. Integrations

None. Explicitly documented as UI-layer only — "No API endpoints are publicly documented." No payment gateway, no external auth provider, no database exposed to the client.

## 8. Dependencies

- React SPA requires JavaScript enabled in-browser.
- No backend persistence — every new login session starts from a clean state.
- 10-minute inactivity session timeout affects any long-running test scenario design.

---

## 9. Cross-Source Correlation Notes

| Topic | Business PRD | Application Understanding Doc | Resolution |
|---|---|---|---|
| Checkout step count | Describes a "three-step checkout: Your Information → Overview → Complete" | Describes "two-step checkout" (Step 1 Customer Info, Step 2 Order Overview) followed by a separate Order Confirmation page | **Terminology conflict, not a functional conflict** — both describe the same 3 screens (`checkout-step-one.html`, `checkout-step-two.html`, `checkout-complete.html`). Treated as 3 sequential screens in this analysis; flagged in Gap Analysis so the discrepancy in numbering convention doesn't cause confusion downstream. |
| Locators | Requires "stable data-test attributes on every interactive element" (Tech Requirement #3) | Documents actual selectors as a mix of `id` and `.class` selectors, not `data-test` attributes | **Conflict** — see Gap Analysis GAP-01. |

---

## 10. Assumptions

- "Current" version referenced in the understanding doc (May 2026) is treated as the version under test; no separate release notes were provided.
- Cross-browser scope is assumed to be Chrome, Firefox, Safari, Edge (desktop only) per the PRD's Technical Requirement #10 — no mobile browser requirement stated.
- Since no API is exposed, all requirement analysis and resulting test cases are UI-layer only.
