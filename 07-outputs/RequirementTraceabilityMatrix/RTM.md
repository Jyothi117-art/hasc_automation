# Requirements Traceability Matrix (RTM)

---

# Document Information

| Field | Value |
|--------|-------|
| Project Name | Amazon E-Commerce E2E Test Requirements |
| Application | Amazon E-Commerce Platform (Web) |
| Release | Not specified |
| Version | 1.0 |
| Prepared By | AI QA Framework (RTM Agent) |
| Generated Date | 2026-07-28 |
| Status | Draft |

---

# Purpose

This RTM establishes end-to-end traceability between the requirements identified in RequirementAnalysis.md, the Gap Analysis findings, the Test Plan, and the 79 Functional Test Cases generated for the Amazon E-Commerce Platform. It enables requirement coverage verification, change impact analysis, and release-readiness assessment.

---

# Requirement Coverage Summary

| Category | Count |
|----------|------:|
| Total Requirements | 32 |
| Functional Requirements | 32 |
| Non-Functional Requirements | 0 (not documented — see GapAnalysis.md) |
| Business Rules (explicitly stated) | 10 |
| User Stories | 0 (no Jira source available) |
| APIs | 0 (no API documentation available) |
| UI Screens | Not documented (no Figma/screenshots available) |

---

# Requirement Traceability Matrix

| Requirement ID | Requirement Description | Module | Priority | Business Rule | User Story | Test Plan | Functional TC | API TC | UI TC | Security TC | Accessibility TC | Automation Status | Automation Script | Execution Status | Defect ID | Remarks |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| REQ-001 | Register new Amazon account | User Registration | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_REG_001 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-002 | Validate mandatory registration fields | User Registration | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_REG_002, TC_REG_003, TC_REG_004, TC_REG_009, TC_REG_010 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-003 | OTP/email/mobile verification during registration | User Registration | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_REG_006, TC_REG_007, TC_REG_008 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-004 | Prevent duplicate registration | User Registration | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_REG_005 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-005 | Login using valid credentials | Login | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_LOGIN_001, TC_LOGIN_010 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-006 | OTP/MFA verification during login | Login | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_LOGIN_006, TC_LOGIN_007 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-007 | Validate invalid login attempts | Login | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_LOGIN_002, TC_LOGIN_003, TC_LOGIN_004, TC_LOGIN_005, TC_LOGIN_009 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-008 | Dashboard access after login | Login | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_LOGIN_008 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-009 | Search products using keywords | Product Search | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_SEARCH_001, TC_SEARCH_002, TC_SEARCH_003, TC_SEARCH_008 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-010 | Category navigation | Product Search | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_SEARCH_005 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-011 | Filters, sorting, suggestions | Product Search | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_SEARCH_004, TC_SEARCH_006, TC_SEARCH_007 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-012 | Product images, price, ratings, reviews | Product Details | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_PDP_001, TC_PDP_005 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-013 | Stock and delivery availability | Product Details | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_PDP_002, TC_PDP_003, TC_PDP_004 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-014 | Add product to cart | Cart Management | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CART_001, TC_CART_009 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-015 | Add multiple products | Cart Management | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CART_002 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-016 | Update quantities | Cart Management | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CART_003, TC_CART_004, TC_CART_005, TC_CART_006 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-017 | Remove products | Cart Management | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CART_007 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-018 | Validate cart totals | Cart Management | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CART_008, TC_CART_010 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-019 | Proceed to checkout | Checkout | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CHK_001, TC_CHK_002, TC_CHK_008 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-020 | Add/select shipping address | Checkout | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CHK_003, TC_CHK_005 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-021 | Address validation | Checkout | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CHK_004, TC_CHK_007 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-022 | Select delivery preferences | Checkout | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_CHK_006 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-023 | Apply coupon codes | Coupons and Offers | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_COUP_001, TC_COUP_002, TC_COUP_003, TC_COUP_004, TC_COUP_007, TC_COUP_008 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-024 | Verify promotional offers | Coupons and Offers | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_COUP_005 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-025 | Validate discount calculations | Coupons and Offers | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_COUP_006 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-026 | Card/UPI/Net Banking/Wallet payment | Payment | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_PAY_001, TC_PAY_002, TC_PAY_003, TC_PAY_004 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-027 | Successful and failed payment handling | Payment | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_PAY_005, TC_PAY_006, TC_PAY_007, TC_PAY_008, TC_PAY_009, TC_PAY_011 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-028 | Order generation on success | Payment | P1 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_PAY_010 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-029 | Order summary | Order Confirmation | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_ORD_001, TC_ORD_005 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-030 | Email/SMS confirmation | Order Confirmation | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_ORD_002, TC_ORD_003, TC_ORD_004 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-031 | Logout from application | Logout | P3 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_LOGOUT_001, TC_LOGOUT_004 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |
| REQ-032 | Secure session closure | Logout | P2 | Documented in RequirementAnalysis.md Sec.9 | N/A (no Jira source) | TestPlan.md - Scope/Test Strategy | TC_LOGOUT_002, TC_LOGOUT_003 | N/A | N/A | N/A | N/A | Manual (Automation Candidate: see FunctionalTestCases.md) | N/A | Not Executed | N/A | Covered |

