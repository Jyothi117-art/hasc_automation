# Appium Java Automation Standards

## Stack

- **Language:** Java 14+
- **Test Framework:** TestNG 7.x
- **Build Tool:** Maven
- **Appium Client:** io.appium:java-client 8.x
- **Selenium:** org.seleniumhq.selenium:selenium-java 4.x
- **Reporting:** Allure 2.x (primary), TestNG HTML Listener (secondary)
- **Logging:** Log4j2
- **Utilities:** Apache Commons Lang3, OkHttp3, JSON Simple
- **Flutter Support:** Kotlin-based FlutterFinder (optional, when CONTEXT=FLUTTER)

---

## Project Structure

```
<project-root>/
├── pom.xml
├── Jenkinsfile
├── ReadMe.md
├── .gitignore
├── src/
│   ├── main/
│   │   ├── java/com/<org>/<product>/
│   │   │   ├── Pages.java                        ← Central page registry
│   │   │   ├── Utils/
│   │   │   │   ├── DriverFactory.java             ← ThreadLocal<AppiumDriver>
│   │   │   │   ├── InitiateDriver.java            ← Driver creation (Local/BrowserStack)
│   │   │   │   ├── Base.java                     ← Extends DriverFactory, common mobile actions
│   │   │   │   ├── FlutterBase.java              ← Flutter-specific gestures and waits
│   │   │   │   ├── Object_Base.java              ← AppiumFieldDecorator page factory base
│   │   │   │   ├── DeviceConfig.java             ← ADB/idevice_id UDID/OS version detection
│   │   │   │   ├── AppiumServer.java             ← Programmatic Appium server management
│   │   │   │   ├── PropertyReader.java           ← .properties file reader (singleton)
│   │   │   │   ├── ReadJson.java                 ← JSON test data loader
│   │   │   │   ├── ReusuableUtility.java         ← Common utility methods
│   │   │   │   ├── Stream.java                   ← Stream utilities
│   │   │   │   ├── Direction.java                ← Enum: UP, DOWN, LEFT, RIGHT
│   │   │   │   ├── APIBase.java                  ← REST API helpers (OkHttp3)
│   │   │   │   ├── MailApi/
│   │   │   │   │   ├── Gmail.java
│   │   │   │   │   ├── Mailcc.java
│   │   │   │   │   └── Mailinator.java
│   │   │   │   └── kotlin/
│   │   │   │       ├── FlutterFinder.kt
│   │   │   │       └── finder/
│   │   │   │           ├── FlutterElement.kt
│   │   │   │           ├── text.kt
│   │   │   │           ├── bySemanticsLabel.kt
│   │   │   │           ├── byValueKey.kt
│   │   │   │           ├── byType.kt
│   │   │   │           ├── byButton.kt
│   │   │   │           ├── byTooltip.kt
│   │   │   │           ├── ancestor.kt
│   │   │   │           ├── descendant.kt
│   │   │   │           ├── pageback.kt
│   │   │   │           └── serializer.kt
│   │   │   └── <ModuleName>/
│   │   │       ├── <ModuleName>Page.java         ← Page action class (extends FlutterBase or Base)
│   │   │       └── <ModuleName>PageObjectRepository.java  ← Locators only
│   │   └── resources/
│   │       ├── config.properties
│   │       ├── credentials.properties
│   │       ├── device_conf.json
│   │       ├── Log4j2.xml
│   │       ├── SampleTestData.json
│   │       ├── testrail.properties
│   │       └── zephyr.properties
│   └── test/
│       ├── java/com/<org>/<product>/
│       │   ├── FrameWork/
│       │   │   └── TestBase.java                 ← @BeforeSuite/@BeforeTest/@AfterTest/@AfterSuite
│       │   ├── TestNG/
│       │   │   ├── TestListener.java
│       │   │   ├── RetryAnalyzer.java
│       │   │   ├── EventListener.java
│       │   │   ├── INewListener.java
│       │   │   ├── PriorityInterceptor.java
│       │   │   ├── SuiteCreationListener.java
│       │   │   ├── TestAnnotation.java
│       │   │   └── EmailableTestNGReport.java
│       │   └── <ModuleName>Tests/
│       │       └── <ModuleName>Tests.java        ← extends TestBase, uses Pages.<Module>()
│       └── java/com/<org>/<product>/
│           ├── CC_TestNG.xml                     ← Full regression suite
│           └── CC_Sample_TestNG.xml              ← Smoke/sample suite
```

