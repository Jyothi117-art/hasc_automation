# Test Coverage Report – eNotify Functional Test Cases

| Field | Value |
|---|---|
| Artifact evaluated | `07-outputs/TestCases/FunctionalTestCases.md` / `.xlsx` (155 test cases: 134 FUNCTIONAL, 21 GENERIC) |
| Mode | `FUNCTIONAL_AND_GENERIC` |
| Evaluated against | `03-standards/testcase-standards.md`, `03-standards/naming-conventions-standards.md`, `09-evaluators/eval_standards/evaluation-standards.md` |
| Cross-checked with | RequirementAnalysis.md v1.0, GapAnalysis.md v1.0, TestPlan.md v0.2; RTM not yet available |
| Evaluator | `09-evaluators/eval_agents/testcase-evaluator-agent.md` + `09-evaluators/eval_prompts/testcase-evaluator-prompt.md` |
| Date | 30-Sep-2026 |

**Counting method.** All counts were taken from the generated files, not from their summary tables: 155 test case rows, 155 unique IDs, in both the Markdown and the `Functional Test Cases` sheet. Coverage percentages use the formulas in `evaluation-standards.md`. Dimensions are equally weighted (no weights are defined). Approval bands: ≥ 90 Approved, 70–89 Approved with Comments, < 70 Rejected.

## 1. Overall Result

| Overall Quality Score | Grade | Approval Status | Pass Criteria |
|---|---|---|---|
| **86 / 100** | **B** | **Approved with Comments** | **Not met** – overall score < 90, negative coverage < 90%, workflow coverage < 95% |

Per `evaluation-standards.md`, additional test design is recommended before proceeding: see the 15 items in `MissingScenarios.md`.

## 2. Coverage Metrics

| Metric | Covered | Total | Coverage | Minimum | Result | Basis |
|---|---|---|---|---|---|---|
| Requirement Coverage | 34 | 34 | 100% | 100% | Pass | Every LIR ID (32 functional + 2 NFR) maps to >= 1 test case. |
| Business Rule Coverage | 23 | 23 | 100% | 95% | Pass | BR-01 to BR-23 each validated by at least one test case (BR-23 pending GAP-08). |
| Positive Coverage | 32 | 32 | 100% | 100% | Pass | Every functional requirement has a positive scenario. |
| Negative Coverage | 20 | 23 | 87% | 90% | Fail | Requirements with an invalid-input path: missing for LIR-2.7, LIR-4.2, LIR-4.3. |
| Boundary Coverage | 10 | 11 | 91% | 90% | Pass | Bounded requirements: no explicit boundary case for LIR-4.2 radius (1 and 5 mi only in a preset sweep). |
| Workflow Coverage | 6.5 | 7 | 93% | 95% | Fail | WF-01 to WF-06 covered; WF-07 exception flows partial (empty staff list, chemical search service failure missing). |
| Exception Coverage | 7 | 8 | 88% | – | - | Weather unavailable, no chemical match, zero recipients, dispatch failure, session timeout, refresh, duplicate submit covered; empty staff list missing. |
| Validation Coverage | 9 | 10 | 90% | – | - | Mandatory, length, numeric, negative, date format, leap day, email format, whitespace, single-select covered; max length of 'Other' / custom text fields missing (GAP-24). |
| Traceability | 155 | 155 | 100% | 100% | Pass | Every test case references >= 1 LIR ID; 8 navigation/session cases use a weak (workflow-level) mapping - see F-07. |

## 3. Score Breakdown by Dimension

| Dimension | Score | Evidence |
|---|---|---|
| Requirement Coverage | 95 | 34/34 requirements covered; critical requirements have multiple scenarios. NFR-1 has a single timed case. |
| Correctness | 85 | Expected results follow the PRD; badge text for Level 2 and Level 1 is extrapolated from the Level 3 design (F-05); 72 cases defer the oracle to an open gap. |
| Traceability | 88 | 100% linkage, but 8 navigation/session cases map to workflow-level IDs rather than a specific requirement (F-07). |
| Boundary & Negative Coverage | 85 | Strong BVA on description, time, distance, duration; negative 87% (below 90% minimum). |
| Naming Convention Compliance | 92 | IDs follow TC_<Module>_<Feature>_<Seq>; scenarios follow <Module> - <Feature> - <Scenario>. Priority shown as 'P1' rather than 'P1 - Critical' (F-09). |
| Structural Compliance | 78 | All mandatory fields present except Automation Priority, Suggested Framework and Complexity (F-02) and User Story / Epic ID columns (F-08). |
| Clarity & Testability | 72 | Steps are numbered and executable, but 72 of 155 (46%) cannot be passed/failed until clarifications close (F-01); 6 data-driven cases bundle several fields (F-04). |
| Duplication | 90 | No exact duplicates; 3 near-duplicate pairs (F-06). |
| **Overall** | **85.6** | Mean of 8 dimensions |

## 4. Test Design Techniques

| Technique | Present | Examples |
|---|---|---|
| Equivalence Partitioning | Yes | TC_WHAT_SEV_001–003, TC_IMPACT_PA_001 |
| Boundary Value Analysis | Yes | TC_TIME_DESC_003–005, TC_TIME_TIME_002–005, TC_NOTIFY_DW_003 |
| Decision Table | Yes | TC_NOTIFY_RCP_005 (severity × protective action), TC_NOTIFY_DEDUP_001 |
| State Transition | Yes | TC_WHAT_SEV_004, TC_SUM_LEGAL_002, TC_CANCEL_* |
| Error Guessing | Yes | TC_SUM_SEND_003, TC_GEN_FORM_027 |
| Use Case Testing | Yes | TC_E2E_* |
| Risk-Based Testing | Yes | P1 on recipient, CAER, legal and dispatch cases (57 P1) |