---

# Requirement Coverage Analysis

| Module | Total Requirements | Covered | Pending | Coverage % |
|----------|------------------:|--------:|--------:|-----------:|
| User Registration | 4 | 4 | 0 | 100% |
| Login | 4 | 4 | 0 | 100% |
| Product Search | 3 | 3 | 0 | 100% |
| Product Details | 2 | 2 | 0 | 100% |
| Cart Management | 5 | 5 | 0 | 100% |
| Checkout | 4 | 4 | 0 | 100% |
| Coupons and Offers | 3 | 3 | 0 | 100% |
| Payment | 3 | 3 | 0 | 100% |
| Order Confirmation | 2 | 2 | 0 | 100% |
| Logout | 2 | 2 | 0 | 100% |
| **Total** | **32** | **32** | **0** | **100%** |

---

# Functional Test Coverage

| Module | Functional Test Cases | Executed | Passed | Failed |
|----------|---------------------:|---------:|-------:|-------:|
| User Registration | 10 | 0 | 0 | 0 |
| Login | 10 | 0 | 0 | 0 |
| Product Search | 8 | 0 | 0 | 0 |
| Product Details | 5 | 0 | 0 | 0 |
| Cart Management | 10 | 0 | 0 | 0 |
| Checkout | 8 | 0 | 0 | 0 |
| Coupons and Offers | 8 | 0 | 0 | 0 |
| Payment | 11 | 0 | 0 | 0 |
| Order Confirmation | 5 | 0 | 0 | 0 |
| Logout | 4 | 0 | 0 | 0 |
| **Total** | **79** | **0** | **0** | **0** |

*Execution has not yet started; all counts will be updated once the Test Plan's execution phase begins.*

---

# API Test Coverage

| Module | API Test Cases | Executed | Passed | Failed |
|----------|---------------:|---------:|-------:|-------:|
| Not Applicable | 0 | 0 | 0 | 0 |

No API documentation is available for this cycle (see GapAnalysis.md — Missing API Requirements). API Test Coverage is Out of Scope per TestPlan.md.

---

# UI Test Coverage

| Module | UI Test Cases | Executed | Passed | Failed |
|----------|--------------:|---------:|-------:|-------:|
| Not Applicable | 0 | 0 | 0 | 0 |

No Figma designs or screenshots are available for this cycle (see GapAnalysis.md — Missing UI Requirements). Dedicated UI Test Coverage is Out of Scope per TestPlan.md; conventional UI checks are embedded within the Functional suite.

---

# Security Test Coverage

| Module | Test Cases | Executed | Passed | Failed |
|---------|-----------:|---------:|-------:|-------:|
| Login (embedded) | 2 (TC_LOGIN_009, TC_LOGOUT_002/004) | 0 | 0 | 0 |

A dedicated Security Test Case set has not yet been generated (recommended as a follow-on per TestCoverageReport.md).

---

# Accessibility Test Coverage

| Module | Test Cases | Executed | Passed | Failed |
|---------|-----------:|---------:|-------:|-------:|
| Not Applicable | 0 | 0 | 0 | 0 |

No accessibility requirements/WCAG level documented (see GapAnalysis.md). Not yet generated.

---

# Automation Coverage

| Module | Manual Test Cases | Automated | Pending | Automation % |
|---------|-----------------:|----------:|---------:|-------------:|
| User Registration | 10 | 0 | 10 | 0% |
| Login | 10 | 0 | 10 | 0% |
| Product Search | 8 | 0 | 8 | 0% |
| Product Details | 5 | 0 | 5 | 0% |
| Cart Management | 10 | 0 | 10 | 0% |
| Checkout | 8 | 0 | 8 | 0% |
| Coupons and Offers | 8 | 0 | 8 | 0% |
| Payment | 11 | 0 | 11 | 0% |
| Order Confirmation | 5 | 0 | 5 | 0% |
| Logout | 4 | 0 | 4 | 0% |
| **Total** | **79** | **0** | **79** | **0%** |

Automation has not yet begun. Recommended automation candidates are listed in FunctionalTestCases.md's Automation Recommendations section and TestPlan.md's Automation Strategy.

---

# Requirement Status

| Requirement ID | Status |
|---------------|--------|
| REQ-001 – REQ-032 | Covered (test cases designed; execution Not Started) |

---

# Requirement Change History

| Requirement ID | Change Type | Version | Impact |
|---------------|-------------|---------|--------|
| REQ-001 – REQ-032 | New | 1.0 | Initial baseline — first-time RTM generation |

---

