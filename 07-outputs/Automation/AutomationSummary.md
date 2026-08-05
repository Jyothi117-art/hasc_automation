# Playwright Automation Summary

| Field | Value |
|---|---|
| Mode | A — New Framework |
| Stack Language | JavaScript (Playwright as driver + Cucumber BDD, plain CommonJS) |
| Target Path | `07-outputs/Automation/` |
| Project | SauceDemo (Swag Labs) Test Automation Reference Application |
| Generated Date | 2026-08-05 |
| Framework | Playwright (driver only) + `@cucumber/cucumber` — no TypeScript, no Playwright Test Runner |
| Pattern | Page Object Model — pages compose a `PlaywrightWrapper` instance, locators as a single `this.Elements` string-selector object (no `BasePage` inheritance, no `Locator`-typed fields) |
| Target Application | https://www.saucedemo.com/ (live, public application — real locators, not placeholders) |
| Modules Covered | 7 (Authentication, Product Catalog, Product Detail, Cart, Checkout, Order Confirmation, Navigation) |
| Total Test Cases | 52 (from `07-outputs/TestCases/FunctionalTestCases.md`) |
| Automation Candidates | 44 Yes + 8 Partial + 0 Skipped |
| Page Objects Generated | `loginPage.js`, `inventoryPage.js`, `productDetailPage.js`, `cartPage.js`, `checkoutPage.js`, `orderConfirmationPage.js`, `menuPage.js` |
| Feature Files Generated | `login.feature`, `inventory.feature`, `productDetail.feature`, `cart.feature`, `checkout.feature`, `orderConfirmation.feature`, `menu.feature` |
| Step Definition Files | `loginSteps.js`, `inventorySteps.js`, `productDetailSteps.js`, `cartSteps.js`, `checkoutSteps.js`, `orderConfirmationSteps.js`, `menuSteps.js` |
| Scenarios | 52 |
| `@smoke` | 8 |
| `@regression` | 36 |
| `@manual` (Partial) | 8 |

Verified 1:1 against `FunctionalTestCases.xlsx`: all 52 TC IDs are referenced by comment above their scenario, scenario count is exactly 52 (no gaps, no duplicates), and the 8 "Partial" candidates are all tagged `@manual` (kept out of `@smoke`/`@regression` — matching the standard's "keep them untagged for default suite runs" instruction, using an explicit `@manual` tag rather than simply omitting a tag, for clarity) — no mismatches. Every `@Key:` tag used in a feature file has a matching row in `testData.csv` (verified — no orphaned keys).

## Why This Is a Third Attempt, and What Changed

1. **First attempt** (Amazon, then reused for SauceDemo): plain `@playwright/test` TypeScript runner, ad hoc `Framework/PageObjects/Scripts` layout — built against a stale copy of the orchestrator, before this repo's 3-stack restructuring. Archived to `07-outputs/_archive/Automation-nonstandard-plain-playwright-2026-08-05/`.
2. **Second attempt**: Java + TestNG + Maven, correctly following `playwright-java-standards.md` after Mode A / Stack = Java was chosen explicitly. Archived to `07-outputs/_archive/Automation-java-2026-08-05/` when you asked for a different stack.
3. **This attempt**: JavaScript + Cucumber BDD, following `playwright-javascript-standards.md` exactly — Gherkin `.feature` files, `PlaywrightWrapper`-composed page objects, a shared `fixture` object (no `World`/`ScenarioContext` class, unlike the TypeScript stack), pipe-delimited CSV test data keyed by `@Key:`.

## The 8 `@manual` Scenarios

| TC ID | Scenario | Reason |
|---|---|---|
| `TC_LOGIN_010` | Session auto-expires after 10 minutes of inactivity | Real 10-minute wait is impractical for CI (GAP-FR-03) |
| `TC_INVENTORY_007` | problem_user sees broken/incorrect product images | `problem_user` defect conflict between source PRDs |
| `TC_INVENTORY_008` | error_user sort interaction may throw a random error | `error_user` errors are explicitly documented as "random" |
| `TC_INVENTORY_009` | visual_user shows CSS/layout defects | Needs a visual-regression baseline/tool, not a structural assertion |
| `TC_CART_008` | problem_user Remove button behavior in Cart | Same `problem_user` conflict, applied to the Cart Remove button |
| `TC_CHECKOUT_010` | error_user may throw a random error during checkout | Same `error_user` non-determinism, applied to checkout |
| `TC_CHECKOUT_011` | problem_user Last Name field may fail | Same `problem_user` conflict, applied to the checkout Last Name field |
| `TC_MENU_006` | About navigates away from the application | "About" destination undocumented in either source PRD (GAP-FR-04) |

**Recommendation**: run the three `problem_user` scenarios manually against https://www.saucedemo.com/ first (fast, since the app is live) to resolve the conflict, then re-tag them `@regression` with a real assertion.

## How to Run

```bash
cd 07-outputs/Automation/Framework
npm install
npx playwright install
cp src/helper/env/.env.PRD.example src/helper/env/.env.PRD   # defaults already work — SauceDemo is a live public site

ENV=PRD npm test                  # full suite
npm run test:smoke                # @smoke only
npm run test:regression           # @regression only
npm run allure:serve              # view the Allure report
```

## Output Files

| File | Purpose |
|---|---|
| `Framework/` | Node project: `package.json`, `config/cucumber.js`, all `src/helper/*` infra, `src/support/*` (fixture, hooks registering all 7 page objects, loggers), CSV test data, CI workflow |
| `PageObjects/` | 7 Page Object classes (sibling folder — plain relative `require()`, no build step needed) |
| `Scripts/features/ui/` | 7 Gherkin feature files, 52 scenarios |
| `Scripts/steps/ui/` | 7 step-definition files |
| `AutomationSummary.md` | This file |

## Compliance Checklist (per `03-standards/playwright-javascript-standards.md` Deliverables Checklist)

- [x] `config/cucumber.js` follows the standard profile structure, no `ts-node/register`
- [x] Feature files placed under `Scripts/features/ui/` with correct `@smoke`/`@regression`/`@manual` tags
- [x] `@Key:` tag present on every scenario needing test data; `<placeholder>` tokens used in step text, resolved via `replaceStepPlaceholders`
- [x] Every page object composes a `PlaywrightWrapper` instance (`this.base = new PlaywrightWrapper(page, logger)`) — none extend a base class
- [x] Locators declared as plain strings in a single `this.Elements` object
- [x] Step definitions import and use `{ fixture }` from `pageFixture.js` — no `World`-style context
- [x] All 7 page objects registered under `fixture.pages` in `hooks.js`
- [x] No hardcoded waits (`page.waitForTimeout`)
- [x] No hardcoded credentials — sourced from `testData.csv` via `@Key:`, resolved through `replaceStepPlaceholders`
- [x] `typePassword` never logs the raw value
- [x] No API scenarios (none exist for this PRD — `src/helper/api/` correctly not scaffolded)
- [x] CI workflow (`ci.yml`) references `npm run test:smoke` / `test:regression`
- [x] 52/52 TC IDs referenced by comment above their scenario; 44/8 Yes/Partial split verified 1:1 against `FunctionalTestCases.xlsx`; every `@Key:` resolves to a real CSV row
