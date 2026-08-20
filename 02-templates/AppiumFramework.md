# Appium Java Automation Framework Template

> **Reference implementation:** `/Users/ostan/Documents/Automation/Mobile_App_Automation_Template`
> All generated frameworks must replicate this structure exactly unless the user specifies otherwise.

---

## Framework Identity

| Property | Value |
|---|---|
| Language | Java 14 |
| Test Framework | TestNG 7.7.0 |
| Build | Maven |
| Appium Client | io.appium:java-client 8.3.0 |
| Selenium | org.seleniumhq.selenium:selenium-java 4.7.1 |
| Reporting | Allure 2.13.2 |
| Logging | Log4j2 2.13.0 |
| Flutter Support | Kotlin 1.3.41 (optional) |

---

## pom.xml — Key Sections

### Properties

```xml
<properties>
    <defaultSuiteFiles>src/test/java/com/<org>/<product>/CC_TestNG.xml</defaultSuiteFiles>
    <suiteFile>${defaultSuiteFiles}</suiteFile>
    <maven.compiler.release>14</maven.compiler.release>
    <jdk.source.version>14</jdk.source.version>
    <jdk.target.version>14</jdk.target.version>
    <skipTests>false</skipTests>
    <allure.version>2.13.2</allure.version>
    <testng.version>7.7.0</testng.version>
    <aspectj.version>1.9.7</aspectj.version>
    <java.client.appium>8.3.0</java.client.appium>
    <selenium.version>4.7.1</selenium.version>
    <kotlin.version>1.3.41</kotlin.version>
    <allure.results.directory>target/allure-results</allure.results.directory>
    <allure.report.directory>target/allure-reports</allure.report.directory>
</properties>
```

### Maven Profiles

```xml
<profiles>
    <profile>
        <id>android</id>
        <activation><activeByDefault>true</activeByDefault></activation>
        <properties>
            <RunOn.value>ANDROID_APP</RunOn.value>
            <Context.value>NATIVE</Context.value>
            <Setup.value>Local</Setup.value>
        </properties>
    </profile>
    <profile>
        <id>iOS</id>
        <properties>
            <RunOn.value>iOS_APP</RunOn.value>
            <Context.value>NATIVE</Context.value>
            <Setup.value>Local</Setup.value>
        </properties>
    </profile>
    <profile>
        <id>bsAndroid</id>
        <properties>
            <RunOn.value>ANDROID_APP</RunOn.value>
            <Context.value>NATIVE</Context.value>
            <Setup.value>BrowserStack</Setup.value>
        </properties>
    </profile>
    <profile>
        <id>bsiOS</id>
        <properties>
            <RunOn.value>iOS_APP</RunOn.value>
            <Context.value>NATIVE</Context.value>
            <Setup.value>BrowserStack</Setup.value>
        </properties>
    </profile>
</profiles>
```

> **Flutter projects:** Set `<Context.value>FLUTTER</Context.value>` in each profile when the app is built with Flutter.

### Core Dependencies

```xml
<!-- Appium -->
<dependency>
    <groupId>io.appium</groupId>
    <artifactId>java-client</artifactId>
    <version>${java.client.appium}</version>
</dependency>
<!-- Selenium -->
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>${selenium.version}</version>
</dependency>
<!-- TestNG -->
<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>${testng.version}</version>
</dependency>
<!-- Allure -->
<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-maven</artifactId>
    <version>2.12.0</version>
</dependency>
<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-attachments</artifactId>
    <version>2.20.1</version>
</dependency>
<!-- Logging -->
<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-core</artifactId>
    <version>2.13.0</version>
</dependency>
<!-- JSON -->
<dependency>
    <groupId>com.googlecode.json-simple</groupId>
    <artifactId>json-simple</artifactId>
    <version>1.1.1</version>
</dependency>
<!-- HTTP -->
<dependency>
    <groupId>com.squareup.okhttp3</groupId>
    <artifactId>okhttp</artifactId>
    <version>4.2.0</version>
</dependency>
<!-- Utilities -->
<dependency>
    <groupId>org.apache.commons</groupId>
    <artifactId>commons-collections4</artifactId>
    <version>4.4</version>
</dependency>
<!-- Kotlin (only for Flutter projects) -->
<dependency>
    <groupId>org.jetbrains.kotlin</groupId>
    <artifactId>kotlin-stdlib-jdk8</artifactId>
    <version>${kotlin.version}</version>
</dependency>
<!-- Javassist (for TestNG priority interceptor) -->
<dependency>
    <groupId>javassist</groupId>
    <artifactId>javassist</artifactId>
    <version>3.12.1.GA</version>
</dependency>
```

