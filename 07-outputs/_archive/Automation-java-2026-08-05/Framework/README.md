# SauceDemo — Playwright Java Automation Framework

Playwright for Java + TestNG + Maven, generated per `03-standards/playwright-java-standards.md` by the QA-AI-Framework **Playwright Automation Orchestrator** (Mode A — new framework, Stack Language = Java).

Target application: **SauceDemo (Swag Labs)** — https://www.saucedemo.com/, a live public reference app. Locators used throughout are the **real, documented selectors** from `07-outputs/RequirementAnalysis/RequirementAnalysis.md` §12 — no placeholders.

## Folder Layout

This project intentionally splits module-specific artifacts out of the Maven module root, per the orchestrator's Mode A output table:

```
Framework/                      <- this Maven module (pom.xml lives here)
  src/main/java/com/codecraft/saucedemo/     framework infrastructure (base, config, core, browser, listeners, reports, utils, annotations)
  src/test/java/com/codecraft/saucedemo/pages/PageFactory.java   generic reflection-based page accessor
  src/test/resources/testdata/*.csv          test data, keyed by @TestDataSource
  config/testng_config.xml                   TestNG suite definition
../PageObjects/com/codecraft/saucedemo/pages/web/<module>/<Module>Page.java   one Page Object per module
../Scripts/com/codecraft/saucedemo/tests/<module>/<Module>Test.java          one TestNG test class per module
```

`../PageObjects` and `../Scripts` are added as **additional Maven test source roots** via `build-helper-maven-plugin` in `pom.xml` — `mvn test` from this directory compiles and runs all three trees together as a single test-classes output. This is what makes the orchestrator's specified sibling-folder layout (`07-outputs/Automation/{Framework,PageObjects,Scripts}/`) actually buildable.

## Prerequisites

- JDK 17
- Maven 3.9+

## Setup

```bash
cd 07-outputs/Automation/Framework
mvn clean install
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install --with-deps"
```

## Run

```bash
# Full suite (all 7 modules), against the live public site
mvn clean test -Dsurefire.suiteXmlFiles=config/testng_config.xml -Denv=prod

# Only Smoke-tagged tests
mvn clean test -Dsurefire.suiteXmlFiles=config/testng_config.xml -Denv=prod -Dgroups=smoke

# Only Regression-tagged tests
mvn clean test -Dsurefire.suiteXmlFiles=config/testng_config.xml -Denv=prod -Dgroups=regression
```

Reports: `test-output/` (TestNG native + `WebEmailReport` HTML), ExtentReports output under `test-output/ExtentReport/`, logs at `logs/automation.log`.

## Adding a New Page Object

1. Create `<Module>Page.java` under `../PageObjects/com/codecraft/saucedemo/pages/web/<module>/`, extending `BasePage`.
2. Add a static accessor to `src/test/java/com/codecraft/saucedemo/pages/PageFactory.java`:
   ```java
   public static <Module>Page <module>Page() {
       return getPage(<Module>Page.class);
   }
   ```

## Adding a New Test Class

1. Create `<Module>Test.java` under `../Scripts/com/codecraft/saucedemo/tests/<module>/`, extending `BaseTest`, annotated `@Listeners({WebAnnotationTransformer.class})`.
2. Register it in `config/testng_config.xml` with a new `<test>` block.

## Known Blockers / Things to Verify

- **`problem_user` conflict** (`InventoryTest#problemUserImagesAreBroken`, `CartTest#problemUserRemoveButtonBehavior`, `CheckoutTest#problemUserLastNameFieldMayFail`): the two source PRDs disagree on this persona's exact defect (see `GapAnalysis.md` Conflicting Requirements). These tests are `@Test(enabled = false)` with a `// TODO` pending live confirmation.
- **`error_user`'s errors are documented as "random"** — non-deterministic, kept as `@Test(enabled = false)` observational tests.
- **`LoginTest#sessionAutoExpiresAfterTenMinutes`**: a real 10-minute wait is impractical for CI — `@Test(enabled = false)`.
- **`MenuTest#aboutNavigatesAway`**: destination undocumented in either source PRD — `@Test(enabled = false)`.
- Checkout error text and tax formula are undocumented — assertions check structure (error visible, grand total = item total + tax) rather than exact strings/values.
