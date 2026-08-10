# Test Plan — SauceDemo (Swag Labs)

Complies with IEEE 829 / ISO/IEC/IEEE 29119 principles, per `03-standards/testplan-standards.md`.

---

# 1. Document Information

| Field | Value |
|---|---|
| Project Name | SauceDemo (Swag Labs) Test Automation Reference Application |
| Application Name | SauceDemo / Swag Labs — https://www.saucedemo.com/ |
| Release Version | Live / Current |
| Test Plan Version | 1.0 |
| Prepared By | AI Test Plan Orchestrator |
| Reviewed By | Pending |
| Approved By | Pending |
| Date | 2026-08-05 |
| Revision History | v1.0 — Initial draft generated from PDF PRD + docx Application Understanding Document, Requirement Analysis, and Gap Analysis |

---

# 2. Introduction

## Project Overview
SauceDemo ("Swag Labs") is Sauce Labs' publicly hosted, stateless e-commerce demo application, purpose-built as a stable, deterministic target for QA automation training, framework validation, and cross-browser benchmarking.

## Business Objective
Provide a dependable, side-effect-free reference application that QA engineers, SDETs, and trainers can exercise repeatedly (including in parallel) to build and validate UI test automation.

## Application Overview
Seven functional areas: Authentication, Product Catalog (Inventory), Product Detail, Shopping Cart, Checkout (2-step), Order Confirmation, and Hamburger Menu/Navigation — plus 6 fixed test personas with deterministic behaviors.

## Scope of Testing
Functional, UI-layer testing of all 7 modules, based on `07-outputs/RequirementAnalysis/RequirementAnalysis.md` and `07-outputs/GapAnalysis/GapAnalysis.md`.

---

# 3. Objectives

- Validate all 30 documented functional requirements (FR-01 through FR-30).
- Verify the end-to-end business workflow: login → catalog browsing/sorting → cart → 2-step checkout → order confirmation → logout.
- Validate the deterministic behavior of all 6 fixed test personas (standard_user, locked_out_user, problem_user, performance_glitch_user, error_user, visual_user).
- Resolve the one identified cross-document conflict (`problem_user` defect) against the live application.
- Establish a high-fidelity Playwright automation suite using the real, documented locators — this application is automation-ready from day one.

---

# 4. Scope

## In Scope
- Authentication (valid login for all 6 personas, locked-out handling, blank-field validation, wrong-credential handling, session timeout)
- Product Catalog (6-product display, 4 sort options, add-to-cart)
- Product Detail (navigation, add-to-cart, back-to-products)
- Shopping Cart (add/remove from both Inventory and Cart pages, badge updates, persistence, empty state)
- Checkout (2-step flow, mandatory-field validation, order overview/tax/total, finish/cancel)
- Order Confirmation (success message, back home, cart cleared)
- Hamburger Menu/Navigation (All Items, About, Logout, Reset App State)
- Defect-persona verification (problem_user, error_user) — flagged as conflict-pending / non-deterministic where applicable

## Out of Scope
- API-level testing — "No API endpoints are publicly documented; testing is UI-layer only" (docx §10).
- Database-level testing — application has no backend persistence (stateless SPA).
- Real payment processing — explicitly a Non-Goal in the PRD.
- Native mobile app testing — explicitly a Non-Goal in the PRD; desktop browsers only (Chrome, Firefox, Safari, Edge).
- Formal accessibility (WCAG) audit and load/performance testing beyond the built-in `performance_glitch_user` hook — not requested in the PRD; recommended as future scope (see Section 15).

---

# 5. Test Items

| Test Item | Module Reference |
|---|---|
| Authentication | FR-01 – FR-08 |
| Product Catalog | FR-09 – FR-11, FR-28, FR-29 |
| Product Detail | FR-12 – FR-13 |
| Cart | FR-14 – FR-17, FR-28 |
| Checkout | FR-18 – FR-22, FR-19, FR-28, FR-29 |
| Order Confirmation | FR-21, FR-23 – FR-24 |
| Navigation / Menu | FR-25 – FR-27 |

