# Requirements Traceability Matrix (RTM)

---

# Document Information

| Field | Value |
|---|---|
| Project Name | SauceDemo (Swag Labs) |
| Application | Swag Labs E-Commerce Demo |
| Release | Current (May 2026) |
| Version | 1.0 |
| Prepared By | AI QA Framework — RTM Orchestrator |
| Generated Date | 2026-08-10 |
| Status | Draft |

---

# Purpose

The Requirement Traceability Matrix (RTM) ensures complete traceability of every requirement throughout the Software Testing Lifecycle for the SauceDemo reference application.

---

# Requirement Coverage Summary

| Category | Count |
|---|---:|
| Total Requirements (Business Rules) | 11 |
| Functional Requirements | 11 |
| Non-Functional Requirements | 0 (out of scope — see GapAnalysis GAP-04, GAP-10, GAP-11) |
| Business Rules | 11 |
| User Stories | 8 (from Business PRD) |
| APIs | 0 (none exposed) |
| UI Screens | 7 |

---

# Requirement Traceability Matrix

| Requirement ID | Requirement Description | Module | Priority | Business Rule | Test Plan | Functional TC | Automation Status | Execution Status | Remarks |
|---|---|---|---|---|---|---|---|---|---|
| BR-01 | Only 6 predefined usernames valid, shared password `secret_sauce` | Login | High | BR-01 | §6/§7 | TC_LOGIN_001, TC_LOGIN_006 | Automated (candidate) | Not Started | — |
| BR-02 | `locked_out_user` always blocked at login | Login | High | BR-02 | §6/§7 | TC_LOGIN_002 | Automated (candidate) | Not Started | — |
| BR-03 | Cart badge updates in real time, no page reload | Inventory/Cart | High | BR-03 | §6/§7 | TC_INV_006, TC_INV_007, TC_INV_008, TC_CART_002 | Automated (candidate) | Not Started | — |
| BR-04 | Checkout Step 1 mandatory fields with inline errors | Checkout | High | BR-04 | §6/§7 | TC_CHK_002, TC_CHK_003, TC_CHK_004, TC_CHK_005 | Automated (candidate) | Not Started | — |
| BR-05 | `problem_user` renders broken images + non-functional remove button | Inventory/Cart | Medium | BR-05 | §6/§7 | TC_INV_010, TC_CART_007, TC_CHK_009 | Partial | Not Started | TC_CHK_009 assumption-based (GAP not fully specified) |
| BR-06 | `performance_glitch_user` ~5s login delay | Login | Medium | BR-06 | §6/§15 | TC_LOGIN_008 | Automated (candidate) | Not Started | — |
| BR-07 | "Reset App State" clears cart without logout | Menu | Medium | BR-07 | §6/§7 | TC_MENU_003 | Automated (candidate) | Not Started | — |
| BR-08 | Application stateless server-side; no cross-run collision | (Cross-cutting) | Medium | BR-08 | §4, §8 | TC_CART_006 | Automated (candidate) | Not Started | Validated indirectly via cart-persistence test |
| BR-09 | Product catalog fixed at exactly 6 items | Inventory | Medium | BR-09 | §5 | TC_INV_001 | Automated (candidate) | Not Started | — |
| BR-10 | `error_user` random functional errors on sort/cart/checkout | (Cross-cutting) | Low | BR-10 | §6, §15 | TC_INV_011 | Not Automatable (non-deterministic) | Not Started | See GAP-09 — exploratory only |
| BR-11 | `visual_user` CSS/layout defects only | (Cross-cutting) | Low | BR-11 | §7 | TC_LOGIN_010 | Partial (image-diff needed) | Not Started | — |

*(All 47 Functional Test Cases map to one of the 11 rows above at the business-rule level; screen/navigation-only test cases — e.g. TC_INV_009, TC_CONF_001/002, TC_MENU_001/002/004, TC_LOGIN_011, TC_LOGIN_012 — trace to the page-level requirements in RequirementAnalysis.md §5 rather than a numbered business rule, and are covered under the "Screens/Navigation" traceability below.)*

---

# Screens / Navigation Traceability

| Screen | URL | Functional TC(s) |
|---|---|---|
| Login | `/` | TC_LOGIN_001–012 |
| Inventory | `/inventory.html` | TC_INV_001–012 |
| Product Detail | `/inventory-item.html?id=<N>` | TC_INV_009 |
| Cart | `/cart.html` | TC_CART_001–007 |
| Checkout Step 1 | `/checkout-step-one.html` | TC_CHK_001–005, TC_CHK_009 |
| Checkout Step 2 | `/checkout-step-two.html` | TC_CHK_006–008 |
| Order Confirmation | `/checkout-complete.html` | TC_CONF_001–002 |
| Hamburger Menu (overlay) | any authenticated page | TC_MENU_001–005 |

---

# Requirement Coverage Analysis

| Module | Total Requirements | Covered | Pending | Coverage % |
|---|---:|---:|---:|---:|
| Login | 2 (BR-01, BR-02) | 2 | 0 | 100% |
| Inventory/Cart | 2 (BR-03, BR-05) | 2 | 0 | 100% |
| Checkout | 1 (BR-04) | 1 | 0 | 100% |
| Menu | 1 (BR-07) | 1 | 0 | 100% |
| Cross-cutting | 5 (BR-06, BR-08, BR-09, BR-10, BR-11) | 5 | 0 | 100% |
| **Total** | **11** | **11** | **0** | **100%** |

---

# Functional Test Coverage

