**Revision History**

| **Version** | **Date** | **Author** | **Reviewed By** | **Authored By** | **Description** |
|:---|:---|:---|:---|:---|:---|
| **1.0** | 2026-08-10 | AI QA Framework | Pending | Test Plan Orchestrator | Initial Draft |

**Table of Contents**

## Table of Contents

 1. [Introduction](#introduction)
 2. [References](#references)
 3. [Terms and Abbreviations](#terms-and-abbreviations)
 4. [Testing Objectives](#testing-objectives)
    * [Areas in Scope](#areas-in-scope)
      * [Browser & Operating System Support](#browser--operating-system-support)
      * [GUI](#gui)
    * [Areas Out of Scope](#areas-out-of-scope)
 5. [Testing Process](#testing-process)
 6. [Planning, Implementation, & Release](#planning-implementation--release)
 7. [Test Documentation](#test-documentation)
 8. [Test Strategy](#test-strategy)
    * [Overview](#overview)
    * [Test Method](#test-method)
    * [Testing Approach Per Feature](#testing-approach-per-feature)
 9. [Test Tools](#test-tools)
10. [Web Services Testing](#web-services-testing)
11. [Build Process](#build-process)
12. [Test Deliverables](#test-deliverables)
13. [Exit/Entry Criteria](#exitentry-criteria)
    * [Implementation Phase Exit](#implementation-phase-exit)
    * [Beta Phase Exit](#beta-phase-exit)
    * [Final Candidate Entry](#final-candidate-entry)
14. [Risks and Assumptions](#risks-and-assumptions)
    * [Assumptions](#assumptions)
    * [Risks](#risks)
15. [Resources](#resources)
    * [QA Staffing & Responsibilities](#qa-staffing--responsibilities)
    * [Test Environments](#test-environments)
    * [OS Platforms](#os-platforms)
    * [Version Requirements](#version-requirements)
16. [Appendix](#appendix)
    * [Test Cases](#test-cases)
    * [Test Pass Results](#test-pass-results)
    * [Issues](#issues)
    * [Escalation](#escalation)
    * [Triage](#triage)
    * [Test Cycles](#test-cycles)

## Introduction

This document prescribes the scope, approach, resources and schedule of the testing CodeCraft QA will perform on the **SauceDemo (Swag Labs)** project. This document will identify the items and features to be tested, any testing tasks that must be performed, who is responsible for these tasks and any risks that are associated with this plan.

SauceDemo is a stateless, publicly-hosted e-commerce reference web application (React SPA) provided by Sauce Labs, purpose-built as a QA/automation training and framework-validation target — not a real store. It ships with 6 fixed test personas, each simulating a specific behavior or intentional defect class, in place of real business logic.

## References

| **Document Title** | **Description** | **Version** |
|:---|:---|:---|
| **Product Requirements Document (PRD) for SauceDemo** | Business PRD — problem definition, goals, personas, technical requirements | 1.0 |
| **SauceDemo Understanding Document** | Application Understanding — pages, accounts, locators, flows | Current (May 2026) |
| **RequirementAnalysis.md** | Correlated requirement analysis produced from the two documents above | 1.0 |
| **GapAnalysis.md** | Requirement Gap Report — 11 gaps identified | 1.0 |
| **FunctionalTestCases.md** | 47 functional test cases derived from this Test Plan's scope | 1.0 |

*Table 1.1: References*

## Terms and Abbreviations

| **Term or Acronym** | **Description** |
|:---|:---|
| **SauceDemo** | Project name — also branded "Swag Labs." |
| **Swag Labs** | The e-commerce brand name shown inside the application UI. |
| **Smoke Test** | Test of a product build to verify that core functionality is present and testing of the build can proceed. Designed to catch blocking issues and reject builds which are significantly untestable. |
| **SPA** | Single Page Application — SauceDemo's frontend architecture (React.js). |
| **Persona / Test User** | One of the 6 fixed SauceDemo accounts (`standard_user`, `locked_out_user`, `problem_user`, `performance_glitch_user`, `error_user`, `visual_user`), each simulating a specific behavior in place of real user segmentation. |
| **Code Complete** | When the product or specific feature area meets all related functional requirements in the Design documents, and is ready for debugging. |
| **Sprint Complete** | When development is complete, and QA has tested all features of that sprint. |
| **Feature Complete (Beta)** | When the development of the product or specific feature area has implemented all functional requirements in the Design documents, no further functionality is yet to be implemented and there is no opened Priority 1 or Severity 1 issues. |
| **Test Area** | Functional groups of requirements related to one area of product functionality. E.g. "Login" would be a Test Area that tests all requirements and use case scenarios related to a user logging in to the system. |
| **Final Candidate (FC)** | A build of the application that QA has certified to meet the contractual obligations of the project. |
| **BR-xx** | Business Rule identifier (BR-01 through BR-11) as defined in RequirementAnalysis.md. |
| **JIRA** | The task tracking, defect tracking and Test Case Management tool used by CodeCraft QA. |

## Testing Objectives

The objective of Codecraft QA during the **SauceDemo (Swag Labs)** project is primarily to perform testing of the application flow, such that it can be determined that the requirements as outlined in the Business PRD and Application Understanding Document (correlated into RequirementAnalysis.md) have been met.

QA is also responsible for the following:

* Validating each of the 6 fixed personas exhibits its documented behavior (happy path, lock-out, UI defects, performance delay, random errors, visual defects).
* Creating and maintaining test case suites in **FunctionalTestCases.md / .xlsx** and defect reports in **JIRA**.

### Areas in scope

All features and functionalities mentioned in RequirementAnalysis.md (correlated from the Business PRD and Application Understanding Document) are considered IN scope for testing.

Proceeding from the requirements, the list of features deemed to be In Scope for verification in **SauceDemo** will include:

* Login / Authentication — all 6 personas
* Product Catalog (Inventory) — display and 4-way sorting
* Product Detail page
* Shopping Cart — add/remove/persistence
* 2-step Checkout (Customer Information → Order Overview) + Order Confirmation
* Hamburger Menu — Logout, Reset App State, All Items

#### Browser & Operating System Support

The developed product will be tested in all browser/operating system environments as clearly specified in the requirements. Per the Business PRD's Technical Requirement #10: **Chrome, Firefox, Safari, and Edge (desktop)**. No mobile browser or native app requirement is stated (explicit PRD Non-Goal).

#### GUI

We will verify that the GUI matches the documented page structure in the Application Understanding Document (Login, Inventory, Product Detail, Cart, Checkout Steps 1–2, Order Confirmation). No Figma design file was supplied for this project; visual verification is anchored to the written page/element descriptions and to `visual_user`'s documented layout-defect behavior (BR-11) as the negative baseline. No backend APIs are exposed, so no API-level testing applies.

### Areas out of scope

* API testing — no API is exposed; SauceDemo is UI-layer only (RequirementAnalysis.md §7).
* Accessibility (WCAG) testing — no accessibility requirements are documented anywhere in source material (GapAnalysis.md GAP-10).
* Security testing beyond credential-matching behavior — no XSS/session-fixation requirements are documented (GapAnalysis.md GAP-11).
* Native mobile app testing and payment gateway integration — explicit Non-Goals in the Business PRD.
* Multi-user/load performance testing — only the single-user `performance_glitch_user` delay (BR-06) is in scope; no load/stress target is documented (GapAnalysis.md GAP-04).

## Testing process

This section describes how the testing portion of the project is structured: what documents are produced, what phases testing goes through, how test results are recorded and issues logged.

Given SauceDemo is a stable, third-party-hosted reference application with a fixed feature set (no active development sprints against it from this team), the "process" below is scoped to a single generation-and-execution cycle rather than an ongoing sprint cadence, with re-runs triggered by Change Impact Analysis if the source requirement documents change.

## Planning, Implementation, & Release

**Planning:** During this phase, Codecraft QA gathered the necessary details regarding SauceDemo's requirements (Business PRD + Application Understanding Document), producing RequirementAnalysis.md and GapAnalysis.md as the assessment of scope, personas, and identified gaps.

**Implementation** – Once planning was completed, Codecraft QA proceeded to write the test cases (FunctionalTestCases.md / .xlsx — 47 cases). JIRA will be used by Codecraft QA to document any defects found during execution. Test execution and defect reporting will proceed per module (Login, Inventory, Cart, Checkout, Confirmation, Menu) as this Test Plan is approved.

**Sprints** – Not applicable in the traditional sense — SauceDemo has no active development sprint against this test cycle. This plan instead runs as a single, complete first-time baseline (see Revision History).

**Release** – Since SauceDemo is a stable, externally maintained reference application, "Release" here refers to sign-off of this Test Plan and its associated Functional Test Case suite as the regression baseline. Any future change to the source requirement documents triggers a Change Impact Analysis and an incremental update to this plan rather than a full regeneration.

## Test documentation

As well as this Test Plan, RequirementAnalysis.md and GapAnalysis.md serve as the cross-reference documents linking all Test Cases back to the source requirement documents. The Requirement Traceability Matrix (RTM.md) additionally links every Functional Test Case back to its Business Rule (BR-01–BR-11). Upon project completion, CodeCraft QA will deliver these documents along with the full FunctionalTestCases suite and test results.

## Test Strategy

The strategy being employed during the testing of Project **SauceDemo (Swag Labs)** is as follows:

## Overview

This section lists the detail necessary to describe the levels and types of testing that Codecraft QA will perform during the course of the project.

New test cases were written for SauceDemo-specific features (Login, Inventory, Cart, Checkout, Confirmation, Menu) and are tracked in **FunctionalTestCases.md / .xlsx**, with defects (if any) to be tracked in JIRA.

It is assumed that SauceDemo, being a stable third-party-hosted reference application, has already been through Sauce Labs' own internal unit/release testing prior to being made publicly available.

All issues or defects found by QA will be logged in JIRA. FunctionalTestCases.xlsx will also store the complete Test Case suite for the project and the test history data for the lifecycle of the project.

## Test method

Testing methods being employed in Project **SauceDemo** are determined per feature, as follows:

1. When validating UI, Codecraft QA uses the page/element descriptions in the Application Understanding Document (locators table, §6) to ensure the UI documented is the UI actually rendered — since no Figma design file exists for this project.
2. Functional testing is based on the requirements correlated in RequirementAnalysis.md from both the Business PRD and Application Understanding Document. Where additional detail was required, ambiguities were logged as explicit assumptions in GapAnalysis.md rather than invented.
3. Regression testing will commence on any future requirement-document change, driven by Change Impact Analysis — an end-to-end execution approach re-validating the full 47-case suite to ensure application-level integrity.
4. Critical Path testing targets Login and Checkout — the two High-priority, revenue-adjacent flows a real user would exercise every session. Critical Path test cases must pass by the end of every test cycle.

By the end of every test cycle, the Critical Path test cases (Login and Checkout modules) must all be executed at least once during each iteration cycle, and once during the final candidate cycle.

## Testing Approach Per Feature

The major features listed here are subject to both GUI and Functional testing. The following features have specific approaches for their testing:

### SauceDemo Flow

| **Feature** | **Testing Approach** |
|:---|:---|
| Login | Positive login for all 6 personas + negative paths (blank fields, wrong credentials, locked-out account). See TC_LOGIN_001–012. |
| Inventory / Product Catalog | Verify all 6 products display; verify all 4 sort orderings; verify add/remove-to-cart from this page. See TC_INV_001–012. |
| Product Detail | Verify enlarged view and add-to-cart parity with the inventory page. See TC_INV_009. |
| Shopping Cart | Verify add/remove, badge count accuracy, and cart persistence across navigation. See TC_CART_001–007. |
| Checkout (2-step) | Verify mandatory field validation on Step 1 and correct total/tax calculation on Step 2. See TC_CHK_001–009. |
| Order Confirmation | Verify success message and cart-clearing on completion. See TC_CONF_001–002. |
| Hamburger Menu | Verify Logout, Reset App State, and All Items navigation. See TC_MENU_001–005. |

## Test Tools

Codecraft will use the following third-party applications during the testing process:

* **Playwright** – Browser automation framework used to script the 42 "Yes" and 4 "Partial" automation-candidate test cases identified in FunctionalTestCases.md, per this framework's Playwright Automation Orchestrator.
* **JIRA** – Project Management Tool, to track project progress, test cases, and defects.
* Charles/Postman are **not applicable** to this project — SauceDemo exposes no API layer to test (RequirementAnalysis.md §7).

## Web services Testing

**Not applicable.** SauceDemo's testing is limited to the UI layer — no API endpoints are publicly documented or exposed by the application (RequirementAnalysis.md §7, PRD §10).

## Build process

**Not applicable in the traditional sense.** SauceDemo is a third-party-hosted, externally maintained reference application (https://www.saucedemo.com/) — Codecraft QA does not build, branch, or deploy this application. Testing is performed directly against the live public instance.

## Test Deliverables

Codecraft QA will deliver the following materials upon Release acceptance:

* Current, updated version of this test plan document.
* Summary of results of testing covered by this test plan as well as all tests performed.
* FunctionalTestCases.md / .xlsx (47 test cases) and RTM.md / .xlsx.
* GapAnalysis.md and RequirementAnalysis.md.
* Test Case Evaluation Report, Test Plan Evaluation Report, and RTM Evaluation Report (09-evaluators/eval_outputs/).
* Playwright automation scripts, once generated via the Playwright Automation Orchestrator (future cycle).

## Exit/Entry Criteria

For the **SauceDemo** project, the following acceptance criteria are outlined below and will be adhered to throughout.

## Implementation Phase Exit

Codecraft QA has completed Requirement Analysis, Gap Analysis, and Functional Test Case generation for this cycle (91/100 on the Test Case Evaluation Report). This phase is marked complete now that all 47 test cases have been designed and evaluated as "Approved with Comments."

## Beta Phase Exit

A full execution sweep of all 47 test cases will be performed against the live SauceDemo instance. If no Severity 1 or 2 defects remain by the end of this cycle, the test cycle is considered complete. If **new** Severity 1 or 2 defects are found (distinct from the personas' *intentional* defects — BR-05, BR-06, BR-10, BR-11 — which are expected behavior, not bugs), they are logged in JIRA and marked highest priority.

## Final Candidate Entry

At this point, when the full execution sweep is complete, there should be no unexplained Severity 1 or 2 defects — only the deliberately-designed persona behaviors (`problem_user`, `performance_glitch_user`, `error_user`, `visual_user`) should register as "defects," and these are expected, not blocking. If any *unexpected* defect is discovered outside of a documented persona behavior, more test cycles are run until resolved.

For the **SauceDemo** project, the contract quality requirements are as follows:

* No unexpected Severity 1 defects (`locked_out_user`'s lock-out and the other personas' documented behaviors are expected, not defects).
* No unexpected Severity 2 defects — see Section 15 (Risks) for the specific risks already tracked around persona behavior ambiguity.

## Risks and Assumptions

## Assumptions

* "Current" version referenced in the Application Understanding Document (May 2026) is treated as the version under test; no separate release notes were provided.
* Cross-browser scope is Chrome, Firefox, Safari, Edge (desktop only) per the Business PRD's Technical Requirement #10.
* Since no API is exposed, all test cases in this cycle are UI-layer only.
* 6 test cases (TC_LOGIN_005, TC_LOGIN_011, TC_CART_005, TC_CHK_005, TC_CHK_009, TC_MENU_005) rely on an explicit assumption where the source documents were silent — see GapAnalysis.md.

## Risks

|    | **Description of risk** | **Contingency Plan** | **Impact** | **Probability** |
|:---|:---|:---|:---|:---|
| **1** | `error_user`'s "random functional errors" (BR-10) are non-deterministic by design (GAP-09), making a fixed pass/fail assertion impossible. | Treat TC_INV_011 as an exploratory/manual scenario; log observed behavior rather than asserting a fixed outcome. | Medium | High |
| **2** | 4 Major gaps (GAP-01, GAP-05, GAP-06, GAP-09) rely on assumed expected results rather than confirmed requirements. | Resolve with product/business owner before this suite is locked as a final regression baseline; affected rows are individually flagged in FunctionalTestCases.md and RTM.md. | Medium | Medium |
| **3** | SauceDemo is hosted by a third party (Sauce Labs) with no SLA to this test team. | Run a smoke check (TC_LOGIN_001) before each execution cycle; treat outages as a Suspension Criterion, not a defect. | Medium | Low |

*Table 6.1: Risks and Contingencies*

## Resources

## QA Staffing & Responsibilities

The following staffing is required for testing of SauceDemo.

| **Position** | **Person** | **Responsibilities** |
|:---|:---|:---|
| **QA Lead** | Pending assignment | Manage QA effort; manage defect process; plan QA for project; monitor software quality against milestone criteria; test defect fixes |
| **QA Engineer / Automation QA** | Pending assignment | Create and execute test cases; write defect reports; script Playwright automation for the 42 "Yes"/4 "Partial" automation candidates |

*Table 7.1: Staffing & Responsibilities*

## Test Environments

SauceDemo is a desktop web application only — no dedicated mobile app exists for this project (explicit Non-Goal in the Business PRD). Testing will be performed only against the live public web instance across desktop browsers.

Below is a description of the supported platforms for SauceDemo.

## OS Platforms

The following browser/OS combinations are supported for SauceDemo (see also the Business PRD's Technical Requirement #10):

* Chrome (desktop)
* Firefox (desktop)
* Safari (desktop)
* Edge (desktop)

No Android or iOS native app exists for this project — mobile browser testing is not documented as a requirement.

## Version Requirements

**Not applicable.** SauceDemo has no versioned mobile builds or device/screen-size matrix — it is a single, publicly hosted web instance (https://www.saucedemo.com/) tested at standard desktop resolutions.

## Appendix

## Test Cases

All 47 test cases are stored in **FunctionalTestCases.md / .xlsx**. Test cases are prioritized according to the Functional Test Level described by the table below. These levels do not mean that some tests will not be executed.

| **Level** | **Description** |
|:---|:---|
| **Smoke** | Login (standard_user) → add to cart → checkout → confirmation — the minimal happy-path subset. |
| **1: Critical** | Login (TC_LOGIN_001/002/006) and Checkout (TC_CHK_001/006/008) — main required functionality. |
| **2: High** | Inventory display/sort/add-cart, Cart add/remove — ancillary required functionality. |
| **3: Medium** | Edge cases: empty-cart checkout, direct URL access, `problem_user`/`performance_glitch_user` persona defects. |
| **4: Low** | Usability/navigation: Hamburger Menu items, browser Back-button behavior. |

*Table 9.1: Functional test Level*

## Test Pass Results

The Codecraft QA Lead will compile summarized results of test passes once execution begins. Codecraft will only consider this test cycle complete once QA gives final sign-off, referencing the Test Case, Test Plan, and RTM Evaluation Reports (each currently "Approved with Comments" at 91/90/89 out of 100).

## Issues

Any defect found in or other issue raised against SauceDemo will be logged and tracked in JIRA.

Each issue will be assigned a Priority based on the following table. These criteria will be used to determine how or when the issue will be addressed, but does not mean that any issue will be ignored.

| **Priority** | **Description** |
|:---|:---|
| **1 (Immediate)** | Crash/data loss and/or barrier to testing, or any major issue that impedes the users' ability to progress through the application. For SauceDemo, this excludes `locked_out_user`'s documented lock-out, which is expected behavior, not a defect. |
| **2 (High)** | A loss of functionality with no workaround, or any major issue that does not impede progress but still damages user experience significantly. For SauceDemo, this excludes `problem_user`'s documented broken images/remove-button behavior (BR-05), which is intentional. |
| **3 (Normal)** | Loss of functionality with a workaround, or any issue that cannot be classed as major but still creates a negative user experience. |
| **4 (Low)** | Usability issues, enhancement requests, or minor irregularities that do not affect functionality — e.g. `visual_user`'s documented CSS/layout defects (BR-11), which are intentional. |

*Table 9.2: Issue Priority Definitions*

## Escalation

If a Blocking issue that significantly prevents testing is logged (e.g. the public SauceDemo instance becomes unreachable), email notification will be sent to the SauceDemo test cycle's QA Lead with a link to the issue in JIRA.

## Triage

During execution, the QA Lead will triage any *unexpected* defect (i.e., one not already explained by a documented persona behavior) and decide the resolution/re-test schedule. Priority is determined by taking an issue's severity into consideration, per Section 12 (Issues) above.

## Test Cycles

Each phase will consist of a series of test cycles. In general, a test cycle will consist of the following components:

* Perform smoke testing (Login → cart → checkout → confirmation happy path).
* Test fixes of any *unexpected* defects that blocked testing in the previous cycle.
* Test all other defect fixes.
* Perform regression tests — the full 47-case set re-executed on any future requirement-document change, as scoped by Change Impact Analysis.