---

## Execution Modes (Maven Profiles)

| Profile ID | `-Ddevice=` | `RUN_ON` | `SETUP` |
|---|---|---|---|
| `android` (default) | `android` | `ANDROID_APP` | `Local` |
| `iOS` | `iOS` | `iOS_APP` | `Local` |
| `bsAndroid` | `bsAndroid` | `ANDROID_APP` | `BrowserStack` |
| `bsiOS` | `bsiOS` | `iOS_APP` | `BrowserStack` |

- `CONTEXT`: `NATIVE` (standard Appium) or `FLUTTER` (Flutter driver via Kotlin FlutterFinder)
- Run command: `mvn clean test -Ddevice=android` or `mvn clean test -Ddevice=iOS`

---

## Driver Management

- Use `DriverFactory` with `ThreadLocal<AppiumDriver>` for thread-safe parallel execution.
- `InitiateDriver` is a singleton (`getInstance()`) that reads `config.properties` and creates `AndroidDriver` or `IOSDriver` based on `RUN_ON`.
- `TestBase.setup()` calls `InitiateDriver.getInstance().createDriver()` then `setDriverForFramework(...)`.
- Never instantiate `AppiumDriver` directly in test or page classes — always call `DriverFactory.getDriverForFramework()`.

---

## Live UI Hierarchy Verification

See `03-standards/locator-standards.md`'s "Live DOM Verification" section for the full rationale and cross-stack process — this section covers only this stack's mechanics. There is no browser DOM in a native mobile app; the equivalent artifact is the UI element hierarchy Appium already exposes via `driver.getPageSource()`. This is the same primitive the Appium MCP Server's "Get Page Source" tool wraps for AI-driven exploration (see the `appium-mcp`/`@gavrix/appium-mcp` reference workflow: start session → launch app → capture page source/screenshot per screen → extract selectors) — this framework does the same thing directly via the Appium Java client, since the deliverable is a self-contained Maven/TestNG project, not an MCP-tool-driven session.

### Prerequisite — this cannot run without a real app to launch

Unlike a web base URL, `AppPath` (APK/IPA) or an installed app's `AndroidAppPackage`+`AndroidAppActivity`/`BundleId` is almost never available from a PRD by default. **This information must be collected during Step 2/3 of `MasterQAOrchestrator/AppiumAutomationOrchestrator.md` — before any scaffolding — not deferred to a post-generation "edit config.properties" instruction.** If it isn't provided by the user and isn't documented anywhere in `RequirementAnalysis.md`, stop and ask; there is no default, no placeholder, and no way to guess a binary's location or an installed package's identifier.

### Process

1. **Start a real Appium session** against a running emulator/simulator or connected device, using the confirmed `AppPath`/`AndroidAppPackage`+`AndroidAppActivity`/`BundleId` from the prerequisite step, and launch the app.
2. **Navigate to the module's screen** — performing whatever setup flow is required (e.g., logging in first, using credentials confirmed per `locator-standards.md`'s prerequisite step and the already-verified locators from a prior, already-verified module — verify modules in dependency order, e.g. splash/login before anything gated behind it, exactly as for web).
3. **Capture the UI hierarchy**: call `driver.getPageSource()` and parse the returned XML into a candidate list:

