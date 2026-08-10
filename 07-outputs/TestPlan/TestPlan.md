# Test Plan — SauceDemo (Swag Labs)

## 1. Document Information

| Field | Value |
|---|---|
| Project Name | SauceDemo (Swag Labs) |
| Application Name | Swag Labs E-Commerce Demo |
| Version | 1.0 |
| Prepared By | Test Plan Orchestrator (testplan-gen-prompt.md) |
| Reviewed By | Pending |
| Date | 2026-08-10 |
| Revision History | v1.0 — Initial full generation |

---

## 2. Introduction

**Project Overview:** SauceDemo is a stateless, publicly hosted e-commerce reference application used to validate UI test automation frameworks (Selenium, Playwright, Cypress, WebdriverIO). It is intentionally side-effect-free, with 6 fixed personas simulating distinct behaviors.

**Business Objective:** Provide a stable, deterministic target so automation teams and trainers can validate positive and negative test scenarios reliably.

**Scope of Testing:** Functional UI validation of Login, Inventory/Catalog, Cart, Checkout, Order Confirmation, and Navigation — across all 6 personas.

---

## 3. Objectives

- Validate all documented business rules (BR-01 through BR-11).
- Verify the end-to-end happy-path flow (login → browse → cart → checkout → confirmation).
- Detect and confirm each persona's intentional defect (locked-out, broken UI, performance delay, random errors, visual defects).
- Establish requirement-to-test traceability via the RTM.
- Identify automation-ready candidates for the Playwright Automation Orchestrator.

---

## 4. Scope

### In Scope
- Login / Authentication (all 6 personas)
- Product Catalog display and sorting
- Shopping Cart (add/remove/persistence)
- 2-step Checkout + Order Confirmation
- Hamburger Menu navigation (Logout, Reset App State, All Items)
- Cross-browser rendering (Chrome, Firefox, Safari, Edge — desktop)

### Out of Scope
- API testing (no API is exposed — UI-layer only, per RequirementAnalysis.md §7)
- Accessibility (WCAG) testing — no requirements documented (GAP-10)
- Security penetration testing beyond credential-matching behavior (GAP-11)
- Mobile native app testing (explicit PRD Non-Goal)
- Payment gateway integration testing (explicit PRD Non-Goal — no real payment processing exists)

---

## 5. Test Items

Login, Inventory/Product Catalog, Product Detail, Shopping Cart, Checkout Step 1 (Customer Information), Checkout Step 2 (Order Overview), Order Confirmation, Hamburger Menu.

---

## 6. Test Approach

- **Functional Testing** — primary approach; covers all 47 test cases in FunctionalTestCases.md.
- **Regression Testing** — re-run full suite on any future requirement-document change (via Change Impact Analysis).
- **Smoke Testing** — subset covering login (standard_user) → add to cart → checkout → confirmation.
- **Risk-Based Testing** — prioritize Login and Checkout (High priority, revenue-adjacent flows) over Navigation (Low priority).
- **Exploratory Testing** — required for `error_user` (BR-10), since its behavior is explicitly non-deterministic (GAP-09).
- **Automation Strategy** — see §23.

---

## 7. Testing Types

Functional, UI, Cross-Browser. **Not applicable this cycle:** API (none exposed), Accessibility, Security (beyond auth), Performance load testing (only the single-user `performance_glitch_user` delay is in scope, not multi-user load).

---

## 8. Test Environment

| Item | Detail |
|---|---|
| Environment | Public production instance — https://www.saucedemo.com/ |
| Browsers | Chrome, Firefox, Safari, Edge (desktop) |
| Devices | Desktop only (no mobile requirement documented) |
| Backend/API | None exposed — UI-layer only |
| Test Data | 6 fixed personas (see §9); no environment-specific data setup needed since the app is stateless |

---

## 9. Test Data Strategy

- **Test Accounts:** `standard_user`, `locked_out_user`, `problem_user`, `performance_glitch_user`, `error_user`, `visual_user` — all password `secret_sauce`.
- **Data Refresh:** Not applicable — application resets state on every new login session (no persistence).
- **Data Privacy:** No real personal data is collected; checkout fields (First Name, Last Name, Postal Code) can use synthetic values freely.
- **Synthetic Data:** Checkout customer-info fields use arbitrary synthetic values (e.g., "John" / "Doe" / "12345").

---

## 10. Test Deliverables

- This Test Plan (`TestPlan.md`)
- Functional Test Cases (`FunctionalTestCases.md` / `.xlsx`)
- Requirement Traceability Matrix (`RTM.md` / `.xlsx`)
- Test Case Evaluation Report (`TestCoverageReport.md`)
- Test Plan Evaluation Report (`TestPlanEvaluation.md`)
- Playwright automation scripts (future cycle, via Playwright Automation Orchestrator)

---

## 11. Entry Criteria

- Requirement Analysis and Gap Analysis completed (done — see RequirementAnalysis.md, GapAnalysis.md).
- Functional Test Cases reviewed and approved (Test Case Evaluator: Approved with Comments, 91/100).
- Public SauceDemo environment reachable.