# Defect Traceability

| Defect ID | Requirement ID | Test Case ID | Severity | Status |
|-----------|----------------|--------------|----------|--------|
| None | N/A | N/A | N/A | No execution has occurred yet; no defects logged |

---

# Risk Traceability

| Requirement | Risk | Mitigation |
|------------|------|-----------|
| REQ-002 (Mandatory Field Validation) | Exact field rules unconfirmed | Confirm with BA before automation (GapAnalysis.md GAP-001) |
| REQ-007 (Invalid Login Handling) | Lockout policy unconfirmed | Confirm with PO (GapAnalysis.md GAP-002) |
| REQ-019/020/021 (Checkout) | Guest checkout policy unconfirmed | Confirm with PO (GapAnalysis.md GAP-005) |
| REQ-025 (Discount Calculation) | Calculation formula unconfirmed | Confirm with BA (GapAnalysis.md BR-GAP-003) |
| REQ-027 (Payment Failure Handling) | Retry/timeout behavior unconfirmed | Confirm with PO (GapAnalysis.md GAP-007) |
| REQ-032 (Session Closure) | Session-timeout policy unconfirmed | Confirm with BA (GapAnalysis.md GAP-009) |

---

# Dependency Mapping

| Requirement | Dependency | Impact |
|------------|------------|--------|
| REQ-003, REQ-006 | OTP/Email/SMS Service Availability | Blocks Registration/Login test execution if sandbox unavailable |
| REQ-026, REQ-027, REQ-028 | Payment Gateway Sandbox Availability | Blocks Payment/Order test execution if sandbox unavailable |
| REQ-030 | Notification Service Availability | Blocks Order Confirmation notification test execution |

---

# Automation Readiness

| Requirement | Automation Candidate | Framework | Remarks |
|------------|----------------------|----------|---------|
| REQ-005, REQ-006 | Yes | Playwright / Selenium | Login happy paths — high frequency, stable |
| REQ-014–REQ-018 | Yes | Playwright / Selenium | Cart Add/Update/Remove — high frequency, stable |
| REQ-019, REQ-020 | Yes | Playwright / Selenium | Checkout happy path |
| REQ-026, REQ-028 | Yes | Playwright / Selenium | Payment happy paths (all 4 modes) |
| REQ-029 | Yes | Playwright / Selenium | Order Confirmation summary |
| REQ-007 (lockout scenario), REQ-027 (gateway timeout) | Partial | Manual first, automate post-clarification | Depends on confirming assumed business rules |

---

# Release Readiness

| Category | Status |
|----------|--------|
| Requirement Coverage | 100% (32/32 requirements mapped to at least one test case) |
| Functional Testing | Designed — Execution Not Started |
| API Testing | Out of Scope (no API docs) |
| UI Testing | Out of Scope (no design artifacts) |
| Security Testing | Partial (embedded checks only; dedicated suite recommended) |
| Accessibility Testing | Not Started (no requirements documented) |
| Automation Coverage | 0% (not yet started) |
| Regression Testing | Not Started |

---

# Traceability Summary

| Category | Coverage |
|----------|----------|
| Requirement Coverage | 100% (32/32) |
| Functional Coverage | 100% (79 test cases mapped, 0 orphan requirements, 0 orphan test cases) |
| API Coverage | N/A (out of scope) |
| UI Coverage | N/A (out of scope) |
| Security Coverage | Partial |
| Accessibility Coverage | Not started |
| Automation Coverage | 0% |
| Regression Coverage | Not started (full regression planned per TestPlan.md) |

---

# AI Recommendations

- Requirement coverage is complete (100%) for all functional requirements identified from the available PRD — no orphan requirements or orphan test cases were detected.
- Prioritize confirming the six risk items in the Risk Traceability section before beginning automation, to avoid rework.
- Add API Test Cases and UI Test Cases as separate RTM columns once Swagger/Figma documentation becomes available (currently N/A across all 32 rows).
- Add a dedicated Security Test Case column once the recommended Security suite is generated.
- Begin automation with the "Yes" candidates identified in Automation Readiness to establish an early regression safety net.

---

# Conclusion

This is the first-time RTM generation for the Amazon E-Commerce Platform. All 32 functional requirements derived from the PRD are fully traced to the Test Plan and to one or more of the 79 Functional Test Cases, with zero orphan requirements and zero orphan test cases. API and UI test coverage are explicitly Out of Scope for this cycle due to missing source documentation (tracked in GapAnalysis.md). Test execution, automation, and defect traceability have not yet begun and will be updated incrementally as the QA cycle progresses — this RTM must not be regenerated from scratch on future runs; only affected rows should be added or updated per RTMOrchestrator.md rules.

---

# Approval

| Role | Name | Date |
|------|------|------|
| Business Analyst | Pending | |
| Product Owner | Pending | |
| QA Lead | Pending | |
| QA Manager | Pending | |
