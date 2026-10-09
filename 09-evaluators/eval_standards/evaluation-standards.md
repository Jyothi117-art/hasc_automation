# Test Case Evaluator Standards

## Objective

Establish enterprise standards for evaluating AI-generated Functional Test Cases to ensure they are complete, accurate, traceable, standards-compliant, and production-ready before they are consumed by downstream framework components.

The Test Case Evaluator shall validate the quality and completeness of generated test cases. It shall not generate or modify test cases.

---

# Purpose

The evaluator shall verify:

- Requirement Coverage
- Business Rule Coverage
- Workflow Coverage
- Scenario Completeness
- Test Design Quality
- Traceability
- Test Case Quality
- Standards Compliance
- Automation Readiness

---

# Evaluation Inputs

The evaluator shall consume:

- RequirementAnalysis.md
- GapAnalysis.md
- TestPlan.md
- FunctionalTestCases.md
- TestCase.md (Template)
- testing-standards.md
- testcase-standards.md

---

# Evaluation Outputs

Generate:

- TestCoverageReport.md
- TestCoverageReport.xlsx
- MissingScenarios.md
- MissingScenarios.xlsx

---

# Evaluation Categories

The evaluator shall assess the following categories.

---

# 1. Requirement Coverage

Verify every approved requirement has at least one mapped functional test case.

Validation Rules

- Every Requirement ID shall be covered.
- No orphan requirements.
- No duplicate mappings.
- Critical requirements shall have multiple scenarios.

Output

- Requirement Coverage %

---

# 2. Business Rule Coverage

Verify every documented business rule has corresponding validation.

Examples

- Limits
- Validations
- Calculations
- Conditional logic
- Approval flows

Output

- Business Rule Coverage %

---

# 3. Positive Scenario Coverage

Verify positive workflows exist for every feature.

Examples

- Successful Login
- Successful Registration
- Successful Payment
- Successful Search

Output

- Positive Scenario Coverage %

---

# 4. Negative Scenario Coverage

Verify negative scenarios exist.

Examples

- Invalid Inputs
- Missing Inputs
- Duplicate Data
- Invalid Credentials
- Unauthorized Access
- Invalid Formats

Output

- Negative Scenario Coverage %

---

# 5. Boundary Coverage

Verify Boundary Value Analysis has been applied.

Examples

- Minimum values
- Maximum values
- Below minimum
- Above maximum
- Empty values
- Maximum length
- Minimum length

Output

- Boundary Coverage %

---

# 6. Alternate Flow Coverage

Verify alternate business flows.

Examples

- Cancel
- Retry
- Resend OTP
- Edit
- Skip
- Save Draft

Output

- Alternate Flow Coverage %

---

# 7. Exception Coverage

Verify exception handling.

Examples

- Network Failure
- Timeout
- Server Error
- Database Error
- Session Expiry

Output

- Exception Coverage %

---

# 8. Validation Coverage

Verify field validations.

Check:

- Mandatory Fields
- Length Validation
- Format Validation
- Character Validation
- Date Validation
- Numeric Validation

Output

- Validation Coverage %

---

# 9. Workflow Coverage

Ensure complete business workflow coverage.

Examples

Registration

↓

Login

↓

Dashboard

↓

Transaction

↓

Logout

Partial workflows shall be reported.

Output

- Workflow Coverage %

---

# 10. Decision Coverage

Verify decision logic.

Examples

IF

ELSE

Nested Conditions

Approval Decisions

Output

- Decision Coverage %

---

# 11. Error Handling Coverage

Verify system behaviour during failures.

Examples

- Invalid Request
- Server Failure
- Service Unavailable
- Timeout
- Retry Logic

Output

- Error Handling Coverage %

---

# 12. Test Design Techniques

Verify appropriate test design techniques have been applied.

Required Techniques

