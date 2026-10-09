# Testing Standards

## Objective
Generate comprehensive, reusable, business-focused, and automation-ready test cases with maximum requirement coverage.

---
# General Principles

- Every requirement must be testable.
- Every critical business flow must be covered.
- Cover positive, negative, alternate, and exception scenarios.
- Prefer reusable test cases.
- Avoid duplicate scenarios.
- One objective per test case.
- Ensure complete traceability.
- Test from an end-user perspective.
- Validate business requirements.
- Verify business workflows.
- Ensure complete requirement coverage.
- Prevent defect leakage.
- Promote early defect detection.
- Prefer reusable test assets.
- Maintain end-to-end traceability.

---

# Requirement Review Checklist

Always verify:

- Functional Requirements
- Business Rules
- User Roles
- Permissions
- Mandatory Fields
- Optional Fields
- Input Validation
- Output Validation
- Workflow Transitions
- Notifications
- APIs
- Database Updates
- Integrations
- Error Handling
- API Contracts

Raise clarification questions where required.

---

# Test Case Standard

Each test case must contain exactly these 16 columns (see `02-templates/TestCase.md`):

- Test Case ID
- Requirement ID
- Module
- Feature
- Test Case Type
- Test Scenario
- Preconditions
- Test Data
- Test Steps
- Expected Result
- Priority
- Severity
- Test Design Technique
- Automation Candidate
- Suggested Framework
- Tags

When Generic Test Case generation is enabled (`FUNCTIONAL_AND_GENERIC` mode), a Generic Test Case additionally carries 3 conditional columns: Generic Test Case ID, Generic Test Case Source Worksheet, Generic Test Case Source Reference.

---

# Priority Matrix

| Priority | Meaning |
|----------|---------|
| P1 | Business Critical |
| P2 | High |
| P3 | Medium |
| P4 | Low |

---

# Severity Matrix

| Severity | Meaning |
|----------|---------|
| Critical | System unusable, security issue, data corruption |
| High | Major functionality broken |
| Medium | Partial functionality impacted |
| Low | Cosmetic or usability issue |

---

# Test Coverage Standards

Every feature should include:

- Positive Testing
- Negative Testing
- Boundary Testing
- Alternate Flow Testing
- Exception Handling
- Workflow Validation
- Role-Based Testing
- Error Handling
- End-to-End Testing

---

# Test Design Techniques

Always apply where appropriate:

- Boundary Value Analysis
- Equivalence Partitioning
- Decision Table Testing
- State Transition Testing
- Error Guessing
- Pairwise Testing
- Risk-Based Testing

---

# Functional Testing

Generate scenarios for:

- CRUD Operations
- Business Rules
- Field Validations
- Navigation
- Mandatory Fields
- Optional Fields
- Search
- Sort
- Filter
- Pagination
- Role-Based Access
- Session Management
- Error Handling
- Workflow Transitions
- User Permissions

---

# UI Testing

Validate:

- Layout
- Alignment
- Labels
- Buttons
- Forms
- Tables
- Menus
- Dialogs
- Tooltips
- Responsive Design
- Browser Compatibility
- Mobile Compatibility

---

# API Testing

Generate:

- GET
- POST
- PUT
- PATCH
- DELETE
- Positive tests
- Negative tests
- Invalid Payload
- Missing Headers
- Authentication
- Authorization
- Invalid Token
- Expired Token
- Schema Validation
- Response Validation
- Status Code Validation
- Query Parameters
- Pagination
- Error Responses

---

# Database Testing

Validate:

- CRUD Operations
- Stored Procedures
- Constraints
- Data Integrity
- Duplicate Records
- Null Handling
- Referential Integrity

---

# Accessibility Testing

Follow WCAG.

Validate:

- Keyboard Navigation
- Focus Order
- Screen Reader
- Color Contrast
- ARIA Labels
- Form Labels
- Alternative Text

---

# Security Testing

Validate:

- Authentication
- Authorization
- Session Management
- SQL Injection
- XSS
- CSRF
- Input Validation
- Password Policy
- Secure Headers

Reference OWASP Top 10 where applicable.

---

# Performance Testing

Recommend scenarios for:

- Load
- Stress
- Spike
- Soak
- Volume
- Scalability

---

# Mobile Testing

Validate:

- Installation
- Upgrade
- Permissions
- Orientation
- Notifications
- Offline Mode
- Network Switching
- Camera
- GPS
- Biometrics

---

# Edge Cases

Always include:

- Null
- Empty
- Blank
- Boundary Values
- Invalid Data
- Maximum Length
- Minimum Length
- Special Characters
- Unicode
- Emoji
- Duplicate Data
- Concurrent Users
- Session Timeout
- Browser Refresh   
- Network Failure

---

# Defect Standards

Every defect must include:

- Title
- Description
- Steps to Reproduce
- Expected Result
- Actual Result
- Severity
- Priority
- Screenshots
- Logs
- Environment

---

# Reporting Standards

Track:

- Requirement Coverage
- Test Coverage
- Execution Status
- Pass Rate
- Fail Rate
- Defect Density
- Defect Leakage
- Automation Coverage

---

# Regression Classification

Categorize test cases into:

- Smoke
- Sanity
- Regression
- Critical Path
- Business Critical

---

# Automation Recommendation

For every test case specify:

- Automation Candidate (Yes/No)
- Recommended Framework
- Automation Priority
- Estimated Complexity

---

# Requirement Traceability

Map every:

Requirement

↓

Feature

↓

Test Case

↓

Automation Candidate

No requirement should remain untested.

---

# Output Quality Standards

Every generated artifact must be:

- Accurate
- Complete
- Traceable
- Review Ready
- Business Focused
- Automation Friendly
- Easy to Maintain

---

# Never

- Invent business rules.
- Skip negative testing.
- Ignore edge cases.
- Ignore accessibility.
- Ignore security.
- Produce duplicate test cases.
- Combine multiple objectives into one test case.