---

# 6. Test Strategy

| Testing Type | Approach |
|---|---|
| Functional Testing | Primary focus — full coverage of all 7 modules per Requirement Analysis; positive, negative, boundary, alternate, and exception scenarios (see `07-outputs/TestCases/FunctionalTestCases.md`) |
| End-to-End Testing | Full user journey: Login → Catalog → Cart → Checkout Step 1 → Checkout Step 2 → Order Confirmation → Logout |
| Regression Testing | Re-run Smoke + business-critical scenarios (Login, Cart, Checkout happy path) after each SauceDemo update |
| Smoke Testing | standard_user login, add-to-cart, checkout happy path, order confirmation, logout |
| Sanity Testing | Quick verification of a specific persona/flow before full regression |
| Risk-Based Testing | Prioritize Login, Cart, and Checkout — highest business-criticality and highest documentation confidence per Risk Assessment (Section 15) |
| Exploratory / Conflict-Resolution Testing | Directly exercise `problem_user` and `error_user` against the live application to resolve the documented cross-source conflict and observe non-deterministic behavior (see Section 15) |
| Cross-Browser Testing | Chrome, Firefox, Safari, Edge (desktop) — explicit Business Rule 10 |
| Automation Strategy | See Section 20 |

Testing types explicitly out of scope (API, Database, Security beyond the fixed credential set, formal Accessibility, Performance beyond the glitch-user hook) are not part of this strategy — see Section 4.

---

# 7. Test Levels

| Level | Applicability |
|---|---|
| Unit Testing | Owned by Sauce Labs Engineering; not part of this QA Test Plan |
| Integration Testing | Not applicable — no API/DB layer exists to integrate with |
| System Testing | In scope — full application, all 7 modules |
| End-to-End Testing | In scope — complete login-to-logout journey |
| User Acceptance Testing | Not applicable in the traditional sense — SauceDemo is itself a public reference app, not a pre-release product |

---

# 8. Test Environment

| Item | Detail |
|---|---|
| Environment | Production — https://www.saucedemo.com/ (SauceDemo is itself the live, public reference application; there is no separate QA/staging environment) |
| Browsers | Chrome, Firefox, Safari, Edge (latest stable desktop versions) — explicit Business Rule 10 |
| Devices | Desktop web only — no native mobile app (explicit Non-Goal) |
| Operating Systems | Windows, macOS, Linux (browser-dependent) |
| Database | Not applicable — stateless SPA, no backend persistence |
| API Endpoints | Not applicable — no public API |
| Third-Party Integrations | None — no payment gateway, no email/SMS, no ERP/CRM |
| Prerequisite | JavaScript must be enabled in the test browser (docx §10) |

**Note**: Because the test target is a live public site, all test execution — including automated regression — directly affects/queries the real saucedemo.com. No separate test environment isolation is possible or necessary given the app's stateless design (Business Rule 9).

---

# 9. Test Data Strategy

| Item | Detail |
|---|---|
| Test Accounts | The 6 fixed, documented accounts (standard_user, locked_out_user, problem_user, performance_glitch_user, error_user, visual_user), all password `secret_sauce` — no account creation needed or possible |
| Synthetic Data | Checkout customer information (First Name, Last Name, Postal Code) — freely generated per test run, no real PII risk given no backend persistence |
| Data Refresh | Not applicable — application is stateless; "Reset App State" provides in-session cleanup without logout |
| Data Privacy | No real user data is ever collected or persisted; safe to use any synthetic checkout data |
| Test Data Sources | See `07-outputs/TestCases/FunctionalTestCases.md` for exact Test Data per case; locators sourced directly from RequirementAnalysis.md §12 |

---

# 10. Test Deliverables