| Module | Functional Test Cases | Executed | Passed | Failed |
|---|---:|---:|---:|---:|
| Login | 12 | 0 | 0 | 0 |
| Inventory | 12 | 0 | 0 | 0 |
| Cart | 7 | 0 | 0 | 0 |
| Checkout | 9 | 0 | 0 | 0 |
| Order Confirmation | 2 | 0 | 0 | 0 |
| Menu | 5 | 0 | 0 | 0 |
| **Total** | **47** | **0** | **0** | **0** |

*Execution has not yet occurred — this run covers generation only (Requirement Analysis → Test Cases → Test Plan → RTM), not execution.*

---

# API / UI / Security / Accessibility Test Coverage

Not applicable this cycle — no API is exposed; no UI/Security/Accessibility test case generation is currently wired into the framework (see 00-framework/FrameworkManifest.md "Planned, not yet implemented").

---

# Automation Coverage

| Module | Manual Test Cases | Automated (Candidate) | Pending/Partial | Automation % |
|---|---:|---:|---:|---:|
| Login | 12 | 11 | 1 | 92% |
| Inventory | 12 | 10 | 2 | 83% |
| Cart | 7 | 7 | 0 | 100% |
| Checkout | 9 | 8 | 1 | 89% |
| Order Confirmation | 2 | 2 | 0 | 100% |
| Menu | 5 | 5 | 0 | 100% |
| **Total** | **47** | **42 (+1 not automatable)** | **4 partial** | **~89%** |

---

# Requirement Status

| Requirement ID | Status |
|---|---|
| BR-01 | Covered |
| BR-02 | Covered |
| BR-03 | Covered |
| BR-04 | Covered |
| BR-05 | Covered |
| BR-06 | Covered |
| BR-07 | Covered |
| BR-08 | Covered |
| BR-09 | Covered |
| BR-10 | Covered (exploratory — not automated) |
| BR-11 | Covered |

---

# Requirement Change History

| Requirement ID | Change Type | Version | Impact |
|---|---|---|---|
| BR-01–BR-11 | New | 1.0 | Initial full generation — no prior baseline existed |

---

# Defect Traceability

| Defect ID | Requirement ID | Test Case ID | Severity | Status |
|---|---|---|---|---|
| — | — | — | — | Not yet executed — no defects logged this cycle |

---

# Risk Traceability

| Requirement | Risk | Mitigation |
|---|---|---|
| BR-10 | `error_user` behavior is non-deterministic | Treat as exploratory/manual per TestPlan.md §15 |
| GAP-01/05/06 (cross-cutting) | Assumed expected results may not match actual product intent | Re-run affected test cases once product confirms; rows flagged above |

---

# Dependency Mapping

| Requirement | Dependency | Impact |
|---|---|---|
| All (BR-01–BR-11) | Public availability of https://www.saucedemo.com/ (third-party-hosted) | Outage suspends all execution per TestPlan.md §13 |

---

# Automation Readiness

| Requirement | Automation Candidate | Framework | Remarks |
|---|---|---|---|
| BR-01–BR-09, BR-11 | Yes/Partial | Playwright | Ready for Playwright Automation Orchestrator once invoked against FunctionalTestCases.md |
| BR-10 | No | — | Non-deterministic; exploratory only |

---

# Release Readiness

| Category | Status |
|---|---|
| Requirement Coverage | 100% (11/11 business rules mapped) |
| Functional Testing | Designed, not yet executed |
| API Testing | Not applicable |
| UI Testing | Not applicable (no dedicated UI orchestrator yet) |
| Security Testing | Not applicable (out of scope, GAP-11) |
| Accessibility Testing | Not applicable (out of scope, GAP-10) |
| Automation Coverage | ~89% candidate coverage; not yet scripted |
| Regression Testing | Not applicable — first-time run, no prior baseline |

---

# Traceability Summary

| Category | Coverage |
|---|---|
| Requirement Coverage | 100% (11/11) |
| Functional Coverage | 100% (47/47 test cases mapped to a requirement or screen) |
| Automation Coverage | ~89% (42 Yes + 4 Partial of 47) |

---

# AI Recommendations

- **Missing Requirement Coverage:** None at the business-rule level; Accessibility and Security requirements simply don't exist in the source material yet (GAP-10, GAP-11) — recommend a future requirements-gathering pass specifically for those two areas.
- **Missing Test Cases:** Postal Code boundary/format case (see TestCoverageReport.md F-002).
- **Missing Automation:** BR-10 (`error_user`) will remain unautomatable until/unless the persona's error triggers are made deterministic by the application itself.
- **High-Risk Requirements:** BR-05 and BR-10, both because their expected/actual behavior is only partially specified in source material.
- **Regression Scope:** Full 47-case suite, since this is the first-ever baseline — no prior run to scope a partial regression against.
- **Release Readiness:** Test design is complete and evaluated (Approved with Comments on both Test Cases and Test Plan); actual execution and defect logging have not yet occurred.

---

# Conclusion

This is the first-time RTM generation for SauceDemo. All 11 identified business rules and all 7 documented screens have complete requirement-to-test-case traceability across the 47 generated Functional Test Cases, with ~89% automation-candidate coverage. No requirement is orphaned and no test case is unmapped. The primary outstanding items are the 4 Major gaps carried over from GapAnalysis.md (GAP-01, GAP-05, GAP-06, GAP-09), and the complete absence of execution data, since this cycle covers artifact generation only.

---

# Approval

| Role | Name | Date |
|---|---|---|
| Business Analyst | Pending | — |
| Product Owner | Pending | — |
| QA Lead | Pending | — |
| QA Manager | Pending | — |

---

# Output Quality Standards

The generated RTM shall be:

- Requirement Traceable
- Standards Compliant
- Business Focused
- Review Ready
- Audit Ready
- Automation Ready
- Enterprise Grade
