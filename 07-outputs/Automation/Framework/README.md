# SauceDemo Playwright Automation

Cucumber (BDD) + Playwright (driver) + TypeScript automation suite for [SauceDemo](https://www.saucedemo.com/), generated from `07-outputs/TestCases/FunctionalTestCases.md` (52 test cases) via the QA-AI-Framework's Playwright Automation Orchestrator.

## Run

```bash
npm install
npx playwright install chromium
npm test              # full suite
npm run test:smoke    # smoke subset only
npm run test:regression
```

## Structure

- `features/smoke/` — critical happy-path scenarios (login, add-to-cart, checkout, logout)
- `features/regression/` — full functional coverage across Inventory, Product Detail, Cart, Checkout, Order Confirmation, Menu
- `src/pages/` — Page Object Model, one class per module
- `src/steps/` — step definitions, thin, delegate to page objects
- `src/utils/ScenarioContext.ts` — Cucumber World with lazy page-object getters
- `src/helper/hooks.ts` — Before/After browser lifecycle

## Tags

- `@smoke` — 9 critical-path scenarios
- `@regression` — full 51-scenario suite
- `@observational` — scenarios covering personas with non-deterministic or source-disputed behavior (`error_user`, `problem_user`, `visual_user`); these log evidence via `this.attach(...)` rather than hard-asserting a single outcome
- `@inprogress` — `TC_LOGIN_010` (10-minute session timeout) is tracked but intentionally not executed; a real-time 10-minute wait is impractical for CI

## Known live-app findings (see AutomationSummary.md)

- Confirmed 2026-08-11: "Reset App State" clears the cart but does **not** reset the product sort order — this corrects the assumption behind FR-26/TC_MENU_004.