```java
String pageSourceXml = driver.getPageSource();
DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
Document doc = builder.parse(new InputSource(new StringReader(pageSourceXml)));
NodeList nodes = doc.getElementsByTagName("*");
List<Map<String, String>> candidates = new ArrayList<>();
for (int i = 0; i < nodes.getLength(); i++) {
    Element el = (Element) nodes.item(i);
    Map<String, String> candidate = new LinkedHashMap<>();
    candidate.put("class", el.getAttribute("class"));
    candidate.put("resourceId", el.getAttribute("resource-id"));   // Android
    candidate.put("contentDesc", el.getAttribute("content-desc")); // Android accessibility id
    candidate.put("text", el.getAttribute("text"));                // Android
    candidate.put("name", el.getAttribute("name"));                // iOS accessibility id
    candidate.put("label", el.getAttribute("label"));              // iOS
    candidate.put("value", el.getAttribute("value"));              // iOS
    candidate.put("type", el.getAttribute("type"));                // iOS element type
    candidate.put("clickable", el.getAttribute("clickable"));
    candidates.add(candidate);
}
```

Optionally also capture a screenshot (`driver.getScreenshotAs(OutputType.FILE)`) alongside the page source for the same screen — useful for the generation summary/documentation, though not required for locator matching itself.

4. **For every locator about to be written into a Page Object Repository:** if a documented value (accessibility ID, resource-id) matches a real candidate exactly, use it; if not, use the actual best-matching candidate's real value and record a discrepancy note (module, documented value, actual value, snapshot date) instead of silently substituting; if nothing plausible exists, stop and flag it as a blocking gap rather than emitting a `// TODO: Replace with actual locator` placeholder and moving on. A generated Page Object Repository should only ever contain a `TODO` placeholder when a real device/emulator session genuinely could not be established for that screen (e.g., the screen is behind a gate that couldn't be reached) — and that exception must be explained in the generation summary, not left silent.
5. **Persist both the raw XML and the parsed candidate list** to `docs/dom-snapshots/<module>.xml` and `docs/dom-snapshots/<module>.json` (relative to the project root) for traceability, mirroring the same convention used by every other stack.
6. This runs **once per module** during initial Page Object generation, not repeated on every subsequent run, per `locator-standards.md`'s process step 5.

---

## Page Object Model

### Page Action Classes

- Extend `FlutterBase` when `CONTEXT=FLUTTER`.
- Extend `Base` when `CONTEXT=NATIVE`.
- Constructor calls `super(DriverFactory.getDriverForFramework())` and instantiates the matching `PageObjectRepository`.
- Only business actions here — no raw locator references.

```java
public class LoginPage extends FlutterBase {
    private LoginPageObjectRepository lp;

    public LoginPage() {
        super(DriverFactory.getDriverForFramework());
        lp = new LoginPageObjectRepository(driver);
    }

    public void login(String email, String password) {
        waitUntillPwdFieldIsVisible();
        enterEmail(email);
        enterPassword(password);
        clickSignInButton();
    }
}
```

### Page Object Repository (Locators)

- **Native (non-Flutter):** Use `@AndroidFindBy` + `@iOSXCUITFindBy` annotations with `AppiumFieldDecorator` (via `Object_Base`).
- **Flutter:** Use `FlutterFinder.bySemanticsLabel()`, `.text()`, `.byValueKey()`, `.byType()`, etc.
- Never use raw `driver.findElement()` in repository classes.

```java
// Native example
public class LoginPageObjectRepository extends Object_Base {
    @AndroidFindBy(accessibility = "username_field")
    @iOSXCUITFindBy(accessibility = "username")
    public WebElement usernameField;
}

// Flutter example
public class LoginPageObjectRepository {
    public FlutterElement emailField = find.bySemanticsLabel("textFieldEmailAddress");
    public FlutterElement passwordField = find.bySemanticsLabel("textFieldPassword");
    public FlutterElement signInButton = find.text("Log in");
}
```

---

## Pages Registry

- `Pages.java` at the package root exposes static factory methods for all page classes.
- Test classes use `Pages.LoginPage()` — never `new LoginPage()` directly.