- Test Plan (this document)
- Requirement Analysis Report (`07-outputs/RequirementAnalysis/RequirementAnalysis.md`)
- Gap Analysis Report (`07-outputs/GapAnalysis/GapAnalysis.md`)
- Functional Test Cases (`07-outputs/TestCases/FunctionalTestCases.md` / `.xlsx`) — 52 test cases across 7 modules
- Requirement Traceability Matrix (`07-outputs/RTM/RTM.md` / `.xlsx`)
- Playwright Automation Suite (`07-outputs/Automation/`) — Framework scaffold, Page Objects (real saucedemo.com locators), and spec files
- Test Execution Reports — to be produced during execution
- Defect Reports — to be logged during execution (notably for the `problem_user` conflict resolution)
- Test Summary Report — to be produced at cycle closure

---

# 11. Entry Criteria

- Requirements (PRD + docx) reviewed; Gap Analysis clarification items acknowledged, especially the `problem_user` conflict.
- https://www.saucedemo.com/ is reachable from the test execution environment.
- Test browsers (Chrome, Firefox, Safari, Edge) available with JavaScript enabled.
- Functional Test Cases reviewed and approved.

---

# 12. Exit Criteria

- All planned functional test cases executed.
- The `problem_user` defect conflict (TC_INVENTORY_007, TC_CART_008, TC_CHECKOUT_011) has been resolved against the live application and test cases updated accordingly.
- No open Critical or High severity defects in Login, Cart, or Checkout modules (beyond the intentionally-documented persona defects).
- Regression suite executed with no new Critical/High defects.
- Test coverage of all 30 functional requirements (FR-01–FR-30) achieved (see RTM).
- Stakeholder sign-off obtained.

---

# 13. Suspension Criteria

- https://www.saucedemo.com/ is unreachable or returns errors unrelated to documented persona behavior.
- SauceDemo is restructured/updated in a way that breaks documented locators (per the known risk that it "may be updated without notice").

---

# 14. Resumption Criteria

- Site availability restored.
- Updated locators/behavior re-verified and Page Objects updated if the site changed.

---

# 15. Risk Assessment

| Risk | Type | Impact | Mitigation |
|---|---|---|---|
| `problem_user` defect described inconsistently between the PDF and docx (broken images + non-functional Remove button vs. broken images + checkout last-name failure + sort malfunction) | Requirement Risk | Automated assertions for this persona may not match live behavior in either direction | Run TC_INVENTORY_007, TC_CART_008, TC_CHECKOUT_011 against the live app first and update FunctionalTestCases.md / automation before treating as final |
| `error_user`'s errors are explicitly documented as "random" | Technical Risk | Cannot write deterministic pass/fail automation for TC_INVENTORY_008 / TC_CHECKOUT_010 | Treat as observational/logging test cases, not hard gates in CI |
| SauceDemo "may be updated without notice" | Technical / External Risk | Locator-based automation could silently break | Recommend a scheduled smoke run (e.g. daily) against the live site to catch breakage early |
| Real 10-minute session timeout is slow to test in CI | Schedule Risk | TC_LOGIN_010 is impractical to run on every pipeline execution | Run as a separate long-running/manual check, not part of the standard CI gate |
| Undocumented tax formula and checkout error text | Requirement Risk | Exact-match assertions could be brittle | Use structural assertions (e.g. "grand total = item total + displayed tax") rather than hardcoded expected strings/values |

---

# 16. Assumptions

(Carried forward from Requirement Analysis §17 and Gap Analysis; documented here per Test Plan Standards §"Assumptions".)

- Post-session-timeout, the user is redirected to the Login page and must re-authenticate.
- "About" navigates away from the SPA to a Sauce Labs page (exact destination unconfirmed).
- Checkout inline error messages follow a generic "<Field> is required" pattern (exact string unconfirmed).

All assumptions above should be quickly confirmable by inspecting the live application, given SauceDemo's public availability.

