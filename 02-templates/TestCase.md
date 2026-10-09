# Test Case Template

## Objective

Generate comprehensive, production-ready, reusable, and automation-friendly test cases with complete requirement traceability.

Every test case must be independent, easy to understand, and executable by both Manual QA Engineers and Automation Engineers.

---

# Standard Test Case Columns

Every test case, regardless of type (Functional, UI, API, Security, Accessibility, Performance), must use exactly these 16 columns — no more, no fewer:

1. Test Case ID
2. Requirement ID
3. Module
4. Feature
5. Test Case Type — `FUNCTIONAL` / `UI` / `API` / `SECURITY` / `ACCESSIBILITY` / `PERFORMANCE` / `GENERIC`
6. Test Scenario
7. Preconditions
8. Test Data
9. Test Steps
10. Expected Result
11. Priority
12. Severity
13. Test Design Technique
14. Automation Candidate
15. Suggested Framework
16. Tags

Requirement ID traceability may originate from a BRD, PRD, FRD, Jira Story, Acceptance Criteria, Figma Screen, or API Endpoint — but it is always recorded in the single **Requirement ID** column above. No test case should exist without requirement traceability.

## Generic Test Case Columns (Conditional)

These 3 additional columns are included **only** when Generic Test Case generation is explicitly invoked (`test_case_generation_mode = FUNCTIONAL_AND_GENERIC`). They do not apply to Functional-only, UI, API, Security, Accessibility, or Performance test cases:

- Generic Test Case ID
- Generic Test Case Source Worksheet
- Generic Test Case Source Reference

For a project-specific test case (Test Case Type = `FUNCTIONAL`, `UI`, `API`, `SECURITY`, `ACCESSIBILITY`, or `PERFORMANCE`), these 3 columns are omitted entirely rather than filled with `N/A`.

For a Generic Test Case (Test Case Type = `GENERIC`), preserve the original Generic Test Case ID, source worksheet name, and source/reference from `010-GenericTestCases/GenericTestCases.xlsx` (read-only — never modify the library).

---

# Preconditions

Include:

- Environment
- User Role
- Required Configuration
- Required Test Data
- Browser / Device
- Login State

---

# Test Data

Provide:

- Valid Data
- Invalid Data
- Boundary Data
- Negative Data
- Dynamic Data
- Mock Data (if applicable)

---

# Test Steps

Every step should:

- Be clear
- Be executable
- Validate one business action
- Avoid ambiguity

---

# Expected Result

Expected results must be:

- Measurable
- Observable
- Business-oriented
- Verifiable

Never use vague statements such as:

❌ Should work

Instead use:

✅ User is redirected to Dashboard page.

---

# Priority

Use:

- P1 – Critical
- P2 – High
- P3 – Medium
- P4 – Low

---

# Severity

Use:

- Critical
- High
- Medium
- Low

---

# Test Design Technique

Mention technique used:

- Boundary Value Analysis
- Equivalence Partitioning
- Decision Table
- State Transition
- Error Guessing
- Pairwise Testing
- Risk-Based Testing

---

# Validation Coverage

Guidance for populating the **Test Steps** / **Expected Result** columns — not a separate column. Where applicable include:

- Business Rules
- Mandatory Fields
- Optional Fields
- Input Validation
- Output Validation
- Error Messages
- Navigation
- Session Management
- Authorization
- Authentication
- Audit Logs
- Notifications

---

# Edge Case Coverage

Guidance for populating the **Test Data** / **Test Steps** columns — not a separate column. Always consider:

- Null
- Blank
- Empty
- Invalid Data
- Boundary Values
- Duplicate Records
- Concurrent Users
- Session Timeout
- Network Failure
- Browser Refresh

---

# Automation Candidate / Suggested Framework

Guidance for the **Automation Candidate** and **Suggested Framework** columns:

- Automation Candidate: Yes / No / Partial
- Suggested Framework: Playwright / Selenium / Cypress / WebdriverIO / Appium / n/a

---

# Tags

Guidance for the **Tags** column — also carries any test-type/classification nuance not captured by Test Case Type (e.g. Database, Regression, Smoke, Sanity, Responsive, Cross-Browser):

- Smoke
- Regression
- Critical Path
- Responsive
- Cross-Browser
- Mobile
- Database

---

# Output Quality Standards

Every generated test case must be:

- Requirement Traceable
- Business Focused
- Reusable
- Independent
- Non-duplicative
- Automation Friendly
- Review Ready
- Production Ready