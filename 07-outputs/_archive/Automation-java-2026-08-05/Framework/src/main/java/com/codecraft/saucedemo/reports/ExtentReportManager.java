package com.codecraft.saucedemo.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestResult;

/**
 * Static ExtentReports instance + ThreadLocal per-test node.
 * Per playwright-java-standards.md "Reporting Standards".
 */
public final class ExtentReportManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    private ExtentReportManager() {
    }

    public static synchronized void initReport() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport/SauceDemoReport.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
    }

    public static void startTest(String className, String methodName) {
        currentTest.set(extent.createTest(className + " :: " + methodName));
    }

    public static void info(String message) {
        if (currentTest.get() != null) {
            currentTest.get().info(message);
        }
    }

    public static void pass(String message) {
        if (currentTest.get() != null) {
            currentTest.get().pass(message);
        }
    }

    public static void fail(String message) {
        if (currentTest.get() != null) {
            currentTest.get().fail(message);
        }
    }

    public static void endTest(ITestResult result) {
        if (currentTest.get() == null) {
            return;
        }
        switch (result.getStatus()) {
            case ITestResult.SUCCESS -> currentTest.get().pass("Test passed");
            case ITestResult.FAILURE -> currentTest.get().fail(result.getThrowable());
            case ITestResult.SKIP -> currentTest.get().skip("Test skipped");
            default -> { /* no-op */ }
        }
        currentTest.remove();
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