**Resolved during automation execution (2026-08-07)**: "Cancel behaves identically on both Checkout Step 1 and Step 2" — confirmed **false** against the live application. Step 1 Cancel returns to Cart; Step 2 Cancel returns to Inventory. `FunctionalTestCases.md` (TC_CHECKOUT_008/009) and `GapAnalysis.md` (GAP-FR-05) updated accordingly.

---

# 17. Resource Planning

| Role | Responsibility |
|---|---|
| QA Manager | Overall test planning, stakeholder communication, sign-off |
| Test Lead | Test case review, execution coordination, conflict-resolution triage (`problem_user`) |
| Functional Testers | Execute functional test cases across all 7 modules and all 6 personas |
| Automation Engineers | Maintain and extend the Playwright automation suite (Section 20) |
| Performance / Accessibility Testers | Not allocated in this cycle — out of scope per Section 4; recommended for a future phase |

---

# 18. Roles & Responsibilities (RACI)

| Activity | QA | Sauce Labs Engineering | QA Automation Advocacy | Project Manager |
|---|---|---|---|---|
| Requirement Clarification | C | R | A | I |
| Test Case Design | R | I | C | I |
| Conflict Resolution (`problem_user`) | R/A | C | C | I |
| Test Data Preparation | R | I | C | I |
| Test Execution | R/A | I | I | I |
| Defect Triage | R | R | C | C |
| Sign-off | A | C | C | R |

R = Responsible, A = Accountable, C = Consulted, I = Informed

---

# 19. Test Schedule (High-Level)

| Phase | Activity |
|---|---|
| Planning | Requirement Analysis, Gap Analysis, Test Plan (this document) — complete |
| Test Design | Functional Test Case generation — complete (`07-outputs/TestCases/FunctionalTestCases.md`, 52 test cases) |
| Conflict Resolution | Verify `problem_user` behavior directly against https://www.saucedemo.com/ — pending |
| Automation | Playwright automation suite generated for all automation-candidate test cases (Section 20) — complete |
| Execution | Full functional test cycle across all 7 modules and 6 personas |
| Regression | Re-execute Smoke + business-critical scenarios on a recurring schedule (site may change without notice) |
| Closure | Test Summary Report, exit criteria review, sign-off |

Specific dates/durations are not defined in the source documents and are pending Project Manager input.

---

# 20. Automation Strategy

- **Automation Scope**: All 7 functional modules; Login, Cart, and Checkout happy-path are the highest-priority, highest-confidence automation targets.
- **Automation Objectives**: Provide a ready-to-run Playwright regression suite exercising SauceDemo's documented deterministic behavior; serve as a reference implementation given this app's own purpose as an automation training target.
- **Framework Implemented**: Playwright (driver) + Cucumber BDD, plain JavaScript/CommonJS — scaffolded and generated at `07-outputs/Automation/` using the **real, documented locators** from RequirementAnalysis.md §12 (not placeholders — a rare advantage since SauceDemo publishes its own locator table).
- **Automation Candidates**: 52 functional test cases — the majority "Yes" (fully automatable now against the live site); a small number "Partial" (session timeout — impractical in CI; `problem_user`/`error_user` defect-verification cases — pending conflict resolution or inherently non-deterministic).
- **CI/CD Integration**: GitHub Actions workflow generated at `07-outputs/Automation/Framework/.github/workflows/ci.yml`; runs directly against the live public site (no environment provisioning needed) — recommended on a scheduled cadence (e.g. daily) in addition to on-demand runs, given the "may change without notice" risk.
- **Maintenance Strategy**: Page Object Model using the exact IDs/CSS classes SauceDemo publishes; since these are stable, documented, developer-intended test hooks, maintenance overhead should be low unless Sauce Labs restructures the site.

---

# 21. Reporting Strategy

