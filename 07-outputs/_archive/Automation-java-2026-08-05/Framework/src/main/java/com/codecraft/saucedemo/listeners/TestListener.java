package com.codecraft.saucedemo.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info("START  {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("PASS   {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("FAIL   {}.{} — {}", result.getTestClass().getName(), result.getMethod().getMethodName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "no exception captured");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("SKIP   {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
    }
}