```java
public class Pages {
    private static <T extends FlutterBase> T getPage(Class<T> pageType) {
        try { return pageType.newInstance(); }
        catch (Exception e) { throw new RuntimeException(e); }
    }
    public static LoginPage LoginPage() { return getPage(LoginPage.class); }
}
```

---

## Test Classes

- Extend `TestBase` (which extends `DriverFactory`).
- Use `@Test`, `@Description`, `@Epic`, `@Feature` (Allure annotations).
- Read credentials from `credentials.properties` via `PropertyReader`.
- Wrap test body in try/catch; on exception call `Assert.fail(...)`.
- Use `Pages.<Module>()` to get page instances.

```java
@Test(testName = "Login", description = "TC-001", groups = {"smoke"})
@Description("Verify user can log in with valid credentials")
@Epic("Authentication")
@Feature("Login")
public void verifyLogin() {
    try {
        String user = PropertyReader.getInstance().getPropValues("credentials.properties", "email");
        String pass = PropertyReader.getInstance().getPropValues("credentials.properties", "password");
        Pages.LoginPage().login(user, pass);
    } catch (Exception e) {
        Assert.fail("Login test failed: " + e.getMessage());
    }
}
```

---

## TestNG XML Suite

- Two XMLs per project: `CC_TestNG.xml` (full regression) and `CC_Sample_TestNG.xml` (smoke/sample).
- Listeners registered: `TestListener`, `AllureTestNg`.
- Use `parallel="tests"` or `parallel="classes"` for parallel device execution.
- Default suite file: `src/test/java/com/<org>/<product>/CC_TestNG.xml`.

```xml
<!DOCTYPE suite SYSTEM "http://testng.org/testng-1.0.dtd">
<suite name="MobileRegressionSuite" parallel="tests" thread-count="2">
    <listeners>
        <listener class-name="com.<org>.<product>.TestNG.TestListener"/>
    </listeners>
    <test name="LoginTests" preserve-order="true">
        <classes>
            <class name="com.<org>.<product>.LoginTests.LoginTests"/>
        </classes>
    </test>
</suite>
```

---

## config.properties

| Key | Description |
|---|---|
| `AppPath` | Absolute path to APK/IPA (no extension) |
| `AndroidAppPackage` | Android app package name |
| `AndroidAppActivity` | Android launcher activity |
| `BundleId` | iOS bundle ID |
| `RUN_ON` | `ANDROID_APP` / `iOS_APP` (set by Maven profile) |
| `CONTEXT` | `NATIVE` / `FLUTTER` (set by Maven profile) |
| `SETUP` | `Local` / `BrowserStack` (set by Maven profile) |
| `SeverAddress` | Appium server URL (default: `http://0.0.0.0:4723`) |
| `ENV` | Environment: `dev` / `integration` / `uat` / `preprod` / `prod` |

---

## device_conf.json

- Contains BrowserStack device matrix under `"environments"`.
- Each entry has: `device`, `os`, `runon`, `deviceid`.
- `server`, `user`, `key` at root level for BrowserStack credentials.

---

## Logging

- Use `LogManager.getLogger(ClassName.class.getName())` — always Log4j2.
- Log entry at start of each public method: `logger.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " is executed")`.
- Log errors with full exception: `logger.error("Message", exception)`.
- Log4j2 config: `src/main/resources/Log4j2.xml`.

---

## Reporting

- Allure: `@Description`, `@Epic`, `@Feature`, `@Story`, `@Step` annotations on test methods.
- Screenshots on failure via `TestListener.onTestFailure()` using `@Attachment`.
- Allure results: `target/allure-results`; report: `target/allure-reports`.
- TestNG emailable report via `EmailableTestNGReport`.

---

## Gestures (FlutterBase)