- **Daily/Per-Run Status Report**: Execution progress, pass/fail counts, blockers — especially flagging any locator drift if the live site changes.
- **Conflict Resolution Report**: Dedicated tracking of the `problem_user` defect conflict until resolved.
- **Test Execution Progress**: Tracked against the 52 functional test cases in `07-outputs/TestCases/FunctionalTestCases.md`.
- **Automation Status**: Automated vs. observational (non-deterministic) coverage percentage.
- **Release Readiness Report**: Not typically applicable (SauceDemo is a stable public reference app, not a pre-release product) — repurposed here as an automation-suite health report.

---

# 22. Metrics

| Metric | Target / Tracking |
|---|---|
| Requirement Coverage | 30/30 functional requirements (FR-01–FR-30) traced to test cases — see `07-outputs/RTM/RTM.md` |
| Test Case Coverage | 52 functional test cases across 7 modules |
| Test Execution Progress | % executed vs. planned |
| Pass Rate | Tracked per execution cycle |
| Automation Coverage | Majority of 52 test cases automated as real scenarios; remainder as `@manual`/observational, tracked in `AutomationSummary.md` |
| Conflict Resolution Status | `problem_user` defect conflict: open/resolved |
| Site-Drift Incidents | Number of times documented locators/behavior no longer match the live site |

---

# 23. Defect Management

| Aspect | Definition |
|---|---|
| Defect Lifecycle | New → Assigned → In Progress → Fixed → Retest → Closed / Reopened |
| Severity | Critical, High, Medium, Low (per `03-standards/testing-standards.md`) |
| Priority | P1 (Business Critical), P2 (High), P3 (Medium), P4 (Low) |
| Special Handling | Defects tied to intentional test personas (problem_user, error_user, performance_glitch_user, visual_user) are **not** bugs — they are documented features; only unexpected deviations from documented persona behavior should be logged as defects |
| Escalation | Conflicts between source documents (e.g. `problem_user`) escalated to QA Lead for live-site verification, not treated as a standard defect |

---

# 24. Release Readiness Criteria

Not directly applicable — SauceDemo is a live, stable, publicly maintained reference application rather than a product awaiting release. Repurposed as **Automation Suite Readiness Criteria**:

- All Exit Criteria (Section 12) are met.
- All P1/Critical functional test cases pass against the live site.
- The `problem_user` conflict is resolved and reflected in both FunctionalTestCases.md and the automation suite.
- Outstanding Gap Analysis clarification questions are either resolved or formally accepted as known limitations.

---

# 25. Dependencies

| Dependency | Type |
|-----------|------|
| Public availability of https://www.saucedemo.com/ | External (Sauce Labs-hosted) |
| JavaScript-enabled browsers in the test execution environment | Client/Environment |
| Network access to saucedemo.com from CI/test infrastructure | Infrastructure |

---

# 26. Compliance

This Test Plan follows:
- IEEE 829 (Test Documentation)
- ISO/IEC/IEEE 29119 (Software Testing)
- ISTQB best practices
- This framework's `03-standards/testplan-standards.md` and `03-standards/testing-standards.md`

---

# 27. Approval

| Role | Name | Date | Status |
|---|---|---|---|
| QA Manager | | | Pending |
| Project Manager | | | Pending |
| QA Automation Advocacy Team | | | Pending |

---

# Open Items Requiring Clarification Before Full Sign-Off

Carried forward from the Gap Analysis Report (`07-outputs/GapAnalysis/GapAnalysis.md`):

1. Which specific defect(s) does `problem_user` actually exhibit? (Direct conflict between PDF and docx.)
2. What is the exact inline error message text for each of the 3 mandatory checkout fields?
3. What is the tax calculation formula used in the Order Overview step?
4. What exact behavior occurs when a session times out?
5. Where does the "About" menu link navigate to?

---

# Output Quality Statement

This Test Plan is business-focused, risk-based, requirement-traceable (see Section 5 and Requirement Analysis §21), and structured for stakeholder review per `03-standards/testplan-standards.md`. Given SauceDemo's unusually thorough source documentation (exact URLs, exact locators, exact login error strings), this plan should be treated as **near-final** rather than a rough draft — the few open items above are narrow and quickly verifiable against the live application.