- Equivalence Partitioning
- Boundary Value Analysis
- Decision Table Testing
- State Transition Testing
- Error Guessing
- Use Case Testing
- Risk-Based Testing

Report missing techniques.

---

# 13. Traceability

Verify traceability between:

Requirement

↓

Test Plan

↓

Functional Test Cases

↓

RTM

Every test case shall map back to a requirement.

---

# 14. Test Case Quality

Verify every test case contains exactly the 16 standard columns (see `02-templates/TestCase.md`):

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

When the test case's Test Case Type is `GENERIC`, also verify the 3 conditional columns are present: Generic Test Case ID, Generic Test Case Source Worksheet, Generic Test Case Source Reference. A `FUNCTIONAL`/`UI`/`API`/`SECURITY`/`ACCESSIBILITY`/`PERFORMANCE` test case should NOT carry these 3 columns.

Reject incomplete test cases, and reject test cases carrying columns outside this standard set.

---

# 15. Naming Standards

Verify compliance with:

- testcase-standards.md
- naming-conventions-standards.md

---

# 16. Duplicate Detection

Detect:

- Duplicate Test Cases
- Duplicate Validations
- Duplicate Scenarios

Duplicates shall be reported.

---

# 17. Missing Scenario Detection

Identify missing:

- Functional Scenarios
- Validation Scenarios
- Boundary Scenarios
- Negative Scenarios
- Alternate Flows
- Exception Flows
- Business Rules

Generate a Missing Scenario Report.

---

# 18. Risk Assessment

Assign risk based on uncovered functionality.

Risk Levels

- Low
- Medium
- High
- Critical

---

# Coverage Calculation

Calculate the following metrics.

| Metric | Formula |
|---------|---------|
| Requirement Coverage | Covered Requirements / Total Requirements × 100 |
| Business Rule Coverage | Covered Business Rules / Total Business Rules × 100 |
| Positive Coverage | Positive Scenarios / Expected Positive Scenarios × 100 |
| Negative Coverage | Negative Scenarios / Expected Negative Scenarios × 100 |
| Boundary Coverage | Boundary Scenarios / Expected Boundary Scenarios × 100 |
| Workflow Coverage | Covered Workflows / Total Workflows × 100 |

---

# Overall Quality Score

Calculate an overall score.

| Score | Grade |
|---------|-------|
| 95–100 | A+ |
| 90–94 | A |
| 80–89 | B |
| 70–79 | C |
| Below 70 | Improvement Required |

---

# Evaluation Report

The report shall include:

- Overall Quality Score
- Overall Grade
- Requirement Coverage
- Business Rule Coverage
- Positive Coverage
- Negative Coverage
- Boundary Coverage
- Workflow Coverage
- Exception Coverage
- Validation Coverage
- Missing Scenarios
- Risks
- Recommendations

---

# Pass Criteria

Minimum acceptable values.

| Category | Minimum |
|-----------|---------|
| Requirement Coverage | 100% |
| Business Rule Coverage | 95% |
| Positive Coverage | 100% |
| Negative Coverage | 90% |
| Boundary Coverage | 90% |
| Workflow Coverage | 95% |
| Traceability | 100% |
| Overall Quality Score | 90% |

If any mandatory threshold is not met, the evaluator shall recommend additional test design before proceeding.

---

# Recommendations

The evaluator shall provide recommendations for:

- Missing Test Cases
- Missing Business Rules
- Missing Boundary Conditions
- Missing Negative Scenarios
- Missing Workflows
- Missing Validations
- Test Case Improvements

Recommendations shall be actionable.

---

# Compliance

The evaluator shall comply with:

- ISO/IEC/IEEE 29119
- ISTQB Test Design Best Practices
- Organizational QA Standards
- Framework Test Case Standards

---

# Output Quality Standards

Every evaluation report shall be:

- Accurate
- Objective
- Requirement Traceable
- Standards Compliant
- Actionable
- Review Ready
- Enterprise Grade
- Production Ready