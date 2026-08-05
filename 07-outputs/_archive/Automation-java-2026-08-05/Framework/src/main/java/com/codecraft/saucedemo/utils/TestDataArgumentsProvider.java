package com.codecraft.saucedemo.utils;

import com.codecraft.saucedemo.annotations.TestDataSource;
import org.testng.IRetryAnalyzer;

import java.lang.reflect.Method;
import java.util.Map;

/**
 * Resolves a method's {@code @TestDataSource} annotation into a
 * {@code Map<String,String>} argument. Invoked from within each test method
 * (TestNG DataProvider-free — matching the reference framework's convention of
 * resolving data explicitly rather than via {@code @DataProvider} indirection).
 */
public final class TestDataArgumentsProvider {

    private TestDataArgumentsProvider() {
    }

    public static Map<String, String> resolve(Method testMethod) {
        TestDataSource source = testMethod.getAnnotation(TestDataSource.class);
        if (source == null) {
            throw new IllegalStateException("No @TestDataSource on method: " + testMethod.getName());
        }
        if (!"csv".equalsIgnoreCase(source.type())) {
            throw new UnsupportedOperationException("Only type=csv is currently supported: " + source.type());
        }
        return CSVLoader.loadRowByKey(source.value(), source.key());
    }
}
