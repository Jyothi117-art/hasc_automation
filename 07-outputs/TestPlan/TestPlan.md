# Test Plan – eNotify Emergency Notification System: Live Incident Reporting

**Revision History**

| **Version** | **Date** | **Author** | **Reviewed By** | **Authored By** | **Description** |
|:---|:---|:---|:---|:---|:---|
| **0.1** | 27-Sep-2026 | Gaurav Srivastava | *Pending* | CodeCraft QA (AI QA Framework) | Initial Draft |

## Table of Contents

 1. [Introduction](#introduction)
 2. [References](#references)
 3. [Terms and Abbreviations](#terms-and-abbreviations)
 4. [Testing Objectives](#testing-objectives)
    * [Areas in Scope](#areas-in-scope)
        * [Browser & Operating System Support](#browser-operating-system-support)
        * [GUI](#gui)
    * [Areas Out of Scope](#areas-out-of-scope)
 5. [Testing Process](#testing-process)
 6. [Planning, Implementation, & Release](#planning-implementation-release)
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
    * [Test Entry Criteria](#test-entry-criteria)
    * [Implementation Phase Exit](#implementation-phase-exit)
    * [Beta Phase Exit](#beta-phase-exit)
    * [Final Candidate Entry](#final-candidate-entry)
    * [Suspension & Resumption Criteria](#suspension-resumption-criteria)
14. [Risks and Assumptions](#risks-and-assumptions)
    * [Assumptions](#assumptions)
    * [Risks](#risks)
15. [Resources](#resources)
    * [QA Staffing & Responsibilities](#qa-staffing-responsibilities)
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
    * [Requirement Gaps, Conflicts & Open Questions](#requirement-gaps-conflicts-open-questions)

## Introduction

This document prescribes the scope, approach, resources and schedule of the testing CodeCraft QA will perform on the **eNotify Emergency Notification System – Live Incident Reporting** project. This document will identify the items and features to be tested, any testing tasks that must be performed, who is responsible for these tasks and any risks that are associated with this plan.

eNotify is an industrial incident reporting and emergency response platform. The Live Incident Reporting workflow lets plant operators and shift supervisors capture incident parameters and issue rapid, standardized emergency notifications to internal leadership, neighboring industrial facilities, Local Emergency Planning Committees (LEPCs), emergency responders (911, Coast Guard) and community stakeholders. The primary business goal is that an operator can **complete an incident report in under 90 seconds** and trigger automated multi-channel broadcasts based on severity, weather conditions and chemical release parameters.

Because this workflow dispatches real emergency alerts to external agencies and the public, a defect here is a **safety-critical failure**, not a cosmetic one. Testing is therefore risk-based, with the highest depth applied to severity classification, recipient calculation, alert content and the final dispatch confirmation.

## References

| **Document Title** | **Description** | **Version** |
|:---|:---|:---|
| **eNotify_Live_Incident_PRD_Template_Format.md** (01-docs/PRD) | Product Requirements Document – Live Incident Reporting feature. Primary requirement source. | Not stated |
| **ProjectContext_Report Incident Live Incident Flow.pdf** (01-docs/ProjectContext) | 12-screen UI design flow: Mode selection, Steps 1–4, Summary, Cancel modal. Used as the UI/design source. | Not stated (screens dated 18-Feb-2026) |
| **test_plan_template.pdf** (02-templates/Testplan_Template) | CodeCraft company Test Plan template (this document's structure). | 0.1 |
| **figma-links.md** (01-docs/Figma) | Figma index. Contains only a link to an unrelated project (CC-WEB_REVAMP HomePage); **not used** for this plan. | N/A |

*Table 1.1: References*

**Requirement ID convention used in this plan.** The PRD has no requirement IDs, so this plan assigns them for traceability. The prefix **LIR-** maps to the PRD section: LIR-1.x = What Happened, LIR-2.x = Timing/Description/Responsible Party, LIR-3.x = Impact, LIR-4.x = Notify, LIR-5.x = Cancellation Modal, LIR-NFR = the 90-second goal and broadcast behaviour from the PRD Overview.

## Terms and Abbreviations

| **Term or Acronym** | **Description** |
|:---|:---|
| **eNotify** | Project name. eNotify Emergency Notification System. |
| **LIR** | Live Incident Reporting – the 4-step reporting workflow under test. |
| **CAER** | Community Awareness & Emergency Response – the standardized alert message format previewed and dispatched by eNotify. |
| **LEPC** | Local Emergency Planning Committee – a response agency recipient group. |
| **EHS** | Extremely Hazardous Substance – badge shown against chemicals such as Benzene, Hydrogen Sulfide, Ammonia and Chlorine in the design. |
| **Downwind Distance** | Notification distance (0.5–5 mi or custom) calculated along the wind direction vector. |
| **Plant Boundary Radius** | 360° notification radius (1–5 mi) around the plant, independent of wind direction. |
| **Smoke Test** | Test of a product build to verify that core functionality is present and testing of the build can proceed. Designed to catch blocking issues and reject builds which are significantly untestable. |
| **Code Complete** | When the product or specific feature area meets all related functional requirements in the Design documents, and is ready for debugging. |
| **Sprint Complete** | When development is complete, and QA has tested all features of that sprint. |
| **Feature Complete (Beta)** | When the development of the product or specific feature area has implemented all functional requirements in the Design documents, no further functionality is yet to be implemented and there is no opened Priority 1 or Severity 1 issues. |
| **Test Area** | Functional groups of requirements related to one area of product functionality. E.g. “Impact” would be a Test Area that tests all requirements and use case scenarios related to weather, chemicals and protective action. |
| **Final Candidate (FC)** | A build of the application that QA has certified to meet the contractual obligations of the project. |
| **Notification Sandbox** | A non-production notification gateway and synthetic contact directory that captures outbound alerts without delivering them to real agencies or the public. |
| **JIRA** | The task tracking, defect tracking and Test Case Management tool used by CodeCraft QA |

## Testing Objectives

The objective of Codecraft QA during the **eNotify – Live Incident Reporting** project is primarily to perform testing of the application flow, such that it can be determined that the requirements as outlined in the PRD (and in the epics and stories in Jira, once available) have been met.

Specific quality objectives for this release:

* Verify that an operator can complete a valid Live Incident report through all four steps and dispatch it, and that the flow **can be completed in under 90 seconds** by a trained user (LIR-NFR).
* Verify that severity classification, protective action and distance selections drive the **correct recipient set**, with no missed recipients and no duplicates across overlapping zones (LIR-4.x).
* Verify that the CAER alert preview and the final dispatched message **exactly reflect** the data entered, with no malformed or placeholder values.
* Verify that no notification can be dispatched without the mandatory Legal Confirmation, and that cancellation never loses data without explicit confirmation.
* Surface requirement gaps and PRD-versus-design conflicts before development completes (see [Appendix – Requirement Gaps, Conflicts & Open Questions](#requirement-gaps-conflicts-open-questions)).

QA is also responsible for the following:

* Deployment of versions tested to UAT and Production environment
* Creating and maintaining test case suites and defect reports in **JIRA**

### Areas in Scope

All features and functionalities mentioned in the PRD for **eNotify – Live Incident Reporting** are considered IN scope for testing.

Proceeding from the requirements, the list of features deemed to be In Scope for verification in **eNotify** will include:

| **Test Area** | **Features in Scope** | **PRD Ref** |
|:---|:---|:---|
| Step 1 – What Happened | Incident Classification (Level 1/2/3), Incident Type multi-select incl. “Other” free text, Noticeable To The Community multi-select incl. “None” | LIR-1.1 – 1.3 |
| Step 2 – Timing, Description & Responsible Party | Incident Status (default Discovered), Date/Time defaults (24-hour), Incident Duration (default 30 days), Description (0–1000 char counter), Designated Contact Person, Reporter Data, Other Party Responsible conditional fields | LIR-2.1 – 2.7 |
| Step 3 – Impact | Weather station auto-fill with manual override (wind speed, 8-point direction), Chemical selection (No/Unknown/Known), chemical search, custom chemicals, Quantity/Unit/Release Medium, Protective Action incl. “Other” | LIR-3.1 – 3.3 |
| Step 4 – Notify | Downwind distance (0.5–5 mi + custom), Plant Boundary radius (1–5 mi), contact deduplication, real-time Recipients Breakdown, CAER alert preview | LIR-4.1 – 4.5 |
| Summary & Confirmation | Editable summary with inline Edit per step, mandatory Legal Confirmation, “Confirm & Send Notification” | LIR-4.6 – 4.8 |
| Cancellation Modal | Cancel at any step, warning modal, Continue Reporting / Yes, Cancel Report | LIR-5.1 – 5.3 |
| Wizard Navigation | Step progression, Next/Back, data retention across steps, mandatory-field gating of Next | Derived from LIR flow and design |
| Broadcast Trigger | Dispatch is triggered on confirmation, to the recipients shown, with the CAER content shown (verified via Notification Sandbox) | LIR-NFR |

#### Browser & Operating System Support

The developed product will be tested in all browser/operating system environments as clearly specified in the requirements. Epics/stories will need to clearly call out the expected outcome of the story and QA must verify that accordingly.

The PRD does **not** specify supported browsers or platforms. The design shows a desktop web layout. Until confirmed, testing will target the desktop browser matrix in [Version Requirements](#version-requirements) (see Open Question OQ-12).

#### GUI

We will verify that GUI matches the style guides and visual design document supplied by Codecraft Graphics team. For this release the visual reference is the **ProjectContext – Report Incident Live Incident Flow** design (no Figma file for eNotify has been provided). In case of backend APIs, detailed API level testing will be done once API documentation is supplied.

GUI verification will specifically cover: mandatory-field indicators (*), the 4-step progress indicator states, selected/unselected states of cards and chips, conditional field display, the live character counter, the Recipients Preview tiles, the CAER preview formatting and the Cancel modal.

### Areas Out of Scope

Only the stories accepted in the sprint will be considered for testing. In addition, per the PRD Exclusions, the following are **out of scope**:

* **Test / Training / Drill** incident mode (visible on the Select Incident Mode screen but not covered by the PRD).
* All other application modules visible in the navigation: Dashboard, Active Incidents, Map View, History, Notifications, Messages, Resources, User Management, Chemicals administration, CARE Templates, Message Groups, Facility Settings. These are touched only as far as the Live Incident flow depends on their data (e.g. the chemical list and facility staff list).
* Any step, widget, field, action, integration, notification or workflow not explicitly listed in the PRD. Where the design shows such an element (e.g. “Edit Template” on the CAER preview), it is logged as a conflict for clarification, not tested as a requirement.
* Delivery to real recipients. All dispatch testing is performed against the Notification Sandbox; end-to-end delivery to live agencies is out of scope for QA.
* Mobile phones and tablets, until supported platforms are confirmed.

## Testing Process

This section will describe how the testing portion of the project will be structured: what documents will be produced, what phases the testing will go through, how the test results will be recorded and issues logged.

## Planning, Implementation, & Release

**Planning:** During this phase, Codecraft QA is responsible for gathering the necessary details regarding the application requirements as well as any other details needed for the implementation phase. Details required during this phase include an assessment of the types of testing performed, the environment requirements, and necessary tools. For eNotify, planning also includes resolving the gaps and conflicts listed in the Appendix, and confirming the Notification Sandbox and weather-feed stub are available.

**Implementation** – Once planning is completed, Codecraft QA will proceed to setup the test environment, create the test data, and write the test cases. JIRA will be used by Codecraft QA to document all test cases and defects. Test execution and defect reporting will proceed per feature as they are considered code complete and become available from development. Regular test reports will be issued during this phase.

**Sprints** – Codecraft QA, will start testing as soon as development Sprint begins. At every Sprint end, QA will have verified all features of that sprint. Execute all test cases and report bugs found during that sprint.

**Release** – Once the application is declared *Feature Complete*, Codecraft QA will begin a full regression cycle, which executes the full test case suite. There may have multiple versions in each cycle, so that defects are verified as they are fixed, but the version that is sent to the customer must complete a full regression. This means all environments are tested.

## Test Documentation

As well as this Test Plan, a Test Requirements document will be created. It is the cross-reference document that will link all Test Cases back to the Design document(s). Upon project completion, CodeCraft QA will deliver these documents along with all test suites and test results.

For eNotify the Test Requirements document is the Requirement Traceability Matrix (RTM), which links every test case to its LIR requirement ID and to the corresponding design screen.

## Test Strategy

The strategy being employed during the testing of Project eNotify – Live Incident Reporting is as follows:

### Overview

This section will list out the detail necessary to describe the levels and types of testing that Codecraft QA will do during the course of the project.

New test cases will be written for **eNotify Live Incident Reporting** specific features. All test cases and defects will be tracked in **Codecraft’s** Issue Tracking system – **JIRA**.

It is assumed that before any code is submitted to the Git for **eNotify**, that it has been unit tested by the submitting developer.

All issues or defects found by QA will be logged in the QA defect tracking system, **JIRA**. **JIRA** will also store the complete Test Case suite for the project and the test history data for the lifecycle of the project.

**Test levels.** Unit testing is owned by Development. QA owns Integration (UI ↔ weather feed, chemical database, facility staff directory, recipient engine, notification gateway), System, and End-to-End testing, and supports User Acceptance Testing by plant operations stakeholders.

**Risk-based prioritisation.** Test depth follows business risk:

| **Risk Tier** | **Areas** | **Depth** |
|:---|:---|:---|
| **Critical** | Severity classification, recipient calculation and deduplication, CAER content accuracy, Legal Confirmation gating, dispatch trigger, cancellation data loss | Exhaustive: all combinations of severity × protective action × distances; boundary values; negative paths; included in every Smoke and Critical Path run |
| **High** | Weather auto-fill and override, chemical selection and custom entries, Responsible Party conditional validation, summary inline edit round-trip | Full functional + boundary + negative |
| **Medium** | Defaults (status, date, time, duration), character counter, Designated Contact dropdown, navigation | Functional + boundary |
| **Low** | Visual alignment, labels, helper text | GUI verification against design |

### Test Method

Testing methods being employed in Project **eNotify** are to be determined based on the features being tested.

1. When validating UI, Codecraft QA will use the designs provided by the Codecraft’s Graphics team to ensure that the UI designed/envisioned is the UI built and delivered.
2. Codecraft QA works alongside of the Development Team and when needed will make requests for order of features to enable the quickest possible turn-around of issues as they arise.
3. Functional testing will be based on the requirements provided in the PRD and the visual design document. Where there is any additional details required, Codecraft QA will work closely with the client to generate the necessary use cases or stories to ensure full functional coverage.
4. Regression testing will commence once the application is declared *Feature Complete*. At this point, an end-to-end execution approach will be adopted in order to ensure that the application integrity is maintained and bear out any possible risk areas.
5. Critical Path testing will target features and functionality that the user will see and use every day. Critical Path test cases must pass by the end of every test cycle. Thus, the Critical Path test cases must all be executed at least once during each iteration cycle, and once during the final candidate cycle. For eNotify the Critical Path is: create a Level 3, Level 2 and Level 1 report end-to-end → verify recipients and CAER → confirm and dispatch to the Notification Sandbox.
6. Boundary Value and Equivalence Partitioning will be applied to every bounded input: Description (0 / 1 / 999 / 1000 / 1001 characters), downwind distance (0.5 / 5 / custom below, at and above limits), plant radius (1 / 5), Incident Duration, wind speed and chemical quantity.
7. Decision-table testing will be used for rules that combine inputs: severity × protective action → recipient groups (LEPC / 911 auto-inclusion); Chemical toggle state → required chemical fields; “Other Party Responsible?” → required party and reporter fields.
8. Exploratory testing sessions (time-boxed) will target operator error under time pressure: rapid back/forward navigation, double-clicking Confirm & Send, browser refresh mid-report and session expiry.

### Testing Approach Per Feature

The major features listed here will be subject to both GUI and Functional testing. The following features will have specific approaches for their testing:

#### eNotify Live Incident Reporting Flow

| **Feature** | **Testing Approach** |
|:---|:---|
| **Incident Mode Selection (entry)** | Verify the Live Incident card’s “Start Report” opens Step 1 with the LIVE badge and a generated incident ID (e.g. `48201-2026-0142-1`). The Test/Training/Drill path is out of scope. |
| **Incident Classification (LIR-1.1)** | Verify exactly one level can be selected; the header badge updates (e.g. “LIVE – Level 3 Warning”); Next stays disabled until a level is chosen; the level carries through to CAER, the Summary and recipient calculation. |
| **Incident Type (LIR-1.2)** | Verify multi-select of all 8 types. Selecting “Other” shows a required “Please specify” field; deselecting hides it and clears or ignores its value; Next is blocked while “Other” is selected with empty text. |
| **Noticeable To The Community (LIR-1.3)** | Verify multi-select of all 9 options and the mandatory rule. Test the combination of “None” with other options; the expected behaviour is undefined and raised as a gap (GAP-03). |
| **Incident Status, Date, Time (LIR-2.1 – 2.3)** | Verify the default status is Discovered, date defaults to local plant date, and time defaults to local plant time in 24-hour format. Test manual edits, invalid times (e.g. 24:00, 13:60), and past/future dates per status once rules are defined (GAP-05). |
| **Incident Duration (LIR-2.4)** | Verify the default is 30. Test boundaries (0, 1, negative, non-numeric, very large) once the valid range is defined. Verify daily reminder emails pause for the set period (via sandbox mailbox). |
| **Description (LIR-2.5)** | Verify the live counter at 0, 1, 999 and 1000 characters; input beyond 1000 is blocked or rejected. Test special characters, multi-line text and emoji, and that the text renders unchanged in the CAER message. |
| **Designated Contact Person (LIR-2.6)** | Verify the dropdown lists facility staff for the current facility only, is mandatory, and shows the selection in the Summary. |
| **Reporter Data & Responsible Party (LIR-2.7)** | Verify Reporter Name/Phone auto-fill from the logged-in user and are editable. Checking “Other Party Responsible?” reveals Corporation, Plant, Address, City, State, ZIP and Reporter Name, Title, Phone, Cell, Email, all mandatory. Unchecking hides them. Validate phone, email and ZIP formats once defined. |
| **Weather Information (LIR-3.1)** | Using a weather-feed stub, verify auto-fill of wind speed (MPH) and direction with an “Updated at” timestamp. Verify manual override of both values, with exactly one of 8 directions selectable. Test feed unavailable, feed returns stale data, and invalid speed (negative, non-numeric, extreme). |
| **Chemical Released (LIR-3.2)** | Verify the No Chemicals / Unknown / Known Chemicals toggle is mandatory. For Known: search returns the 8 listed site chemicals with CAS numbers and EHS badges; multiple chemicals can be selected; each captures Quantity, Unit, and one or more Release Media (Air/Water/Land). Custom chemical: add, name, quantity, unit, medium, remove, add several. Verify switching the toggle away from Known clears or ignores chemical rows. |
| **Protective Action (LIR-3.3)** | Verify single selection among 4 options. “Other” requires custom text. The chosen action appears in CAER and drives recipient inclusion (decision table with severity). |
| **Downwind & Plant Boundary Distances (LIR-4.1, 4.2)** | Verify all preset chips (0.5–5 mi downwind; 1–5 mi radius) and custom downwind entry (min/max/decimals/non-numeric). Verify downwind direction is computed as the opposite of “Wind Out Of”, and that the helper text shows the correct bearing (the design currently displays “NaN°”, see CON-08). |
| **Contact Deduplication (LIR-4.3)** | Using a synthetic contact directory with entities deliberately placed in overlapping downwind and 360° zones, verify each unique contact is counted and notified once. |
| **Recipients Breakdown (LIR-4.4)** | Verify counts per category (Neighboring Facilities, Response Agencies, Internal Personnel, Other Organizations) recalculate in real time on every distance, direction or severity change; that the category counts sum to the Total; and that Notify-step totals equal Summary totals for identical inputs (see CON-06, CON-07). |
| **CAER Alert Preview (LIR-4.5)** | Verify the preview updates in real time and every field maps exactly to the input: severity, facility, date/time, every selected incident type, description, protective action, wind, and each chemical with quantity and unit. Verify no empty or placeholder artefacts (e.g. “- (): Unknown”, “SE°”, see CON-09). |
| **Summary & Final Confirmation (LIR-4.6 – 4.8)** | Verify every step’s data is shown. Each inline Edit returns to the correct step with data intact and comes back to the Summary. Confirm & Send is disabled until the Legal Confirmation checkbox is ticked. The confirmation text states the correct recipient count. A single click dispatches exactly once; a double-click must not duplicate. |
| **Cancellation Modal (LIR-5.1 – 5.3)** | Verify Cancel is available on every step (design shows it on Step 1 only, see CON-01). “Continue Reporting” returns to the same step with all data intact. “Yes, Cancel Report” discards data and dispatches nothing. Verify modal text, the close (X) control and the Esc key. |
| **Wizard Navigation** | Verify the stepper states (current, completed ✓, pending). Next is gated by mandatory fields per step. Back preserves data. Direct step jumping is either prevented or safe. Browser back/refresh/session-timeout behaviour is logged against GAP-10. |
| **Broadcast Trigger (LIR-NFR)** | Verify that on Confirm & Send the Notification Sandbox receives one message per unique recipient, with content identical to the Final CAER Message and routed per severity. Verify post-send confirmation and incident status. Channel-level checks depend on GAP-06. |

#### Non-Functional Testing Approach

| **Test Type** | **Testing Approach** |
|:---|:---|
| **Usability / Time-to-Report** | Timed task runs with trained operators on representative Level 1, 2 and 3 scenarios. Pass criterion: 90th percentile completion under 90 seconds, excluding time spent deciding on content (LIR-NFR). |
| **Performance** | Measure recipient recalculation latency after a distance or direction change, CAER preview refresh, and dispatch-to-sandbox time for large recipient sets. Run concurrent incident submissions from multiple facilities. Targets must be agreed (GAP-13). |
| **Security** | Role-based access to Live Incident reporting (GAP-01); authorization on the dispatch action (no dispatch by direct API call without an authenticated, authorized session); input sanitisation of Description, “Other” and custom fields (XSS and injection, which also matters because text is forwarded in alerts); audit trail of who confirmed and sent (GAP-11); session handling. OWASP Top 10 baseline scan. |
| **Accessibility** | WCAG 2.1 AA baseline (assumed, GAP-12): full keyboard operation of cards, chips, stepper and modal; focus trap in the Cancel modal; screen-reader labels for chip toggles and radio cards; required-field announcements; colour contrast of the dark theme, particularly status badges and disabled buttons. |
| **Compatibility** | Browser and resolution matrix in [Version Requirements](#version-requirements). |
| **Integration** | Weather station feed, site chemical database, facility staff directory, contact/geo directory and the notification gateway, each tested with stubs for success, timeout, error and empty-data responses. |

## Test Tools

Codecraft will use following third-party applications during the testing process:

* **Charles –** a web proxy ([HTTP Proxy](http://www.charlesproxy.com/documentation/additional/http-proxy/) / [HTTP Monitor](http://www.charlesproxy.com/documentation/additional/http-monitor/)) running on the tester computer. The web browser (or any other Internet application) is configured to access the Internet through Charles, and is then able to record and display data that is sent and received. Used to inspect and simulate weather-feed and recipient-calculation responses.
* **Postman** – Rest API Client
* **JIRA–** Project Management Tool, to track project progress, track test cases, bugs etc…
* **Notification Sandbox (e.g. Mailpit/MailHog for email, a mock SMS/voice gateway)** – captures outbound alerts so no real agency or community member is contacted during testing.
* **axe DevTools / WAVE and NVDA / VoiceOver** – accessibility checks.
* **Apache JMeter or k6** – performance and concurrency runs.
* **OWASP ZAP** – security baseline scanning.
* **Playwright (TypeScript)** – recommended for automating the Smoke and Critical Path suites (see Test Cases appendix).

## Web Services Testing

Codecraft QA’s **eNotify** testing will be limited to,

* Front end sends appropriate information or request to the eNotify backend.
* Verify the information that was sent by APIs, can be retrieved and information retrieved is correct.

For this release that covers: incident creation and step saves, weather data retrieval, chemical search, facility staff list, recipient calculation (counts and deduplication for given coordinates, direction and distances), CAER message generation, and the dispatch call.

**Constraint:** `01-docs/API Docs/sample-api-doc.md` and `01-docs/Architecture/sample-architecture-doc.md` are empty. API-level test design cannot start until API contracts (Swagger/OpenAPI) are provided (GAP-15).

## Build Process

<Codecraft Developers will commit all their code to a Branch in Git.

QA will push this branch to “test” branch, to test the new features.

Once the features have been tested and all bugs fixed, the code from “test” branch will be pushed to production.>

*To be confirmed with the eNotify development team. The branching model and environment promotion path have not been provided.*

## Test Deliverables

Codecraft QA will deliver the following materials upon Release acceptance:

* Current, updated version of this test plan document.
* Requirement Analysis and Requirement Gap Report.
* Requirement Traceability Matrix (LIR requirement → test case → design screen).
* Summary of results of testing covered by this test plan as well as all tests performed.
* All Object Code and files.
* Source code including Build Environment and any development tools written for this Product.
* All technical documentation and the final Product Specification.
* An export of all Test Cases developed and all Defects entered from **JIRA.**
* Automation scripts for the Smoke and Critical Path suites (if automation is approved).

## Exit/Entry Criteria

For the **eNotify – Live Incident Reporting** project, the following acceptance criteria are outlined below and will be adhered to throughout.

### Test Entry Criteria

Test execution on a build will begin only when:

* The PRD is approved and the conflicts marked **Blocking** in the Appendix are resolved.
* The build has been deployed to the QA environment and passes the Smoke suite.
* The **Notification Sandbox is in place and verified**, i.e. there is no route from the QA environment to real recipients.
* A weather-feed stub and a synthetic contact/geo directory are available.
* Test data (facility, staff, chemicals, contacts) has been loaded.

### Implementation Phase Exit

Codecraft QA will test features at every sprint and validate them. QA will verify and validate all bugs fixed from the previous sprint. This phase is marked as complete, once QA has verified all features of the project in each consecutive sprint.

### Beta Phase Exit

A full regression sweep will be performed during the Beta 1 cycle. If no Severity 1 or 2 defects remain by the end of the Beta 1 milestone, the build is released to customer and the Beta 1 cycle is considered complete. If **new** Severity 1 or 2 defects are reported then they are marked as highest priority for immediate resolution and the new build is released for testing as Beta 2. These standards are to be maintained for each subsequent beta release cycle.

### Final Candidate Entry

At this point, when regression testing is complete there should be no more than 10 open Severity 3 defects left in **JIRA** and no Severity 1 or 2 defects open. If this is the case then *Final Candidate* build can be declared (having met the contract quality requirements). If defects are discovered that keep the quality level from reaching *Final Candidate* standard (as defined by the contract with Customer) then more builds are made until enough defect fixes have been perform to Reach *Final Candidate* release quality.

For the **eNotify – Live Incident Reporting** project, the contract quality requirements are as follows:

* No known Severity 1 defects caused by Codecraft code
* No known Severity 2 defects caused by Codecraft code (Probability 2 or higher). Severity definitions can be found in the [Issues](#issues) section of this document.
* **Project-specific:** zero open defects of any severity in recipient calculation, deduplication, CAER content accuracy, Legal Confirmation gating or dispatch triggering, because these are safety-critical.
* 100% of Critical Path and Smoke test cases passed; 100% of LIR requirements covered by at least one executed test case.

### Suspension & Resumption Criteria

| **Suspend testing when** | **Resume when** |
|:---|:---|
| Any evidence that the QA environment can reach a real notification recipient | Sandbox isolation re-verified and signed off by DevOps and the QA Lead |
| Smoke suite fails on a new build (build rejected) | A new build passes the Smoke suite |
| QA environment, weather stub or contact directory is unavailable for more than 4 working hours | Dependency restored and a Smoke re-run passes |
| A Blocking defect prevents more than 30% of planned tests from running | Fix delivered and verified |

## Risks and Assumptions

### Assumptions

* Specific functional requirements are adequately defined so as to not hinder the Development and QA efforts. *(Currently not fully true; see the Appendix gap list.)*
* All builds delivered to QA will have been unit tested by Development and no Release build will be made for QA testing if unit tests are failing.
* eNotify Live Incident Reporting is a **desktop web application**, based on the design layout. Mobile and tablet support is not assumed.
* JIRA is the test case and defect repository, per the CodeCraft template default. Confirm if the client uses a different tool (e.g. TestLink).
* A Notification Sandbox and synthetic recipient data will be provided by the client or DevOps for all non-production environments.
* The eight chemicals named in the PRD are sample site-database content; the real database may contain more entries.
* Where the PRD and the design disagree, the **PRD is treated as authoritative** until the Product Owner decides otherwise. Every such case is logged as a conflict, not silently resolved.
* The facility shown in the design (ExxonMobil Baytown Complex, F/PS 48201) and the user John Martinez are illustrative design data, not test data.

### Risks

|    | **Description of risk** | **Contingency Plan** | **Impact** | **Probability** |
|:---|:---|:---|:---|:---|
| **1** | Schedule slippage due to changing requirements after app features have been developed | Changing requirements would require a Change Order process to be followed that would result in (among other things) an updated schedule timeline after input from all stakeholders. | Medium | Medium |
| **2** | Issues in JIRA being ‘stalled’ due to non-responsiveness by the issue assignee. | Issues blocking delivery of a sprint will be brought to the attention of the team at daily scrum meeting and expected to be responded to within 24 hours. | High | Medium |
| **3** | A test run sends a real emergency alert to 911, the Coast Guard, LEPCs, neighbouring plants or the public. | Mandatory Notification Sandbox, verified as a test entry criterion. Synthetic contact directory only; no production contact data in QA. Alert text in non-production prefixed “TEST”. Suspend testing immediately on any breach. | Critical | Medium |
| **4** | Recipient calculation (downwind vector, 360° radius, deduplication) is wrong, so real incidents miss recipients or over-notify. The design already shows inconsistent totals (CON-06, CON-07). | Decision-table and boundary testing with a geo-fixture where expected recipients are pre-computed independently. Zero-defect exit rule for this area. | Critical | High |
| **5** | CAER message content is malformed (placeholders, wrong units, missing incident types), sending confusing information to responders. The design already shows such artefacts (CON-09). | Field-by-field mapping tests between input, preview, Summary and the dispatched message. Automated comparison in the Critical Path suite. | High | High |
| **6** | Requirement gaps and PRD-versus-design conflicts (15 gaps, 13 conflicts logged) delay test design or lead to rework. | Review session with Product Owner and BA in the Planning phase; Blocking items must be closed before entry criteria are met. | High | High |
| **7** | Weather station feed outage or stale data leads to wrong wind direction and therefore wrong downwind recipients. | Stub-based testing of timeout, error and stale responses. Verify manual override is always possible. Raise GAP-07 for defined fallback behaviour. | High | Medium |
| **8** | No API or architecture documentation, so API and integration testing is limited to UI-driven checks. | Request Swagger/OpenAPI in Planning. Use Charles to reverse-engineer calls as an interim measure. | Medium | High |
| **9** | The 90-second completion goal has no defined measurement method, so it cannot be objectively passed or failed. | Agree the measurement protocol (users, scenarios, percentile) with the Product Owner before UAT. | Medium | Medium |
| **10** | Legal or regulatory exposure if the dispatch audit trail (who confirmed, when, what was sent) is incomplete. | Raise GAP-11. Include audit verification in security testing once defined. | High | Medium |

*Table 6.1: Risks and Contingencies*

## Resources

### QA Staffing & Responsibilities

The following staffing will be required for testing of eNotify – Live Incident Reporting.

| **Position** | **Person** | **Responsibilities** |
|:---|:---|:---|
| **QA Lead** | <Resource Name> | -   Manage QA effort<br>-   Manage defect process<br>-   Plan QA for project<br>-   Monitor software quality and evaluate against milestone criteria<br>-   Drive closure of requirement gaps and conflicts with Product Owner<br>-   Create test cases<br>-   Execute tests<br>-   Write defect reports<br>-   Test defect fixes |
| **QA Engineer** | <Resource Name> | -   Act as a knowledge resource within areas of expertise for the QA department.<br>-   Create test cases<br>-   Execute tests<br>-   Write defect reports<br>-   Test defect fixes<br>-   Create test environment |
| **Automation Engineer** | <Resource Name> | -   Automate Smoke and Critical Path suites<br>-   Build geo-fixture and CAER comparison checks<br>-   Integrate suites into CI |
| **Specialist support (part-time)** | <Resource Name> | -   Accessibility audit (WCAG 2.1 AA)<br>-   Security baseline (OWASP)<br>-   Performance and concurrency runs |

*Table 7.1: Staffing & Responsibilities*

Supporting roles outside QA: the **Product Owner / BA** resolves gaps and conflicts and accepts UAT; **Development** provides unit-tested builds and fixes; **DevOps** provides environments, the Notification Sandbox and deployment; the **Project Manager** owns schedule, escalation and the Change Order process.

### Test Environments

**eNotify** Live Incident Reporting is developed as a **desktop web application**. Hence the testing will be performed on desktop browsers only, pending confirmation (OQ-12).

Below is a description of the supported platforms for **eNotify.** **eNotify** may perform additional platform-specific testing, but any issues arising from this testing are deemed to be outside the scope of this project.

| **Environment** | **Purpose** | **Notification Routing** |
|:---|:---|:---|
| QA | Sprint testing, regression | Notification Sandbox only |
| UAT | Business acceptance by plant operations | Notification Sandbox only |
| Production | Post-release verification (read-only / smoke without dispatch) | Live – no QA dispatch permitted |

Environment URLs and credentials: *to be provided by DevOps.*

### OS Platforms

The following Operating Systems are supported for eNotify (see also [Browser & Operating System Support](#browser-operating-system-support)):

* Windows 10 / 11
* macOS (current and previous major version)

*Assumed from the desktop design; to be confirmed.*

### Version Requirements

Codecraft QA will test all eNotify Live Incident Reporting features on the following browsers (latest stable version and one prior):

* Google Chrome
* Microsoft Edge
* Mozilla Firefox
* Apple Safari (macOS)

Screen resolutions: 1920×1080 (primary, matches design), 1440×900 and 1366×768.

*Assumed; the PRD does not specify a browser or resolution matrix (OQ-12).*

## Appendix

### Test Cases

All test cases will be stored in **JIRA**. Test cases will be prioritized according to Functional Test Level as described by the table below. These levels do not mean that some tests will not be executed.

| **Level** | **Description** |
|:---|:---|
| **Smoke** | Subset of all tests used to determine if a build is suitable for testing |
| **1: Critical** | Tests main required functionality |
| **2: High** | Tests ancillary required functionality |
| **3: Medium** | Tests edge cases |
| **4: Low** | Tests usability requirements |

*Table 9.1: Functional test Level*

**Planned Smoke suite for eNotify:** open Live Incident mode → complete Step 1 (Level 3, one type, one observation) → Step 2 with defaults and a contact → Step 3 with auto-filled weather, one known chemical and a protective action → Step 4 with default distances and recipients shown → Summary, Legal Confirmation, Confirm & Send → sandbox receives the alert. Plus: Cancel → Yes, Cancel Report discards the report.

**Regression suite composition:** all Level 1 and Level 2 cases, the full severity × protective action decision table, all boundary cases for Description and distances, and all defects fixed in the release.

**Automation recommendation:** automate the Smoke suite, the Critical Path (Levels 1/2/3), the recipient decision table against the geo-fixture, and CAER field-mapping checks, all via Playwright (TypeScript) in CI on every build. Keep GUI look-and-feel, accessibility screen-reader checks and the 90-second usability runs manual.

### Test Pass Results

The **Codecraft QA Lead** will compile summarized results of test passes. Codecraft will only consider the product complete once QA gives final sign-off on the commercially ready state of the product and the number and quality of bug remaining meets contracted deliverable status.

Reported metrics: requirement coverage (LIR IDs covered / total), test execution progress, pass / fail / blocked %, defects by severity and test area, defect reopen rate, automation coverage of the Smoke and Critical Path suites, and the measured time-to-report.

### Issues

Any defect found in or other issue raised against **eNotify** will be logged and tracked in **JIRA.** (*see the JIRA project workflow configured for eNotify*)

Each issue will be assigned a Priority based on the following table. These criteria will be used to determine how or when the issue will be addressed, but does not mean that any issue will be ignored.

| **Priority** | **Description** |
|:---|:---|
| **1 (Immediate)** | **Crash/data loss and/or barrier to testing or any major issue that impedes the users’ ability to progress through the application** or greatly damages user experience/brand fidelity. For example: the application crashes when attempting to access an area. *For eNotify this includes any wrong, missing or duplicate recipient, any incorrect alert content, and any dispatch without Legal Confirmation.* |
| **2 (High)** | **A loss of functionality with no workaround** or any major issue that does not impede the users’ ability to progress through the application yet still damages user experience significantly. For example: the application frame rate drops for a brief period every time the user interacts with the device touch screen. |
| **3 (Normal)** | **Loss of functionality with workaround or any issue, which cannot be classed as major but still creates a negative user experience.** For example: there is an error in a non-high-traffic area of the app. |
| **4 (Low)** | Usability issues or any defect involving enhancements and design issues, or minor irregularities that do not affect the software’s functionality. |

*Table 9.2: Issue Priority Definitions*

### Escalation

If a Blocking issue that significantly prevents testing is logged, email notification will be sent to **eNotify** Project Manager, Lead Developer, and Lead QA with a link to the issue in **JIRA**. Likewise, as the product nears *Feature Complete* status, the logging of new Critical issues will be escalated to the project team. Any breach of Notification Sandbox isolation is escalated **immediately** to the Project Manager and DevOps, regardless of phase.

### Triage

During the Beta phase daily triage meetings with the **eNotify** Project Manager, Lead Developer, and Lead QA will be held during this phase. Together they will decide the resolution schedule of the issue. Typically the priority of issues entered into **JIRA** determines the order the issues are attended to; highest priority defects are tackled first. Priority is determined by taking an issue’s severity into consideration. High severity issues are considered high Priority, etc.

### Test Cycles

Each phase will consist of a series of test cycles. In general, a test cycle will consist of the following components:

* Perform smoke testing of representative subset of functionality.
* Test fixes of any defects that blocked testing in the previous cycles.
* Test all other defect fixes.
* Perform regression tests (the full set of tests will be executed as often as possible).

### Requirement Gaps, Conflicts & Open Questions

This section records what the PRD does not define and where the design disagrees with the PRD. Items marked **Blocking** must be resolved before the related test cases can be finalised.

#### PRD vs Design Conflicts

| **ID** | **Area** | **PRD says** | **Design shows** | **Blocking?** |
|:---|:---|:---|:---|:---|
| **CON-01** | Cancellation | Cancel is available at any step. | Cancel appears on Step 1 only; Steps 2–4 show only Back. | Yes |
| **CON-02** | Cancel modal text | “Cancel Incident Report? All entered information will be lost”. | “Are you sure you want to cancel this incident report? All entered information will be lost.” plus a close (X) control not listed in the PRD. | No |
| **CON-03** | Reporter Data | Reporter Name and Phone are auto-filled and editable in general. Name, Phone, Email, Title, Cell are required for third-party incidents. | Reporter Data fields appear only inside the “Other Party Responsible?” section. The Summary shows a separate “Reporting Corporation” block with no Edit button. | Yes |
| **CON-04** | Description counter | Real-time counter 0–1000. | One screen shows “0 characters”, another “0/1000 characters”. | No |
| **CON-05** | Extra actions | No additional actions are permitted (Exclusions). | Notify step CTA is “Verify & Send” (not in PRD). CAER preview and Final CAER Message have an “Edit Template” / “Edit” action (not in PRD). | Yes |
| **CON-06** | Recipients Breakdown | Four categories: Neighboring Facilities, Response Agencies, Internal Personnel, Other Organizations. | Preview shows only three categories plus Total, and 11 + 3 + 6 = 20 while Total shows 21. | Yes |
| **CON-07** | Recipient totals | Summary reflects the calculated recipients. | With the same distances (1 mi / 2 mi), the Notify step shows 21 total but the Summary shows 67. Summary group counts (8+12+3+16+12+2+4) sum to 57, not 67. Internal Personnel is missing from the Summary list. | Yes |
| **CON-08** | Downwind direction | Calculated using the wind direction vector. | Helper text reads “downwind from NaN°”. The Summary shows Wind Direction “NaN°” and Downwind Direction “NaN°”. | Yes |
| **CON-09** | CAER content | Formatted CAER alert text. | Shows “Wind: SE° @ 12 mph” (degree sign on a cardinal direction); an empty custom chemical renders as “- (): Unknown”; Benzene unit shows “Unknown” in CAER but “Pound(s)” in the Summary. | Yes |
| **CON-10** | Final CTA | “Confirm & Send Notification”. | Matches on Summary; an additional “Back to Edit” action exists (not in PRD). | No |
| **CON-11** | Incident Duration | Duration in days. | Field uses a calendar icon, suggesting a date picker. | No |
| **CON-12** | Step subtitle | – | The header subtitle reads “What happened” on all steps, including Timing, Impact and Notify. | No |
| **CON-13** | Figma source | Figma analysis expected when a link is available. | The only Figma link in 01-docs points to an unrelated project (CC-WEB_REVAMP HomePage). | No |

#### Requirement Gaps

| **ID** | **Missing definition** | **Why it matters for testing** |
|:---|:---|:---|
| **GAP-01** | User roles and permissions: who may create and dispatch a Live Incident (operators, shift supervisors, others?). | Cannot design authorization or negative role tests. |
| **GAP-02** | Which fields are mandatory. The PRD is silent; the design marks some (*), but not Description. | Cannot define Next-gating or negative tests. |
| **GAP-03** | Whether “None” in Noticeable To The Community is mutually exclusive with the other options. | Contradictory selections could reach the CAER alert. |
| **GAP-04** | Validation rules and ranges: wind speed, chemical quantity, custom downwind distance (min/max/decimals), Incident Duration range, phone/email/ZIP formats, State list, Unit list. | No expected results for boundary and negative tests. |
| **GAP-05** | Date/time rules per status: can Occurred/Discovered be in the future? Must Planned be in the future? Time-zone handling when user and plant zones differ. | Timing validation untestable. |
| **GAP-06** | Broadcast channels (SMS, email, voice, push?), delivery confirmation, retry and failure handling. | Dispatch verification is limited to the “message sent” level. |
| **GAP-07** | Behaviour when the weather feed is unavailable or stale. | Wrong wind data leads to wrong recipients; there is no expected result. |
| **GAP-08** | Rules that auto-include LEPCs and 911 “based on incident level and protective action” (quoted from the design). | The core recipient decision table cannot be written. |
| **GAP-09** | Deduplication key (same person, same phone/email, same organisation?). | Deduplication tests have no oracle. |
| **GAP-10** | Draft/autosave, browser refresh, session timeout and double-submit behaviour mid-report. | Data-loss and duplicate-alert risks are untested. |
| **GAP-11** | Audit trail of the Legal Confirmation and dispatch (who, when, content, recipient list). | Compliance and security verification is not possible. |
| **GAP-12** | Accessibility requirement level (WCAG version and level). | WCAG 2.1 AA is assumed. |
| **GAP-13** | System performance targets: recipient calculation latency, dispatch time, concurrent incidents. | Performance pass/fail criteria are undefined. |
| **GAP-14** | Post-send behaviour: confirmation screen, incident status, appearance in Active Incidents, daily reminder email recipients and content. | End state of the Critical Path is undefined. |
| **GAP-15** | API contracts and architecture documents (both files in 01-docs are empty). | API and integration testing is blocked. |

#### Open Questions

| **ID** | **Question** | **Owner** |
|:---|:---|:---|
| **OQ-01** | Should Cancel be available on Steps 2–4 (PRD) or only on Step 1 (design)? | Product Owner |
| **OQ-02** | Are “Verify & Send”, “Edit Template” and “Back to Edit” approved additions to scope? | Product Owner |
| **OQ-03** | Is the Summary total supposed to differ from the Notify-step total? What does each count include? | Product Owner / Dev Lead |
| **OQ-04** | What exactly must the CAER message contain and in what format, including how multiple incident types and chemicals are listed? | Product Owner |
| **OQ-05** | Which roles can dispatch a Live Incident, and is a second approver ever required? | Product Owner |
| **OQ-06** | What are the broadcast channels and delivery SLAs? | Product Owner / Architect |
| **OQ-07** | What happens when the weather feed fails? | Architect |
| **OQ-08** | What is the severity × protective action → recipient group mapping? | Product Owner |
| **OQ-09** | How is the 90-second goal to be measured for acceptance? | Product Owner |
| **OQ-10** | Can the Notification Sandbox and a synthetic contact directory be provided for QA and UAT? | DevOps |
| **OQ-11** | Is JIRA the test case repository for this project, or TestLink? | Project Manager |
| **OQ-12** | Which browsers, OS versions and devices are supported? Is mobile or tablet use required for field operators? | Product Owner |
| **OQ-13** | Can a Figma file for eNotify be shared (the current Figma link is for a different project)? | Design team |
