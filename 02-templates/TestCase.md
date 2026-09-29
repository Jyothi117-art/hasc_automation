# Test Case Template

## Objective

Generate comprehensive, production-ready, reusable, and automation-friendly test cases with complete requirement traceability.

Every test case must be independent, easy to understand, and executable by both Manual QA Engineers and Automation Engineers.

---

# Test Case Information

- Test Case ID
- Requirement ID(s)
- User Story ID
- Epic ID
- Module
- Feature
- Sub Feature
- Test Scenario
- Test Objective
- Test Case Type
- Generic Test Case ID
- Generic Test Case Source Worksheet
- Generic Test Case Source Reference

## Generic Test Case Traceability

When the test case is a project-specific functional test case:

- Test Case Type = `FUNCTIONAL`
- Generic Test Case ID = `N/A`
- Generic Test Case Source Worksheet = `N/A`
- Generic Test Case Source Reference = `N/A`

When the test case is selected from the Generic Test Case Library:

- Test Case Type = `GENERIC`
- Generic Test Case ID = Original Generic Test Case ID
- Generic Test Case Source Worksheet = Original worksheet name
- Generic Test Case Source Reference = Original source/reference, if available

Generic Test Case information must be preserved from:

`010-GenericTestCases/GenericTestCases.xlsx`

The Generic Test Case Library must not be modified.

---

# Traceability

Map each test case to:

- BRD
- PRD
- FRD
- Jira Story
- Acceptance Criteria
- Figma Screen
- API Endpoint (if applicable)

No test case should exist without requirement traceability.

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

# Test Classification

Specify:

- Functional
- UI
- API
- Database
- Security
- Accessibility
- Performance
- Regression
- Smoke
- Sanity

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

Where applicable include:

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

Always consider:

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

# Automation Recommendation

Specify:

- Automation Candidate
- Automation Priority
- Suggested Framework
- Estimated Complexity

---

# Tags

Include:

- Smoke
- Regression
- Critical Path
- UI
- API
- Mobile
- Accessibility
- Security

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