| Method | Usage |
|---|---|
| `tapGesture(element)` | Flutter long tap |
| `scroll(element, Direction, point)` | Directional scroll |
| `scrollToElement(anchor, target, Direction)` | Scroll until target visible |
| `scrollIntoView(element)` | Scroll element into view |
| `DragGesture(from, to)` | Drag from one Flutter element to another |
| `isVisisble(element)` | Flutter waitFor with 5s timeout |

## Mobile Actions (Base)

| Method | Usage |
|---|---|
| `waitUntilElementIsVisible(el)` | WebDriverWait visibilityOf |
| `waitForElementToBeInvisible(el)` | Wait for element to disappear |
| `hideKeyboard()` | Platform-aware keyboard dismiss |
| `tapByCoordinates(x, y)` | TouchAction tap |
| `swipeFromElementToElement(from, to)` | Swipe gesture |
| `minimizeApplicationAndRestore(time)` | Background app for N seconds |
| `isAndroid()` | Returns true if RUN_ON contains ANDROID_APP |
| `navigateBack()` | driver.navigate().back() |

---

## Naming Conventions

| Artifact | Convention |
|---|---|
| Page action class | `<ScreenName>Page.java` (e.g., `LoginPage.java`) |
| Page object repository | `<ScreenName>PageObjectRepository.java` |
| Test class | `<ModuleName>Tests.java` |
| Test method | `verify<Action><Subject>()` (e.g., `verifyLoginWithValidCredentials()`) |
| Package (main) | `com.<org>.<product>.<ScreenName>/` |
| Package (test) | `com.<org>.<product>.<ModuleName>Tests/` |

---

## CI — Jenkins

- Parameterized `Jenkinsfile` with `DEVICE` (android/iOS/bsAndroid/bsiOS) and `ENV` parameters.
- Command: `mvn clean test -Ddevice=${DEVICE} -Denv=${ENV}`
- Post-build: Allure report generation, archive `target/surefire-reports`.

---

## Retry

- `RetryAnalyzer` registered via `TestListener.transform()` implementing `IAnnotationTransformer`.
- All test methods get retry automatically; max retry count configured in `RetryAnalyzer`.

---

## Self-Healing Locators

Every project generated for this stack must include a self-healing layer so a stale/renamed locator degrades to an automatic, logged recovery instead of an immediate hard failure. This is **mandatory scaffold**, not optional — ported from `playwright-java-standards.md`'s "Self-Healing Locators" (same scoring algorithm, same cache/log convention), adapted for the Android UI hierarchy in place of the DOM.

Unlike the Playwright-Java stack, this stack's canonical Page Object Repository pattern uses `@AndroidFindBy`-annotated fields resolved implicitly by `PageFactory`/`AppiumFieldDecorator` (see "Page Object Repository Pattern — Native" above) — there is no single wrapper object (like Playwright-Java's `PlaywrightLocator`) that every locator is constructed through, so healing cannot be baked in with zero call-site changes. Instead, healing lives in **`Base`'s action-wrapper methods**, and each Page Action class's interaction methods route through them with a short, descriptive hint string instead of calling `element.click()`/`sendKeys()` directly:

```java
// Utils/Base.java
public void clickWithHeal(WebElement element, String hint) {
    try {
        waitUntilElementIsClickable(element);
        element.click();
    } catch (RuntimeException originalError) {
        healOrRethrow(hint, originalError).click();
    }
}

public void typeWithHeal(WebElement element, String hint, String text) {
    try {
        waitUntilElementIsVisible(element);
        element.clear();
        element.sendKeys(text);
    } catch (RuntimeException originalError) {
        WebElement healed = healOrRethrow(hint, originalError);
        healed.clear();
        healed.sendKeys(text);
    }
}
```

Page Action classes call these instead of the raw wait-then-act pattern: `clickWithHeal(repo.loginButton, "Login Button")`, `typeWithHeal(repo.inputEmail, "Email Input", email)`. READ methods (`getText()`, `isDisplayed()`-style checks, assertion targets) deliberately do **not** gain this wrapping — silently healing an assertion's target risks turning a real failure into a false pass. Gesture-based interactions (swipe/drag endpoints) are also out of scope for this pass — healing a single element locator is a different problem than healing two coordinates, and the reference Playwright implementations don't address it either.

