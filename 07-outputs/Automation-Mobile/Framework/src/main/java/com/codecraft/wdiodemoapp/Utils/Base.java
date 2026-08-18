package com.codecraft.wdiodemoapp.Utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class Base extends DriverFactory {

    // Deliberately an instance field re-read via the constructor on every `new XPage()` call
    // (each Page object is freshly constructed per Pages.XPage() call) rather than a static
    // field initialized once — a static field here would freeze onto whichever Appium session
    // was live the first time this class loaded in the JVM, going stale the moment that first
    // per-test session is quit (real bug found and fixed during live-app test execution: caused
    // NoSuchSessionException on any Page method that calls `driver.findElement(...)` directly).
    public AppiumDriver driver;

    public Base() {
        this.driver = getDriverForFramework();
    }

    public long waitTime = 20;
    public static final Logger logger = LogManager.getLogger(Base.class.getName());

    public boolean isElementVisible(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void waitUntilElementIsVisible(WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(waitTime))
                .until(ExpectedConditions.visibilityOf(element));
    }

    public void waitUntilElementIsClickable(WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(waitTime))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    public void hideKeyboard() {
        try {
            ((AndroidDriver) driver).hideKeyboard();
        } catch (Exception e) {
            logger.debug("Keyboard already hidden or not present");
        }
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Performs a single-finger swipe from (startX,startY) to (endX,endY). */
    public void swipe(int startX, int startY, int endX, int endY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 0);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new Pause(finger, Duration.ofMillis(150)));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(400), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    /** Drags fromElement's center onto toElement's center. */
    public void dragAndDrop(WebElement fromElement, WebElement toElement) {
        Point from = centerOf(fromElement);
        Point to = centerOf(toElement);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence drag = new Sequence(finger, 0);
        drag.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), from.getX(), from.getY()));
        drag.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        drag.addAction(new Pause(finger, Duration.ofMillis(300)));
        drag.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(),
                from.getX() + (to.getX() - from.getX()) / 2, from.getY() + (to.getY() - from.getY()) / 2));
        drag.addAction(finger.createPointerMove(Duration.ofMillis(400), PointerInput.Origin.viewport(), to.getX(), to.getY()));
        drag.addAction(new Pause(finger, Duration.ofMillis(300)));
        drag.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(drag));
    }

    private Point centerOf(WebElement element) {
        Point location = element.getLocation();
        org.openqa.selenium.Dimension size = element.getSize();
        return new Point(location.getX() + size.getWidth() / 2, location.getY() + size.getHeight() / 2);
    }

    public List<String> getContexts() {
        return ((AndroidDriver) driver).getContextHandles().stream().toList();
    }

    public void switchToContext(String contextName) {
        ((AndroidDriver) driver).context(contextName);
    }

    public String generateRandomEmail() {
        return "cc" + System.currentTimeMillis() + "@mailinator.com";
    }
}
