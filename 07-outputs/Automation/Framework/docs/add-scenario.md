# How to Add a New Scenario — RanchOps Pro Automation Framework

Follow this workflow for every new automated scenario, per
`03-standards/playwright-typescript-standards.md`'s "Documentation Standards" section.

## Workflow

1. **Read the spec.** `docs/test-suites/<module>/tc-<id>-<title>.md` is the single source
   of truth — exact form field names, suggested Gherkin, test data keys, source references.
   (Created during Phase 2 generation; not present yet in this Phase 1 scaffold.)

2. **Create/extend the feature file.** Add the scenario to
   `features/<suite>/<module>.feature`, where `<suite>` is one of `smoke`, `regression`,
   `e2e`, `sanity` (folder = intent, tag = execution filter — see the standard's
   "Feature File Standards" table).

   ```gherkin
   @DataFile:resources/data/<module>data.csv @Key:<scenario_key> @smoke
   Scenario: <Business-readable scenario name>
     Given ...
     When ...
     Then ...
   ```

   - Always specify `@DataFile:` explicitly — never rely on the default fallback to
     `testdata.csv`.
   - Tag scenarios still under development with `@inprogress`.
   - Tag scenarios that require a pre-authenticated session with `@authenticated`.

3. **Create/update the Page Object.** `src/pages/<module>.page.ts`, extending
   `src/pages/base.page.ts`. Before writing a module's Page Object for the first time,
   perform Live DOM Verification (`03-standards/locator-standards.md`) and save the
   snapshot to `docs/dom-snapshots/<module>.json`. Sections in order: Locators →
   Validations → Actions. Action methods route through `this.withHeal(...)`, passing a
   human-readable hint; validation/`assert*` methods never do.

4. **Write step definitions.** `src/steps/<module>.steps.ts`. Type `this` as
   `ScenarioContext`, access page objects only via lazy getters, keep steps thin.

5. **Add test data.** Append a row to `resources/data/<module>data.csv` (pipe-delimited),
   keyed by the `@Key:` tag used in step 2. Never add new rows to `testdata.csv`
   (legacy/shared only). Reference passwords by key via `passwordResolver.ts` — never
   inline a real/placeholder-looking password in the CSV itself.

6. **Register the Page Object on `ScenarioContext`.** Add the import and lazy getter to
   `src/utils/ScenarioContext.ts` (see the commented example already in that file).

7. **Update `docs/test-suites/<module>/index.md`.** Mark the TC's automation status.

8. **Update `docs/test-suites/index.md`.** Update the module's row in the global KPI table.

9. **Update `docs/test-coverage.md`.** Register the new scenario row.

10. **Lint and format.** Run `npm run lint` and `npm run format:check` before committing.

## Reminders

- No locators inline in feature or step files — page objects only.
- No hardcoded waits (`waitForTimeout`) — use Playwright's built-in auto-waiting or
  `page.waitForResponse(...)`.
- No hardcoded credentials.
- Every new scenario maps to a documented Test Case ID.