### Module: `src/main/java/.../Utils/SelfHealer.java`

```java
public final class SelfHealer {
    private static final long CACHE_TTL_MS = 60 * 60 * 1000; // 1 hour
    private static final double CONFIDENCE_THRESHOLD = 0.75;
    private static final int MAX_SNAPSHOT_ELEMENTS = 150;

    public record HealResult(boolean success, WebElement element, double confidence) {}

    public static HealResult findHealedLocator(AppiumDriver driver, String hint, Exception originalError) { /* ... */ }
}
```

Algorithm (identical scoring model to the web-stack reference implementations, Android-adapted collection/resolution):

1. **Candidate collection** — parse `driver.getPageSource()` (the UiAutomator2 XML hierarchy) with a lightweight regex element/attribute scan instead of a DOM query; keep only elements carrying at least one of `content-desc` / `resource-id` / `text` (skip pure layout containers), capped at `MAX_SNAPSHOT_ELEMENTS`.
2. **Tokenize** the hint into a lower-case word set (≥3 chars, deduped) — hint-only, matching the Playwright-Java rationale (a stable, human-readable name is already the intent behind every element).
3. **Score** each candidate by precision/recall (F1) over `content-desc` + `resource-id` (local name after the last `/`) + `text` — deliberately **excluding** the widget `class` (e.g. `android.widget.Button`): structural noise, not semantic identity, exactly like excluding CSS `class` on the web side. Bonus `+0.15` if `content-desc` directly contains a matched keyword (this app's strongest, most intentional identity signal — the Appium equivalent of `data-testid`/`aria-label`); `+0.10` for `resource-id`.
4. **Resolve** the best candidate (score ≥ `CONFIDENCE_THRESHOLD`) to a real `By`, in priority order: `content-desc` → `AppiumBy.accessibilityId` → `resource-id` → `By.id` (namespaced `pkg:id/name`) or `By.xpath("//*[@resource-id='...']")` (bare/unnamespaced — see the locator-standards.md note on `By.id` silently mis-prefixing unnamespaced resource-ids) → `text` → `By.xpath("//*[@text='...']")`.
5. **Validate** the resolved `By` actually matches something on screen right now (`driver.findElements(by)` non-empty) before trusting it.
6. **Cache** successful heals for `CACHE_TTL_MS`, keyed by `<currentActivity>|<hint>` (the closest native analogue to the web stack's `<pageUrl>|<locator>` key, since a native screen has no URL), in `healing-cache.json` at the project root (one level above `Framework/` — the shared ancestor of `Framework/PageObjects/Scripts` in the Mode A split layout, exactly like the Playwright-Java convention).
7. **Log** every successful heal to `healing-report.log` at the same location.

---

## Prohibited Patterns

- Never hard-code device UDIDs, credentials, or app paths in test or page classes.
- Never use `Thread.sleep()` as a primary wait strategy — use `WebDriverWait`.
- Never mix `FlutterBase` and `Object_Base` in the same page class.
- Never access `driver` directly in test classes — use `Pages` registry only.
- Never duplicate locators across multiple repository classes.
- Never emit a `// TODO: Replace with actual locator` placeholder when a real device/emulator session was available to verify it — see "Live UI Hierarchy Verification" above. A `TODO` is only acceptable when a session genuinely could not be established, and that exception must be explained in the generation summary.
- Never call `element.click()`/`sendKeys()` directly from a Page Action class's interaction methods — route through `Base.clickWithHeal(...)`/`typeWithHeal(...)` so self-healing applies (see "Self-Healing Locators" above). Direct calls are still correct for READ-only checks (`getText()`, visibility assertions) and gesture endpoints.