## 12. Exit Criteria

- All High-priority test cases (23 of 47) executed with results recorded.
- No unresolved Major defects in core flows (Login, Checkout).
- RTM shows 100% requirement-to-test-case mapping for BR-01–BR-11.

## 13. Suspension Criteria

- SauceDemo public instance is unreachable/down.
- A core flow (Login or Checkout) is completely blocked by an environment issue unrelated to persona-specific intentional defects.

## 14. Resumption Criteria

- Environment restored and confirmed reachable via a smoke check (TC_LOGIN_001).

---

## 15. Risk Analysis

| Risk | Category | Likelihood | Impact | Mitigation |
|---|---|---|---|---|
| `error_user` behavior is non-deterministic (GAP-09) | Technical | High | Medium | Treat as exploratory/manual; do not gate release on a fixed assertion. |
| Unconfirmed assumptions (GAP-01, GAP-05, GAP-06) resolve differently than assumed | Business | Medium | Medium | Re-run affected test cases once product confirms; RTM flags these rows for easy re-visit. |
| Public site under third-party (Sauce Labs) control — no SLA for this test team | Environment | Low | Medium | Smoke-test before each run; treat outages as suspension, not defects. |
| No API layer means UI-only automation is inherently more brittle to markup changes | Technical | Medium | Medium | Use documented stable id/class selectors (§6 of RequirementAnalysis.md) rather than fragile text/position selectors. |

---

## 16. Assumptions

- "Current" version (May 2026 per source doc) is the version under test.
- Cross-browser scope is desktop Chrome/Firefox/Safari/Edge only, per PRD Technical Requirement #10.
- 6 assumption-based test cases (see FunctionalTestCases.md, flagged individually) will be revisited once GAP-01, GAP-05, GAP-06, GAP-09 are confirmed by product/business.

## 17. Dependencies

- Public availability of https://www.saucedemo.com/ (third-party-hosted, outside this team's control).
- No authentication service, payment gateway, or other external integration dependency exists (explicitly none per RequirementAnalysis.md §7).

---

## 18. Resource Planning

| Role | Allocation |
|---|---|
| Manual QA | 1 |
| Automation QA | 1 (Playwright, per Playwright Automation Orchestrator once wired to this test case set) |
| Test Manager | 1 (part-time oversight) |

Performance, Security, and Accessibility specialist roles are **not allocated this cycle** — out of scope per §4.

## 19. Test Schedule

Planning → Test Design (done, this cycle) → Execution → Regression (on future requirement change) → Closure. No fixed calendar dates provided in source material; schedule is trigger-based (re-run on Change Impact Analysis flag) rather than date-based.

## 20. Roles and Responsibilities (RACI)

| Activity | QA | Development | Product Owner | Test Manager |
|---|---|---|---|---|
| Requirement Analysis | R | C | A | I |
| Test Case Design | R | I | C | A |
| Test Execution | R | I | I | A |
| Gap Confirmation (GAP-01/05/06/09) | C | I | A/R | I |
| Sign-off | I | I | A | R |

*(R = Responsible, A = Accountable, C = Consulted, I = Informed)*

---

## 21. Metrics

Requirement Coverage (target 100% of BR-01–BR-11), Test Case Coverage (47/47 executed), Pass %, Fail %, Automation Coverage (target: 42 of 47 candidates marked "Yes").

## 22. Defect Management Process

Standard lifecycle: New → Triaged → Assigned → Fixed → Retested → Closed. Severity/Priority follow standard High/Medium/Low per test case table in FunctionalTestCases.md. No formal SLA documented for this reference application — escalation is informal via product/business confirmation on flagged gaps.

## 23. Automation Strategy

- **Scope:** 42 of 47 test cases marked "Yes" for automation; 4 "Partial" (image-diff, long-running timeout, non-deterministic checkout defect); 1 "No" (TC_INV_011, `error_user`, inherently non-deterministic).
- **Tool:** Playwright (per this framework's `PlaywrightAutomationOrchestrator.md`), TypeScript/JavaScript/Java stack per team preference.
- **Framework:** Page Object Model, using the documented stable id/class locators from RequirementAnalysis.md §5.
- **CI/CD:** Not yet defined for this cycle — recommend wiring into the framework's existing GitHub Actions/Jenkins templates once automation scripts are generated.

## 24. Reporting

Recommend a simple Executive Summary + Test Coverage Report per cycle (already produced via the Test Case Evaluator); no dashboard tooling specified in source material.

## 25. Risks and Recommendations

- Resolve the 4 Major gaps (GAP-01, GAP-05, GAP-06, GAP-09) before treating this suite as a locked regression baseline.
- Consider a dedicated Accessibility and Security test cycle in a future iteration — both are currently unwired in the framework (no populated agent/orchestrator exists yet).
- Wire the Playwright Automation Orchestrator against `FunctionalTestCases.md` as the immediate next step to convert the 42 "Yes" candidates into executable scripts.

---

*This Test Plan is Approved with Comments per the Test Plan Evaluator — see `09-evaluators/eval_outputs/TestPlanEvaluation.md`.*