## 5. Findings

| ID | Severity | Description | Reference |
|---|---|---|---|
| F-01 | Major | 72 of 155 test cases (46%) are 'Pending clarification'; top blockers GAP-17 (7), GAP-10 (5), GAP-08 (4), GAP-05 (4), GAP-33 (4). | All; GapAnalysis Q-01 to Q-08 |
| F-02 | Major | Automation Priority, Suggested Framework and Estimated Complexity are not recorded; only Automation Candidate (Yes/Partial/No) is given. | testcase-standards 'Automation Standards'; TestCase.md 'Automation Recommendation' |
| F-03 | Major | Negative coverage 87% and workflow coverage 93% are below the 90% / 95% minimums (see Missing Scenarios MS-01 to MS-04). | evaluation-standards 'Pass Criteria' |
| F-04 | Minor | 6 data-driven cases validate several fields or options in one case: TC_TIME_PARTY_005, TC_TIME_PARTY_006, TC_IMPACT_CHEM_006, TC_IMPACT_PA_001, TC_CANCEL_MODAL_002, TC_GEN_FORM_004. TC_TIME_DUR_002 checks two values with different expectations. | testcase-standards 'Validate a single objective' |
| F-05 | Minor | Header badge text for Level 2 and Level 1 ('LIVE - Level 2 Watch', 'LIVE - Level 1 Courtesy Notification') is inferred; only the Level 3 badge appears in the design. | TC_WHAT_SEV_002, TC_WHAT_SEV_003; ProjectContext Step 1 |
| F-06 | Minor | Near-duplicates: TC_NOTIFY_RCP_004 vs TC_SUM_EDIT_003 (wind change updates recipients); TC_IMPACT_WX_004 vs TC_NOTIFY_DW_004 (downwind bearing); TC_GEN_FORM_034 vs TC_SUM_SEND_005 (send failure, different causes). | evaluation-standards 'Duplicate Detection' |
| F-07 | Minor | Navigation/session cases map to workflow-level requirements rather than a specific statement: TC_NAV_ENTRY_001, TC_NAV_REFRESH_001, TC_NAV_JUMP_001, TC_NAV_STEP_001, TC_NAV_BACK_001, TC_GEN_NAV_007, TC_GEN_NAV_008, TC_GEN_FORM_027. The PRD has no navigation requirements (GAP-04, GAP-05). | testcase-standards 'Traceability Standards' |
| F-08 | Observation | User Story ID and Epic ID columns are absent; no Jira source exists, so they would be N/A. | testcase-standards 'Mandatory Fields' |
| F-09 | Observation | Priority values use 'P1'-'P4' without the label ('P1 - Critical'). | naming-conventions 'Priority Naming' |
| F-10 | Observation | No role-based scenarios: no roles are documented (GAP-29, GAP-30). Correctly raised as CL-06 rather than invented. | testcase-standards 'Coverage Standards' |
| F-11 | Observation | Framework filename conflict: orchestrator names TestCoverageReport.md/.xlsx; evaluator agent/prompt name TestCaseEvaluationReport.md. This run follows the orchestrator. | Framework consistency |

**Totals:** 0 Critical, 3 Major, 4 Minor, 4 Observations (11 findings).

## 6. Duplicate / Redundant Test Cases

No exact duplicates. Near-duplicate pairs to review (keep both only if the entry path matters):

| Pair | Overlap |
|---|---|
| TC_NOTIFY_RCP_004 / TC_SUM_EDIT_003 | Wind change updates recipients (Back vs Summary Edit) |
| TC_IMPACT_WX_004 / TC_NOTIFY_DW_004 | Downwind bearing from wind direction |
| TC_GEN_FORM_034 / TC_SUM_SEND_005 | Send failure (network loss vs provider error) |

Generic cases not added because FUNCTIONAL coverage already exists: 15 (listed in the test case file's Generic Applicability section).

## 7. Risk Assessment of Uncovered Areas

| Area | Risk | Reason |
|---|---|---|
| Recipient routing, deduplication, downwind geometry | Critical | Cases exist but oracles are pending (GAP-08, GAP-09, GAP-10) |
| False deduplication (MS-03) | High | Not covered; could suppress alerts to real people |
| Legal Confirmation reset after edit (MS-11) | High | Not covered; risk of dispatch without re-confirmation |
| Recipient service failure (MS-06) | High | Not covered |
| Role-based access | High | Blocked: no roles documented |

## 8. Recommendations

1. Add the 15 scenarios in `MissingScenarios.md`, prioritising MS-01, MS-03, MS-06, MS-08 and MS-11.
2. Add Automation Priority, Suggested Framework (Playwright per the Test Plan) and Complexity columns (F-02).
3. Split the multi-field data-driven cases, or document them as parameterised single-objective cases (F-04).
4. Confirm Level 2 and Level 1 badge text with Design (F-05).
5. Close GAP-17, GAP-10, GAP-08 and GAP-05 first; they appear in 19 pending cases and would fully unblock 14 of them.
6. Re-run this evaluation after the RTM is generated.