---

## Source Files to Generate

### `src/main/java/com/<org>/<product>/utils/DriverFactory.java`

> **Naming convention:** every package-level folder under `com.<org>.<product>` is **flatcase** (all-lowercase, no separators — `utils`, `annotations`, `pageobjects`, `pageobjects/<modulename>`, `<modulename>tests`, `framework`, `testng`). Only `.java` file names and class names stay PascalCase (`DriverFactory.java`, `class DriverFactory`). This was a deliberate, live-verified correction — see `03-standards/appium-java-standards.md`'s Naming Conventions section.

```java
package com.<org>.<product>.utils;
import io.appium.java_client.AppiumDriver;

public class DriverFactory {
    public static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static AppiumDriver getDriverForFramework() { return driver.get(); }
    public static void setDriverForFramework(AppiumDriver localdriver) { driver.set(localdriver); }
}
```

---

### `src/main/java/com/<org>/<product>/utils/Base.java`

Extends `DriverFactory`. Contains:
- `public static AppiumDriver driver = getDriverForFramework()`
- `isElementVisible(WebElement)` — try/catch, returns boolean
- `waitUntilElementIsVisible(WebElement)` — WebDriverWait 90s
- `waitForElementToBeInvisible(WebElement)`
- `waitUntilElementHasText(WebElement, String)`
- `isAndroid()` — reads `RUN_ON` from config.properties
- `hideKeyboard()` — platform-aware (iOS: click AccessibilityId "Done", Android: hideKeyboard())
- `tapByCoordinates(int x, int y)` — TouchAction
- `swipeFromElementToElement(WebElement from, WebElement to)` — TouchAction press+move+release
- `navigateBack()`, `navigateRefresh()`
- `sleep(long)`, `sleep(int)`
- `minimizeApplicationAndRestore(int time)`
- `checkOS()` — returns adb path for Windows/Linux, null for Mac
- `generateRandomString(int)`, `generateAlphaNumericString(int)`, `generateRandomMobileNumber()`, `generateRandomEmail()`, `generateRandomNumber()`
- `executeCommand(String[])`, `turnOffWifi()`, `turnOnWifi()`

---

### `src/main/java/com/<org>/<product>/utils/Object_Base.java`

```java
public class Object_Base {
    public long wait = 10;
    public Object_Base(AppiumDriver driver) {
        FieldDecorator fieldDecorator = new AppiumFieldDecorator(driver, Duration.ofSeconds(wait));
        PageFactory.initElements(fieldDecorator, this);
    }
}
```

---

### `src/main/java/com/<org>/<product>/utils/InitiateDriver.java`

Singleton. `createDriver()` method:
1. Reads `config.properties` → `SETUP`, `RUN_ON`, `CONTEXT`, `ENV`
2. If `SETUP=BrowserStack`: reads `device_conf.json`, builds BrowserStack capabilities
3. If `SETUP=Local`:
   - Calls `DeviceConfig.getInstance().getDeviceID(runON)`
   - Calls `DeviceConfig.getInstance().getDeviceName(runON)`
   - Calls `DeviceConfig.getInstance().getPlatformVersion(runON)`
4. Sets `automationName` based on CONTEXT:
   - `FLUTTER` → `"FLUTTER"`
   - Android → `"UiAutomator2"`
   - iOS → `"XCUITest"`
5. Creates `AndroidDriver` or `IOSDriver` accordingly
6. Exposes `getAppiumDriver()` to return the created driver

---

### `src/main/java/com/<org>/<product>/utils/DeviceConfig.java`

Singleton. Methods:
- `getDeviceID(String runON)` — routes to `getAndroidUDID()` or `getiOSUDID()`
- `getPlatformVersion(String runON)` — routes to `getAndroidOsversion()` or `getiOSPlatformVersion()`
- `getDeviceName(String runON)` — routes to `getAndroidDeviceName()` or `getiOSDeviceName()`
- Private methods use `adb devices`, `adb devices -l`, `adb shell getprop ro.build.version.release` for Android
- Private methods use `idevice_id -l`, `idevicename` for iOS

---

### `src/main/java/com/<org>/<product>/utils/AppiumServer.java`

