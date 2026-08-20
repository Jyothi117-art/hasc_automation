# QA-AI-Framework

## Folder Overview

| Folder | Purpose |
|---|---|
| **01-docs** | Input Knowledge (BRD, PRD, API Docs, Figma, Screenshots, PDFs, Architecture, ReleaseNotes, Other Requirement Docs) |
| **02-templates** | Reusable output formats and templates for all test artifacts |
| **03-standards** | QA standards and coding guidelines |
| **04-prompts** | AI prompt definitions (what to think) |
| **05-agents** | Agent execution logic and workflows (what to do) |
| **06-integrations** | MCP Connectors and external system integrations |
| **07-outputs** | Generated test artifacts and deliverables |
| **08-ui** | Next.js-based web UI for interacting with the framework |
| **MasterQAOrchestrator** | Root-level orchestrator definitions (e.g., FunctionalTestCaseOrchestrator.md) that drive end-to-end agent execution for a given request type |

## Agent Structure
Every agent follows this exact structure:

- Purpose
- Responsibilities
- Execution Workflow
- MCP Usage
- Validation
- Error Handling
- Constraints
- Completion Criteria

## Master QA Orchestrator - Orchestration Hub
Orchestration is driven by files under **MasterQAOrchestrator/** at the repository root. Three orchestrators are currently defined:
- `MasterQAOrchestrator/FunctionalTestCaseOrchestrator.md` — drives Functional Test Case generation
- `MasterQAOrchestrator/TestPlanOrchestrator.md` — drives Test Plan generation
- `MasterQAOrchestrator/RTMOrchestrator.md` — drives Requirements Traceability Matrix (RTM) generation and maintenance

Each orchestrator file defines the exact execution sequence for its request type:
- Loads global instructions (CLAUDE.md)
- Validates required inputs under 01-docs
- **Change Detection Check** — checks whether outputs from a prior run already exist (`FunctionalTestCases.md` / `TestPlan.md`) and whether requirement documents have changed since. If nothing changed, reuses existing outputs as-is. If requirements changed, invokes `05-agents/change-impact-agent.md` + `04-prompts/change-impact-prompt.md` (using `02-templates/ImpactAnalysis.md`) to generate `ImpactAnalysis.md`, driving the rest of the run as an **incremental run**
- Runs Requirement Analysis (reusing `07-outputs/RequirementAnalysis.md` if it already exists and unchanged; on an incremental run, updates it with only the new/modified/deleted requirements from `ImpactAnalysis.md`)
- Runs Gap Analysis (reusing `07-outputs/GapAnalysis.md` if it already exists and unchanged; updated incrementally when `ImpactAnalysis.md` flags it)
- Loads the relevant templates and standards for the target artifact
- Executes the corresponding agent + prompt pair (e.g., functional-agent.md + functional-testcase-prompt.md, or the Test Plan equivalent). On an incremental run, the agent additionally consumes the existing output plus `ImpactAnalysis.md`'s impact section, and is instructed to add **only new/changed content** (new Functional Test Cases continue the existing ID sequence; the Test Plan updates only the impacted sections) rather than regenerating from scratch
- Saves outputs into `07-outputs/` — appending/updating in place on an incremental run instead of overwriting

The Test Plan Orchestrator reuses an `ImpactAnalysis.md` already produced by a same-cycle Functional Test Case Orchestrator run instead of re-invoking the change-impact agent a second time.

The **RTM Orchestrator** follows a stricter create-once / update-only rule:
- If `07-outputs/RequirementTraceabilityMatrix/RTM.md` does not exist yet, it is generated in full (first-time run).
- If it already exists, the orchestrator checks for requirement/test-artifact changes (reusing a same-cycle `ImpactAnalysis.md` if available, or running the change-impact agent otherwise). If nothing changed, the RTM is left untouched entirely.
- If something changed, only the rows tied to new/modified/deleted requirements or test cases are added, updated, or removed — the RTM is **never regenerated or renumbered from scratch**, and no other folder or file is modified without explicit user confirmation first.

Note: `04-prompts/master-prompt.md` exists as a prompt definition, but there is currently no `05-agents/master-agent.md` file in the repository — orchestration is implemented per-workflow under `MasterQAOrchestrator/` rather than through a single master agent file. Additional request types (Gap Analysis standalone, UI, API, Security, Accessibility) do not yet have a dedicated root orchestrator file.

Orchestrators currently defined and directly runnable:
- `MasterQAOrchestrator/FunctionalTestCaseOrchestrator.md` — drives Functional Test Case generation
- `MasterQAOrchestrator/TestPlanOrchestrator.md` — drives Test Plan generation
- `MasterQAOrchestrator/AutomationOrchestrator.md` — top-level tool router; determines whether the user wants **Playwright**, **Cypress**, or **Selenium** (explicit statement, or auto-detected from an existing `<target_path>` project) and delegates entirely to the matching orchestrator below
- `MasterQAOrchestrator/PlaywrightAutomationOrchestrator.md` — drives Playwright automation script generation (TypeScript + Cucumber, JavaScript + Cucumber, or Java + TestNG/Maven) from existing test cases
- `MasterQAOrchestrator/CypressAutomationOrchestrator.md` — drives Cypress automation script generation (plain JavaScript / ES Modules only) from existing test cases
- `MasterQAOrchestrator/SeleniumAutomationOrchestrator.md` — drives Selenium automation script generation (Java + Selenium WebDriver latest 4.x + TestNG + Maven, Page Object Model only) from existing test cases

All three automation orchestrators support two mutually exclusive modes: **(A) Generate New Framework** — full scaffold in `07-outputs/Automation/` — or **(B) Add To Existing Framework** — automate directly into a user-supplied `<target_path>` following that project's own detected conventions (via `05-agents/framework-detection-agent.md`). Playwright, Cypress, and Selenium artifacts are never mixed within the same generation run or target project.

Each automation orchestrator runs **after** the Functional Test Case Orchestrator and generates: framework scaffold (Mode A only), Page Objects, spec/test files, test data/fixtures, and a CI/CD pipeline (Mode A) — saved to `07-outputs/Automation/` (Mode A) or `<target_path>` (Mode B).

## Project Overview
QA-AI-Framework is an enterprise-grade quality assurance framework designed for AI-powered test case generation, requirement analysis, and comprehensive test planning. It provides a structured approach to correlating requirements from multiple sources (BRD, PRD, Figma, APIs, Jira) and generating traceable, automation-ready test artifacts.

The framework is built for:
- **QA Architects** performing requirement analysis before development
- **Test Engineers** generating functional, UI, API, and security test cases
- **Automation Engineers** designing automation-ready test scenarios with standards-based structure
- **Product Teams** ensuring comprehensive coverage and requirement traceability

The framework acts as both a starter kit and a production-ready system, providing guidance, standards, templates, and agent prompts for end-to-end QA workflows.

## Purpose and Goals
The framework aims to:
- **Centralize QA Inputs** → Organize PRDs, BRDs, API docs, Figma designs, Jira epics/stories, and screenshots in a structured format
- **Maximize Test Coverage** → Correlate requirements across sources and identify comprehensive testing scenarios
- **Minimize Duplication** → Use requirement analysis and gap identification to avoid duplicate test cases
- **Standardize Deliverables** → Provide reusable standards, templates, and agent prompts for consistent outputs
- **Enable Scalability** → Support 8 specialized agents for functional, UI, API, security, and performance testing
- **Improve Traceability** → Generate RTM and requirement correlation documents for audit and compliance
- **Facilitate Automation** → Design test cases with automation-friendly structure and naming conventions

## Features
- **Comprehensive Requirement Analysis** → Master Agent that orchestrates requirement correlation across BRD, PRD, Figma, APIs, Jira, and screenshots
- **Change Impact Analysis** → A dedicated Change Impact Agent (05-agents/change-impact-agent.md) compares the latest requirements against the previous baseline, classifies new/modified/deleted/clarified requirements, and drives incremental (append-only) regeneration of Functional Test Cases and targeted updates to the Test Plan instead of full regeneration
- **Multi-dimensional Testing** → Dedicated agents for Functional, UI, API, Security, Accessibility, and Automation testing
- **9+ Specialized Agents** → Master Agent, Requirement Analysis, Functional, UI, API, Security, Accessibility, Automation, Test Planning, and execution workflows
- **Complete Quality Standards** → 9 populated standards documents (of 17 total; the rest are empty placeholders) covering testing methodologies, accessibility, automation, naming conventions, and documentation
- **15+ Reusable Templates** → Test Plans, Test Cases, Security/Accessibility Test Cases, Gap Analysis, RTM, Defect Reports, Automation Scripts, and more
- **MCP Integrations** → Direct connectivity with Jira, Figma, GitHub, Appium, TestLink, and TestRail
- **Multiple Input Sources** → Support for BRD, PRD, Figma designs, API documentation, screenshots, and other requirement documents
- **Test Artifact Generation** → Markdown, Excel outputs for test cases, plans, gap analysis, and RTM
- **Traceability Matrix** → RTM for mapping test cases to requirements and ensuring complete coverage
- **Best Practices Guidance** → Comprehensive standards for consistent, automation-friendly, and industry-ready test design
- **Live Orchestrator Dashboard** → The 08-ui web app includes a "Master QA Orchestrator" panel with one-click **Functional Test Orchestrator** and **Test Plan Orchestrator** buttons that call the Anthropic API directly, stream each execution step live, show a real-time Input/Loaded/Written file flow diagram, and write generated `.md`/`.xlsx` artifacts straight into `07-outputs/` — with a confirmation dialog before each run and a "Clear Session" control to reset generated reports and dashboard cache without touching folder structure
- **Web UI** → A Next.js-based web application (08-ui/) for interacting with the framework; see UI-GETTING-STARTED.md and UI-SUMMARY.md at the repository root, and 08-ui/README.md, QUICKSTART.md, SETUP.md, ARCHITECTURE.md, and INTEGRATION.md for details

## Project Structure

```text
QA-AI-Framework/
├── CLAUDE.md                          # Project-specific guidance and rules
├── README.md                          # This file
├── UI-GETTING-STARTED.md              # Getting-started guide for the 08-ui web app
├── UI-SUMMARY.md                      # Summary/overview of the 08-ui web app
│
├── MasterQAOrchestrator/              # Root-level orchestrator definitions
│   ├── FunctionalTestCaseOrchestrator.md  # Drives the Functional Test Case workflow end-to-end
│   ├── TestPlanOrchestrator.md            # Drives the Test Plan workflow end-to-end
│   └── RTMOrchestrator.md                 # Drives RTM creation (once) and incremental, row-level updates thereafter
│
├── 01-docs/                           # Input Knowledge
│   ├── BRD/                           # Business Requirements Documents
│   ├── PRD/                           # Product Requirements Documents
│   ├── Figma/                         # Figma design references
│   ├── API Docs/                      # API specifications and documentation
│   ├── Screenshots/                   # UI screenshots and visual references
│   ├── PDFs/                          # Supporting PDF documents
│   ├── Architecture/                  # Architecture and system design documents
│   ├── ReleaseNotes/                  # Release notes and change logs
│   └── Other Requirement Docs/        # Additional requirement documentation
│
├── 02-templates/                      # Reusable Output Formats (15 templates)
│   ├── TestPlan.md
│   ├── TestCase.md
│   ├── SecurityTestcase.md
│   ├── AccessibilityTestcase.md
│   ├── RequirementAnalysis.md
│   ├── GapAnalysis.md
│   ├── ImpactAnalysis.md              # Change Impact Analysis report template
│   ├── RTM.md
│   ├── DefectReport.md
│   ├── AutomationScript.md
│   ├── AutomationFramework.md
│   ├── PageObject.md
│   ├── TestData.md
│   ├── FinalSummary.md
│   └── _README_Template.md
│
├── 03-standards/                      # QA & Coding Standards (17 documents)
│   ├── testing-standards.md
│   ├── testcase-standards.md
│   ├── testplan-standards.md
│   ├── rtm-standards.md
│   ├── code-review-standards.md
│   ├── naming-conventions-standards.md
│   ├── readme-standards.md
│   ├── api-standards.md               # Empty placeholder
│   ├── ui-standards.md                # Empty placeholder
│   ├── accessibility-standards.md
│   ├── performance-standards.md       # Empty placeholder
│   ├── automation-standards.md
│   ├── execution-standards.md         # Empty placeholder
│   ├── locator-standards.md           # Empty placeholder
│   ├── playwright-typescript-standards.md        # Empty placeholder
│   ├── selenium-standards.md          # Empty placeholder
│   └── reporting-standards.md         # Empty placeholder
│
├── 04-prompts/                        # AI Behavior Definitions (17 prompts)
│   ├── master-prompt.md
│   ├── requirement-analysis-prompt.md
│   ├── functional-testcase-prompt.md
│   ├── testplan-gen-prompt.md
│   ├── gap-analysis-prompt.md
│   ├── change-impact-prompt.md        # Change Impact Analysis prompt
│   ├── rtm-prompt.md
│   ├── ui-testcase-prompt.md          # Minimal placeholder
│   ├── api-prompt.md                  # Minimal placeholder
│   ├── security-prompt.md             # Minimal placeholder
│   ├── accessibility-prompt.md        # Empty placeholder
│   ├── automation-prompt.md           # Empty placeholder
│   ├── execution-prompt.md            # Empty placeholder
│   ├── code-review-prompt.md          # Empty placeholder
│   ├── playwright-script-prompt.md    # Empty placeholder
│   ├── selenium-script-prompt.md      # Empty placeholder
│   └── README_Prompt.md               # Empty placeholder
│
├── 05-agents/                         # Execution Logic (15 agents)
│   ├── requirement-analysis-agent.md
│   ├── functional-agent.md
│   ├── gap-analysis-agent.md
│   ├── change-impact-agent.md         # Compares baseline vs. latest requirements, drives incremental regeneration
│   ├── rtm-agent.md                   # Builds/maintains the RTM; incremental row-level updates only
│   ├── ui-agent.md                    # Empty placeholder
│   ├── api-agent.md                   # Empty placeholder
│   ├── security-agent.md              # Empty placeholder
│   ├── accessibility-agent.md         # Empty placeholder
│   ├── automation-framework-agent.md  # Empty placeholder
│   ├── testplan-gen-agent.md          # Empty placeholder
│   ├── code-review-agent.md           # Empty placeholder
│   ├── execution-agent.md             # Empty placeholder
│   ├── playwright-agent.md            # Empty placeholder
│   └── selenium-agent.md              # Empty placeholder
│
├── 06-integrations/                   # MCP Connectors & External Systems
│   ├── README.md
│   ├── mcp-registry.json
│   └── mcp-integration/
│       ├── jira-mcp.md
│       ├── figma-mcp.md
│       ├── github-mcp.md
│       ├── appium.mcp.md
│       ├── testlink-mcp.md
│       └── testrail-mcp.md
│
├── 07-outputs/                        # Generated Deliverables (session-specific; not version-controlled)
│   ├── RequirementAnalysis/           # Generated requirement analysis reports
│   │   └── RequirementAnalysis.md
│   ├── TestPlan/                      # Generated test plans
│   │   ├── TestPlan.md
│   │   └── TestPlan.pdf
│   ├── TestCases/                     # Generated test cases (functional, UI, API, etc.)
│   │   ├── FunctionalTestCases.md
│   │   └── FunctionalTestCases.xlsx
│   ├── GapAnalysis/                   # Gap analysis reports
│   │   ├── GapAnalysis.md
│   │   └── GapAnalysis.xlsx
│   ├── ChangeImpact/                  # Change Impact Analysis reports (incremental runs)
│   │   ├── ImpactAnalysis.md
│   │   └── ImpactAnalysis.xlsx
│   ├── RequirementTraceabilityMatrix/ # RTM — created once, updated incrementally thereafter
│   │   ├── RTM.md
│   │   └── RTM.xlsx
│   ├── Reports/                       # Test reports and metrics
│   └── Automation/                    # Automation recommendations and scripts
│
├── 08-ui/                              # Next.js web UI for the framework (live orchestrator dashboard)
│   ├── README.md / QUICKSTART.md / SETUP.md / ARCHITECTURE.md / INTEGRATION.md
│   ├── UPLOAD-DOCS.md / UPLOAD-QUICK-START.md
│   ├── .env.local                      # ANTHROPIC_API_KEY (git-ignored; required for live orchestrator runs)
│   ├── src/
│   │   ├── app/
│   │   │   ├── page.tsx                # Dashboard: Orchestrator / Configuration / Execution / History / Upload tabs
│   │   │   ├── layout.tsx
│   │   │   └── api/
│   │   │       ├── orchestrate/route.ts    # Streams the Functional Test Case / Test Plan orchestrator pipeline
│   │   │       ├── clear-session/route.ts  # Deletes generated reports in 07-outputs without touching folder structure
│   │   │       ├── upload/route.ts         # Uploads and auto-categorizes documents into 01-docs
│   │   │       ├── config/route.ts
│   │   │       └── execute/route.ts        # Legacy/mock execution endpoint (Configuration tab)
│   │   ├── components/
│   │   │   ├── MasterOrchestratorSection.tsx  # "Master QA Orchestrator" parent panel
│   │   │   ├── OrchestratorPanel.tsx          # Reusable orchestrator run panel (used for both sub-orchestrators)
│   │   │   ├── SelectionPanel.tsx / AdditionalOptions.tsx / ExecutionPanel.tsx / HistoryPanel.tsx / UploadPanel.tsx
│   │   ├── lib/
│   │   │   └── orchestrator.ts         # Server-side pipeline: loads CLAUDE.md + agents/prompts/templates, calls Claude, writes 07-outputs
│   │   ├── store/agentStore.ts         # Zustand store (persisted execution history/config)
│   │   ├── config/framework.ts         # Agent/Standard/Prompt catalog for the Configuration tab
│   │   └── types/
│   └── package.json                    # Includes @anthropic-ai/sdk, exceljs, mammoth
│
└── .venv/                             # Python virtual environment
```

### Major Folders

| Folder | Purpose |
|---|---|
| 01-docs | Stores business and technical input documents including BRDs, PRDs, API specs, Figma designs, screenshots, and other requirement documentation. |
| 02-templates | Contains reusable templates for all test artifacts (test cases, plans, gap analysis, RTM, automation scripts, etc.). |
| 03-standards | Holds testing standards, QA guidelines, API standards, UI standards, automation guidelines, and naming conventions for consistent outputs. |
| 04-prompts | Contains AI prompt definitions that guide agent behavior and reasoning for each testing discipline. |
| 05-agents | Contains executable agent workflows that orchestrate test generation, analysis, and planning tasks. |
| 06-integrations | Provides MCP (Model Context Protocol) integrations with external tools like Jira, Figma, GitHub, TestRail, Appium, and more. |
| 07-outputs | Stores generated artifacts including test plans, test cases, gap analysis reports, and automation recommendations. |

## Technology Stack
The repository is primarily document- and workflow-oriented, with a live Next.js dashboard layered on top. Current elements observed in the repository include:
- Markdown for documentation and generated reports
- Python virtual environment for local execution, `.docx` parsing, and Excel/PDF export tasks
- Next.js 14 + React 18 + TypeScript + Tailwind CSS for the 08-ui web dashboard
- `@anthropic-ai/sdk` for live, server-side Claude API calls that drive the Orchestrator dashboard buttons
- `mammoth` for extracting text from `.docx` requirement documents
- `exceljs` for generating `.xlsx` outputs (Gap Analysis, Functional Test Cases) directly from the dashboard
- Zustand for client-side dashboard state (persisted execution history/config)
- Excel-compatible output generation for test case tables
- VS Code workspace-based project structure

## Prerequisites
Before using the framework, ensure you have:
- A local copy of this repository
- Python 3.x installed
- A virtual environment (the repository already includes a local .venv folder)
- Access to relevant input documents in the docs folders

## Installation

```bash
cd /path/to/CC-QA-AI-Framework
python3 -m venv .venv
source .venv/bin/activate
```

## Configuration
- Place requirement artifacts in the appropriate subfolder under 01-docs (BRD, PRD, Figma, API Docs, Screenshots, PDFs, Architecture, ReleaseNotes, Other Requirement Docs).
- Update or create prompt files in 04-prompts as needed for specialized workflows.
- Configure agent behavior in 05-agents based on your project requirements.
- Keep generated deliverables in 07-outputs organized by artifact type.
- Set up MCP integrations in 06-integrations for external tool connectivity.
- Follow the guidance in 03-standards/testing-standards.md for consistent test design.

## How to Use the Framework

### Quick Start (5 Steps)
1. **Prepare Inputs** → Place requirement documents in 01-docs/BRD, 01-docs/PRD, 01-docs/Figma, 01-docs/API Docs folders
2. **Run Requirement Analysis** → Use 05-agents/requirement-analysis-agent.md to correlate all inputs and identify business flows
3. **Identify Gaps** → Use 04-prompts/gap-analysis-prompt.md to find missing requirements and coverage areas
4. **Generate Test Plan** → Use 05-agents/testplan-gen-agent.md to create comprehensive test strategy
5. **Generate Test Cases** → Use 05-agents/functional-agent.md, 05-agents/ui-agent.md, 05-agents/api-agent.md based on input type

### Extended Workflow
1. **Requirement Analysis** (05-agents/requirement-analysis-agent.md)
   - Correlate BRD, PRD, Jira stories, acceptance criteria
   - Identify business rules, user journeys, and validations
   
2. **Gap Analysis** (04-prompts/gap-analysis-prompt.md)
   - Identify missing requirements and business rules
   - Report missing validations, permissions, exception handling
   - Generate Requirement Gap Report

2a. **Change Impact Analysis** (05-agents/change-impact-agent.md, on repeat runs only)
   - Compare the latest requirement documents against the previous baseline
   - Classify new, modified, deleted, and clarified requirements
   - Determine which downstream artifacts (Test Plan, Functional/API/UI Test Cases, RTM, Automation) need regeneration vs. update vs. no action
   - Generate ImpactAnalysis.md to drive incremental (append-only) regeneration instead of starting over

3. **Test Planning** (05-agents/testplan-gen-agent.md)
   - Define test strategy and scope
   - Identify test types (functional, UI, API, security, performance, accessibility)
   - Create smoke and regression suites

4. **Test Case Generation**
   - **Functional Cases** → Use 05-agents/functional-agent.md for business logic validation
   - **UI Cases** → Use 05-agents/ui-agent.md for form validation, navigation, responsive design
   - **API Cases** → Use 05-agents/api-agent.md for request/response, status codes, error handling
   - **Security Cases** → Use 05-agents/security-agent.md for vulnerability and compliance testing
   - **Accessibility Cases** → Use 05-agents/accessibility-agent.md for WCAG compliance and accessibility testing
   - **Automation Cases** → Use 05-agents/automation-framework-agent.md (empty placeholder) with 04-prompts/automation-prompt.md (empty placeholder) for automation-ready test design

5. **Traceability & Documentation**
   - Generate RTM mapping test cases to requirements
   - Create test documentation using 02-templates templates
   - Export test cases to Excel for wider distribution

6. **Test Execution** (04-prompts/execution-prompt.md)
   - Track test execution and results
   - Report defects with evidence using 02-templates/DefectReport.md
   - Generate test reports and metrics

## Available Agents and Responsibilities

| Agent | Agent File | Prompt File | Responsibility |
|---|---|---|---|
| Functional Test Case Orchestrator | MasterQAOrchestrator/FunctionalTestCaseOrchestrator.md (+ 04-prompts/master-prompt.md) | 04-prompts/master-prompt.md | Orchestrates the end-to-end Functional Test Case workflow, routing to the correct agent/prompt/template/standard combination. Also runnable as a one-click button from the 08-ui dashboard. |
| Test Plan Orchestrator | MasterQAOrchestrator/TestPlanOrchestrator.md (+ 04-prompts/master-prompt.md) | 04-prompts/testplan-gen-prompt.md | Orchestrates the end-to-end Test Plan workflow (Requirement Analysis → Gap Analysis → Test Plan). Also runnable as a one-click button from the 08-ui dashboard; generates both `TestPlan.md` and `TestPlan.pdf`. |
| RTM Orchestrator | MasterQAOrchestrator/RTMOrchestrator.md | 04-prompts/rtm-prompt.md | Generates the RTM once (first-time run) and thereafter only adds/updates/removes the specific rows affected by requirement or test-case changes, using Change Impact Analysis to detect what changed. Never regenerates or renumbers the RTM from scratch, and never touches other output folders without confirmation. |
| Requirement Analysis Agent | 05-agents/requirement-analysis-agent.md | 04-prompts/requirement-analysis-prompt.md | Analyzes and correlates requirements across all input sources (BRD, PRD, Jira, Figma). |
| Gap Analysis Agent | 05-agents/gap-analysis-agent.md | 04-prompts/gap-analysis-prompt.md | Identifies missing requirements, business rules, validations, and coverage gaps. |
| Change Impact Analysis Agent | 05-agents/change-impact-agent.md | 04-prompts/change-impact-prompt.md | Compares the latest requirements against the previous baseline, classifies new/modified/deleted/clarified requirements, determines regeneration scope per artifact, and drives incremental (append-only) updates to Functional Test Cases, Test Plan sections, and the RTM. |
| RTM Agent | 05-agents/rtm-agent.md | 04-prompts/rtm-prompt.md | Builds end-to-end requirement-to-defect traceability on first run; on later runs, only adds/updates/removes the RTM rows tied to changed requirements or test cases. |
| Functional Test Case Agent | 05-agents/functional-agent.md | 04-prompts/functional-testcase-prompt.md | Generates comprehensive functional test cases including positive, negative, boundary, and exception scenarios. |
| Test Plan Agent | 05-agents/testplan-gen-agent.md (empty placeholder) | 04-prompts/testplan-gen-prompt.md | Generates test strategy, comprehensive test planning, and test execution roadmap. |
| UI Test Case Agent | 05-agents/ui-agent.md (empty placeholder) | 04-prompts/ui-testcase-prompt.md | Focuses on UI and user journey validation, form validations, and responsive behavior from Figma designs. |
| API Agent | 05-agents/api-agent.md (empty placeholder) | 04-prompts/api-prompt.md | Covers API validation, request/response behavior, status codes, and integration testing. |
| Security Agent | 05-agents/security-agent.md (empty placeholder) | 04-prompts/security-prompt.md | Supports security-focused test scenarios, vulnerability testing, and compliance validation. |
| Accessibility Agent | 05-agents/accessibility-agent.md (empty placeholder) | 04-prompts/accessibility-prompt.md | Identifies missing accessibility requirements, WCAG compliance gaps, and accessibility test scenarios. |

| Automation Agent | 05-agents/automation-agent.md (empty placeholder) | 04-prompts/automation-prompt.md | Designs automation-ready test cases and provides framework recommendations. |
| Automation Framework Agent | 05-agents/automation-framework-typescript-agent.md, 05-agents/automation-framework-javascript-agent.md, 05-agents/automation-framework-java-agent.md, 05-agents/automation-framework-cypress-javascript-agent.md, 05-agents/automation-framework-selenium-java-agent.md | (none yet) | Scaffolds a brand-new automation framework (Playwright TS/JS/Java, Cypress JS, or Selenium Java) per `02-templates/AutomationFramework.md` and the matching stack standard. |
| Code Review Agent | 05-agents/code-review-agent.md (empty placeholder) | 04-prompts/code-review-prompt.md (empty placeholder) | Reserved for automated code review against 03-standards/code-review-standards.md. |
| Playwright Agents | 05-agents/playwright-typescript-agent.md, 05-agents/playwright-javascript-agent.md, 05-agents/playwright-java-agent.md | 04-prompts/playwright-script-prompt.md (empty placeholder) | Generate Playwright Page Objects, feature files/step definitions or test classes, and spec/test files per stack. |
| Cypress Agent | 05-agents/cypress-javascript-agent.md | (none yet) | Generates Cypress (plain JavaScript, ES Modules) selectors, constants, static-class Page Objects, fixtures, and spec files per `03-standards/cypress-javascript-standards.md`. |
| Selenium Agent | 05-agents/selenium-agent.md | 04-prompts/selenium-script-prompt.md | Generates Selenium Page Objects (`@FindBy`/`PageFactory.initElements()`) and TestNG test classes per `03-standards/selenium-standards.md`. |
| Execution Agent | 05-agents/execution-agent.md (empty placeholder) | 04-prompts/execution-prompt.md (empty placeholder) | Drives test execution, results tracking, and defect reporting. |

## Folder Structure

```text
QA-AI-Framework/
├── MasterQAOrchestrator/
│   ├── FunctionalTestCaseOrchestrator.md
│   ├── TestPlanOrchestrator.md
│   └── RTMOrchestrator.md
│
├── 01-docs/
│   ├── BRD/
│   ├── PRD/
│   ├── Figma/
│   ├── API Docs/
│   ├── Screenshots/
│   ├── PDFs/
│   ├── Architecture/
│   ├── ReleaseNotes/
│   └── Other Requirement Docs/
│
├── 02-templates/
│   ├── TestPlan.md
│   ├── TestCase.md
│   ├── SecurityTestcase.md
│   ├── AccessibilityTestcase.md
│   ├── RequirementAnalysis.md
│   ├── GapAnalysis.md
│   ├── ImpactAnalysis.md
│   ├── RTM.md
│   ├── DefectReport.md
│   ├── AutomationScript.md
│   ├── AutomationFramework.md
│   ├── PageObject.md
│   ├── TestData.md
│   ├── FinalSummary.md
│   └── _README_Template.md
│
├── 03-standards/                      # 17 files — several are empty placeholders (see Coding and Testing Standards)
│   ├── testing-standards.md
│   ├── testcase-standards.md
│   ├── testplan-standards.md
│   ├── rtm-standards.md
│   ├── code-review-standards.md
│   ├── naming-conventions-standards.md
│   ├── readme-standards.md
│   ├── automation-standards.md
│   ├── api-standards.md
│   ├── ui-standards.md
│   ├── accessibility-standards.md
│   ├── performance-standards.md
│   ├── execution-standards.md
│   ├── locator-standards.md
│   ├── playwright-typescript-standards.md
│   ├── selenium-standards.md
│   └── reporting-standards.md
│
├── 04-prompts/                        # 17 files — several are empty placeholders (see Available Agents)
│   ├── master-prompt.md
│   ├── requirement-analysis-prompt.md
│   ├── functional-testcase-prompt.md
│   ├── testplan-gen-prompt.md
│   ├── gap-analysis-prompt.md
│   ├── change-impact-prompt.md
│   ├── rtm-prompt.md
│   ├── ui-testcase-prompt.md
│   ├── api-prompt.md
│   ├── security-prompt.md
│   ├── accessibility-prompt.md
│   ├── automation-prompt.md
│   ├── execution-prompt.md
│   ├── code-review-prompt.md
│   ├── playwright-script-prompt.md
│   ├── selenium-script-prompt.md
│   └── README_Prompt.md
│
├── 05-agents/                          # 15 files — several are empty placeholders (see Available Agents)
│   ├── requirement-analysis-agent.md
│   ├── gap-analysis-agent.md
│   ├── functional-agent.md
│   ├── change-impact-agent.md
│   ├── rtm-agent.md
│   ├── testplan-gen-agent.md
│   ├── ui-agent.md
│   ├── api-agent.md
│   ├── security-agent.md
│   ├── accessibility-agent.md
│   ├── automation-framework-agent.md
│   ├── code-review-agent.md
│   ├── execution-agent.md
│   ├── playwright-agent.md
│   └── selenium-agent.md
│
├── 06-integrations/
│   ├── README.md
│   ├── mcp-registry.json
│   └── mcp-integration/
│       ├── jira-mcp.md
│       ├── figma-mcp.md
│       ├── github-mcp.md
│       ├── appium.mcp.md
│       ├── testlink-mcp.md
│       └── testrail-mcp.md
│
├── 07-outputs/
│   ├── RequirementAnalysis/
│   │   └── RequirementAnalysis.md
│   ├── TestPlan/
│   │   ├── TestPlan.md
│   │   └── TestPlan.pdf
│   ├── TestCases/
│   │   ├── FunctionalTestCases.md
│   │   └── FunctionalTestCases.xlsx
│   ├── GapAnalysis/
│   │   ├── GapAnalysis.md
│   │   └── GapAnalysis.xlsx
│   ├── ChangeImpact/
│   │   ├── ImpactAnalysis.md
│   │   └── ImpactAnalysis.xlsx
│   ├── RequirementTraceabilityMatrix/
│   │   ├── RTM.md
│   │   └── RTM.xlsx
│   ├── Reports/
│   └── Automation/
│
├── 08-ui/                              # Live orchestrator dashboard (see Web UI section)
│
├── CLAUDE.md
├── README.md
├── UI-GETTING-STARTED.md
└── UI-SUMMARY.md
```

## Input Documents
The framework consumes the following types of input documents:

| Input Type | Folder |
|---|---|
| Business Requirements Documents | 01-docs/BRD |
| Product Requirements Documents | 01-docs/PRD |
| Figma design references | 01-docs/Figma |
| API documentation | 01-docs/API Docs |
| Screenshots and visual references | 01-docs/Screenshots |
| Supporting PDF documents | 01-docs/PDFs |
| Architecture and system design documents | 01-docs/Architecture |
| Release notes and change logs | 01-docs/ReleaseNotes |
| Other requirement documents | 01-docs/Other Requirement Docs |

## MCP Integrations
The framework includes Model Context Protocol (MCP) integrations for seamless connection with external tools:

| Integration | File | Purpose |
|---|---|---|
| Jira MCP | 06-integrations/mcp-integration/jira-mcp.md | Integrate with Jira for epic, story, and task management. |
| Figma MCP | 06-integrations/mcp-integration/figma-mcp.md | Analyze Figma designs for UI test case generation. |
| GitHub MCP | 06-integrations/mcp-integration/github-mcp.md | Track test cases and automation code in GitHub repositories. |
| Appium MCP | 06-integrations/mcp-integration/appium-mcp.md | Mobile test automation integration with Appium. |
| TestLink MCP | 06-integrations/mcp-integration/testlink-mcp.md | Manage test plans and cases with TestLink. |
| TestRail MCP | 06-integrations/mcp-integration/testrail-mcp.md | Integration with TestRail for test management. |

For detailed integration setup instructions, see [06-integrations/README.md](06-integrations/README.md).

## Output Artifacts

| Artifact Type | Output Folder |
|---|---|
| Requirement analysis reports | 07-outputs/RequirementAnalysis |
| Test plans | 07-outputs/TestPlan |
| Test cases (functional, UI, API, security, accessibility) | 07-outputs/TestCases |
| Gap analysis reports | 07-outputs/GapAnalysis |
| Change Impact Analysis reports (incremental runs) | 07-outputs/ChangeImpact |
| Requirement Traceability Matrix (created once, updated incrementally) | 07-outputs/RequirementTraceabilityMatrix |
| Test reports and metrics | 07-outputs/Reports |
| Automation assets and scripts | 07-outputs/Automation |

## Reusable Templates
The framework includes ready-to-use templates for all testing artifacts:

| Template | File | Purpose |
|---|---|---|
| Test Plan | 02-templates/TestPlan.md | Structured test planning and strategy documentation. |
| Test Case | 02-templates/TestCase.md | Standardized test case format with step-by-step execution. |
| Functional Test Cases | 02-templates/TestCase.md | Template for functional testing scenarios. |
| UI Test Cases | 02-templates/TestCase.md | UI-specific test case format with navigation and validation steps. |
| API Test Cases | 02-templates/TestCase.md | API testing template with request/response validation. |
| Security Test Cases | 02-templates/SecurityTestcase.md | Security-focused test case template for vulnerability and compliance testing. |
| Accessibility Test Cases | 02-templates/AccessibilityTestcase.md | WCAG compliance and accessibility testing scenarios. |
| Gap Analysis | 02-templates/GapAnalysis.md | Requirement gap identification and reporting template. |
| Impact Analysis | 02-templates/ImpactAnalysis.md | Change Impact Analysis template covering requirement changes, downstream dependency impact, regeneration decision matrix, and risk assessment. |
| Requirement Analysis | 02-templates/RequirementAnalysis.md | Comprehensive requirement analysis and correlation template. |
| RTM | 02-templates/RTM.md | Requirement Traceability Matrix for coverage tracking. |
| Defect Report | 02-templates/DefectReport.md | Bug/defect documentation and tracking template. |
| Automation Script | 02-templates/AutomationScript.md | Template for automation test script design and structure. |
| Automation Framework | 02-templates/AutomationFramework.md | Automation framework setup and best practices template. |
| Page Object | 02-templates/PageObject.md | Template for Page Object Model classes used by automation scripts. |
| Test Data | 02-templates/TestData.md | Template for structuring reusable test data sets across test cases. |
| Final Summary | 02-templates/FinalSummary.md | Test execution summary and project completion report template. |
| README Template | 02-templates/_README_Template.md | Documentation standard for project readmes. |

## Commands and Workflow
Typical workflow:

```bash
cd CC-QA-AI-Framework
# List available input sources
ls 01-docs/BRD 01-docs/PRD 01-docs/Figma 01-docs/"API Docs" 01-docs/Screenshots 01-docs/"Other Requirement Docs"

# View available agents
ls 05-agents/

# View available prompts
ls 04-prompts/

# Check output artifacts
ls 07-outputs/TestCases 07-outputs/TestPlan 07-outputs/Reports 07-outputs/Automation 07-outputs/GapAnalysis
```

Complete QA workflow:

1. **Requirement Analysis** → Use 05-agents/master-agent.md or 05-agents/requirement-analysis-agent.md to correlate inputs
2. **Gap Identification** → Use 04-prompts/gap-analysis-prompt.md to identify missing coverage
3. **Test Planning** → Use 05-agents/testplan-gen-agent.md to create strategy and test plan
4. **Test Case Generation** → Use appropriate agents (05-agents/functional-agent.md, 05-agents/ui-agent.md, 05-agents/api-agent.md, 05-agents/security-agent.md, 05-agents/accessibility-agent.md) based on input type
5. **Traceability** → Generate RTM using 02-templates/RTM.md to map test cases to requirements
6. **Test Execution** → Use 04-prompts/execution-prompt.md to drive testing and report results

Example export workflow for generated test case tables:

```bash
source .venv/bin/activate
python3 - <<'PY'
# Example for local export tasks
# Transform generated markdown tables into Excel or other formats
import pandas as pd

# Read markdown test cases and convert to Excel
df = pd.read_csv('outputs/TestCases/Functional_Test_Cases.md', sep='|')
df.to_excel('outputs/TestCases/Functional_Test_Cases.xlsx', index=False)
print('Export completed successfully')
PY
```

## Coding and Testing Standards
The repository includes comprehensive standards guides:

| Standard | File | Focus |
|---|---|---|
| Testing Standards | 03-standards/testing-standards.md | Traceable and reusable test cases, positive/negative/alternate/exception coverage. |
| Test Case Standards | 03-standards/testcase-standards.md | Test case design, structure, and quality criteria. |
| API Standards | 03-standards/api-standards.md | API testing methodologies, request/response validation, and integration testing. |
| UI Standards | 03-standards/ui-standards.md | UI testing, form validation, responsive behavior, and accessibility requirements. |
| Automation Standards | 03-standards/automation-standards.md | Best practices for test automation, frameworks, and scripting. |
| Accessibility Standards | 03-standards/accessibility-standards.md | WCAG compliance and accessibility testing guidelines. |
| Performance Standards | 03-standards/performance-standards.md | Load, stress, spike, soak, and scalability testing guidelines. |
| Naming Conventions | 03-standards/naming-conventions-standards.md | Standardized naming for test cases, requirement IDs, files, folders, and artifacts (e.g., `TC_<Module>_<Feature>_<Sequence>`). |
| Readme Standards | 03-standards/readme-standards.md | Documentation and readme formatting guidelines. |

Key emphasis areas:
- Traceable and reusable test cases
- Positive, negative, alternate, and exception coverage
- Clear priority and severity classification
- Boundary and edge-case testing
- Automation readiness
- Accessibility compliance
- Security test coverage

## Best Practices
- Keep prompts (04-prompts/) focused and reusable across multiple projects.
- Store input documents in the correct 01-docs subfolder (BRD, PRD, Figma, API Docs, Screenshots, PDFs, Architecture, ReleaseNotes, Other Requirement Docs).
- Organize generated outputs in the appropriate 07-outputs folders by artifact type.
- Use 02-templates templates for consistent output formatting across test artifacts.
- Correlate requirements across multiple sources before generating test cases to minimize duplication.
- Document assumptions and clearly identify gaps when requirements are incomplete.
- Enable MCP integrations (06-integrations/) early for seamless tool connectivity.
- Follow 03-standards guidelines for naming conventions and test design consistency.
- Review and customize agent workflows (05-agents/) for your specific project context.

## Extending the Framework
To extend the framework:
1. Create a new prompt file in 04-prompts/ with clear instructions and examples.
2. Create a corresponding agent file in 05-agents/ to execute the prompt logic.
3. Add supporting templates in 02-templates/ for consistent output format.
4. Define the expected output location under 07-outputs/ organized by artifact type.
5. Add integration files in 06-integrations/mcp-integration/ if connecting external tools.
6. Update relevant standards in 03-standards/ if introducing new testing methodologies.
7. Update this README if the workflow or folder structure changes.

## Troubleshooting
- If a folder is missing, create it manually or re-run the repository scaffold steps.
- If generated outputs are not visible, confirm the output path and file naming.
- If Python dependencies are missing, activate the virtual environment and install them as needed.

## Known Limitations
- Prompt files (in 04-prompts/ folder) provide foundational instruction but may need customization for specific project domains
- Agent workflows (in 05-agents/) are designed to be customized based on team-specific tooling and frameworks
- No `05-agents/master-agent.md` file currently exists; orchestration is instead handled per-workflow via `MasterQAOrchestrator/*Orchestrator.md` files (`FunctionalTestCaseOrchestrator.md`, `TestPlanOrchestrator.md`, and `RTMOrchestrator.md` are defined — Gap Analysis, UI, API, Security, and Accessibility orchestrators are not yet wired in as separate orchestrator files)
- Change Detection in all three orchestrators currently relies on presence/absence of prior output files and requirement-document changes under 01-docs; there is no automated diff/versioning mechanism, so change detection depends on the executing agent correctly comparing document state
- The RTM Orchestrator's incremental, row-level update behavior depends on the rtm-agent correctly interpreting ImpactAnalysis.md's "Requirement Traceability Impact" and "RTM Impact" sections; there is no automated row-diffing mechanism enforcing this at the tooling level
- Figma analysis includes MCP integration but may require additional design export processing
- Example artifacts are primarily for Functional Test Cases with limited Figma Flow examples
- MCP integrations require proper authentication setup before use
- No integrated test execution engine; execution tracking is currently manual or external tool-dependent
- 07-outputs is not version-controlled by the framework itself; generated artifacts can be lost if removed outside of a session with no backing history

## Future Enhancements
Potential improvements include:
- **Enhanced Prompt Engineering** → Refine and validate all agent prompts (04-prompts/) with real-world test data
- **Automation Scripts** → Python/Node scripts for automated test case export, report generation, and Excel/PDF conversion
- **Extended MCP Integrations** → Additional integrations with Azure DevOps, LinearApp, and other test management platforms
- **Figma Automation** → Automated Figma design extraction and design-to-test-case mapping
- **Performance Testing** → Dedicated performance testing agent and stress testing scenarios
- **Mobile-Specific Testing** → Enhanced mobile testing agent with device farm integration via Appium
- **CI/CD Integration** → GitHub Actions / GitLab CI workflows for automated test generation and result tracking
- **Dashboard & Reporting** → HTML dashboard for test metrics, coverage trends, and RTM visualization
- **Test Execution Engine** → Integrated test execution framework with cross-platform support
- **Prompt versioning** → Version control and rollback for agent prompts and templates

## Contributing Guidelines
Contributions are welcome. Suggested approach:
1. Keep changes focused and well documented.
2. Update the relevant prompt, standards, or output documentation.
3. Preserve the existing folder structure and naming conventions.
4. Add or update this README when significant workflow changes are introduced.

## License
No license file was found in the repository. Please add a license before distributing or reusing the framework publicly.

## TODO
- Add a formal license file.
- Add example workflows or automation scripts.
- Add more detailed contribution and release guidance.
