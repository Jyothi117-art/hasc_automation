package com.codecraft.saucedemo.utils;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

/**
 * Centralized hard + thread-safe soft assertions over TestNG Assert/SoftAssert.
 * Per playwright-java-standards.md "AI Generation Compliance" — never call
 * TestNG Assert/SoftAssert directly from a test or page object.
 */
public final class AssertionUtil {

    private static final ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);

    private AssertionUtil() {
    }

    public static void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    public static void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    public static void assertEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    public static void softAssertTrue(boolean condition, String message) {
        softAssert.get().assertTrue(condition, message);
    }

    public static void softAssertFalse(boolean condition, String message) {
        softAssert.get().assertFalse(condition, message);
    }

    public static void softAssertEquals(Object actual, Object expected, String message) {
        softAssert.get().assertEquals(actual, expected, message);
    }

    public static void assertAll() {
        try {
            softAssert.get().assertAll();
        } finally {
            softAssert.remove();
        }
    }
}