Singleton. `init()` method:
- Calls `dependencyCheck()` to verify Node.js, Carthage (macOS), Appium JS path
- Builds `AppiumDriverLocalService` for Mac or Windows
- `tearDown()` stops the server

---

### `src/main/java/com/<org>/<product>/utils/PropertyReader.java`

Singleton. Methods:
- `getPropValues(String fileName)` → `HashMap<String,String>` — reads from `src/main/resources/`
- `getPropValues(String fileName, String key)` → `String` — reads single key

---

### `src/main/java/com/<org>/<product>/Pages.java`

```java
public class Pages {
    private static <T extends FlutterBase> T getPage(Class<T> pageType) {
        try { return pageType.newInstance(); }
        catch (Exception e) { throw new RuntimeException(e); }
    }
    // One static method per page:
    public static <ModuleName>Page <ModuleName>Page() { return getPage(<ModuleName>Page.class); }
}
```

---

### Page Action Class Pattern

```java
package com.<org>.<product>.pageobjects.<modulename>;
import com.<org>.<product>.utils.FlutterBase; // or Base for NATIVE
import com.<org>.<product>.utils.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class <ModuleName>Page extends FlutterBase {
    private <ModuleName>PageObjectRepository repo;
    private static final Logger logger = LogManager.getLogger(<ModuleName>Page.class.getName());

    public <ModuleName>Page() {
        super(DriverFactory.getDriverForFramework());
        repo = new <ModuleName>PageObjectRepository(driver);
    }
    // Business action methods only
}
```

---

### Page Object Repository Pattern — Flutter

```java
package com.<org>.<product>.pageobjects.<modulename>;
import com.<org>.<product>.utils.DriverFactory;
import com.<org>.<product>.utils.kotlin.FlutterFinder;
import com.<org>.<product>.utils.kotlin.finder.FlutterElement;
import io.appium.java_client.AppiumDriver;

public class <ModuleName>PageObjectRepository {
    public AppiumDriver driver;
    public FlutterFinder find;

    public <ModuleName>PageObjectRepository(AppiumDriver driver) {
        this.driver = driver;
        this.find = new FlutterFinder(this.driver);
    }
    // Locators using find.bySemanticsLabel(), find.text(), find.byValueKey(), etc.
    protected FlutterElement <elementName> = find.bySemanticsLabel("<semanticsKey>");
}
```

### Page Object Repository Pattern — Native

```java
package com.<org>.<product>.pageobjects.<modulename>;
import com.<org>.<product>.utils.Object_Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class <ModuleName>PageObjectRepository extends Object_Base {
    public <ModuleName>PageObjectRepository(AppiumDriver driver) { super(driver); }
    
    @AndroidFindBy(accessibility = "<android-key>")
    @iOSXCUITFindBy(accessibility = "<ios-key>")
    public WebElement <elementName>;
}
```

---

### TestNG Listeners (`src/test/.../testng/`)

| Class | Implements | Responsibility |
|---|---|---|
| `INewListener` | Interface combining `IMethodInterceptor`, `IAnnotationTransformer`, `ITestListener` | Marker interface |
| `TestListener` | `INewListener` extends `TestBase` | Screenshots on failure (Allure `@Attachment`), text logs, test lifecycle logs |
| `RetryAnalyzer` | `IRetryAnalyzer` | Configurable retry count (default 1) |
| `PriorityInterceptor` | `IMethodInterceptor` | Orders test methods by source line number via Javassist |
| `EventListener` | `WebDriverEventListener` | Optional WebDriver event logging |
| `SuiteCreationListener` | `ISuiteListener` | Suite-level events |
| `TestAnnotation` | `IAnnotationTransformer` | Annotation transformation |
| `EmailableTestNGReport` | `IReporter` | HTML emailable report |

---

### `src/test/.../framework/TestBase.java`

Extends `DriverFactory`. Lifecycle:
- `@BeforeSuite`: logging init
- `@BeforeTest`: creates driver via `InitiateDriver.getInstance().createDriver()`, calls `setDriverForFramework()`; handles parallel vs concurrent via `context.getCurrentXmlTest().getSuite().getParallel()`
- `@AfterTest`: quits driver if `parallel=Parallel`
- `@AfterSuite`: quits driver if not parallel

Reads: `config.properties`, `credentials.properties`

---

### Test Class Pattern

```java
package com.<org>.<product>.<modulename>tests;
import com.<org>.<product>.Pages;
import com.<org>.<product>.framework.TestBase;
import com.<org>.<product>.utils.PropertyReader;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class <ModuleName>Tests extends TestBase {

    @Test(testName = "<TestName>", description = "<JIRA-ID>", groups = {"smoke"})
    @Description("<Description>")
    @Epic("<Epic>")
    @Feature("<Feature>")
    public void verify<Action>() {
        try {
            // Test steps using Pages registry
            Pages.<ModuleName>Page().<action>();
        } catch (Exception e) {
            logger.error("Exception occurred", e);
            Assert.fail("<Failure message>: " + e.getMessage());
        }
    }
}
```

---

### `src/main/resources/config.properties`

```properties
AppPath=<absolute_path_to_app_without_extension>
AndroidAppPackage=<package.name>
AndroidAppActivity=<package.name.MainActivity>
BundleId=<com.example.app>
TestName=<ProjectName> Tests
ReportTitle=<ProjectName> Test Report
RUN_ON=${RunOn.value}
CONTEXT=${Context.value}
ENV=<dev|integration|uat|preprod|prod>
SETUP=${Setup.value}
BROWSER=Chrome
PROXY=false
URL=http://127.0.0.1:4444/wd/hub
SeverAddress=http://0.0.0.0:4723
```

### `src/main/resources/credentials.properties`

```properties
email=<test_email>
password=<test_password>
```

### `src/main/resources/device_conf.json`

```json
{
  "server": "hub-cloud.browserstack.com",
  "user": "<bs_username>",
  "key": "<bs_access_key>",
  "capabilities": {
    "name": "<ProjectName> Tests",
    "browserstack.debug": true,
    "AndroidID": "",
    "iOSID": ""
  },
  "environments": {
    "samsung_s10(9.0)": {
      "device": "Samsung Galaxy S10",
      "os": "9.0",
      "runon": "ANDROID_APP",
      "deviceid": ""
    }
  }
}
```

---

### `CC_TestNG.xml`

```xml
<!DOCTYPE suite SYSTEM "http://testng.org/testng-1.0.dtd">
<suite name="<ProjectName>RegressionSuite" parallel="tests" thread-count="2" verbose="2">
    <listeners>
        <listener class-name="com.<org>.<product>.testng.TestListener"/>
    </listeners>
    <test name="<ModuleName>Tests" preserve-order="true">
        <classes>
            <class name="com.<org>.<product>.<modulename>tests.<ModuleName>Tests"/>
        </classes>
    </test>
</suite>
```

---

### `Log4j2.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<Configuration status="WARN">
    <Appenders>
        <Console name="Console" target="SYSTEM_OUT">
            <PatternLayout pattern="%d{HH:mm:ss.SSS} [%t] %-5level %logger{36} - %msg%n"/>
        </Console>
        <File name="FileAppender" fileName="logs/automation.log" append="true">
            <PatternLayout pattern="%d{yyyy-MM-dd HH:mm:ss} %-5level %logger{36} - %msg%n"/>
        </File>
    </Appenders>
    <Loggers>
        <Root level="debug">
            <AppenderRef ref="Console"/>
            <AppenderRef ref="FileAppender"/>
        </Root>
    </Loggers>
</Configuration>
```

---

### `Jenkinsfile`

```groovy
pipeline {
    agent any
    parameters {
        choice(name: 'DEVICE', choices: ['android', 'iOS', 'bsAndroid', 'bsiOS'], description: 'Target device platform')
        choice(name: 'ENV', choices: ['dev', 'integration', 'uat', 'preprod', 'prod'], description: 'Test environment')
        string(name: 'SUITE', defaultValue: '', description: 'Override TestNG XML suite (optional)')
    }
    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Test') {
            steps {
                script {
                    def suiteArg = params.SUITE ? "-DsuiteFile=${params.SUITE}" : ''
                    sh "mvn clean test -Ddevice=${params.DEVICE} -Denv=${params.ENV} ${suiteArg}"
                }
            }
        }
        stage('Allure Report') {
            steps { allure includeProperties: false, jdk: '', results: [[path: 'target/allure-results']] }
        }
    }
    post {
        always {
            archiveArtifacts artifacts: 'target/surefire-reports/**', allowEmptyArchive: true
            archiveArtifacts artifacts: 'Screenshots/**', allowEmptyArchive: true
        }
    }
}
```

---

### `.gitignore`

```
target/
out/
.idea/
*.class
*.iml
Screenshots/
logs/
allure-results/
allure-reports/
test-output/
.DS_Store
```
