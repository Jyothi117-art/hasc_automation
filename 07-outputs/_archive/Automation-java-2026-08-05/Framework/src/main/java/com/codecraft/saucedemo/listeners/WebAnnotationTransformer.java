package com.codecraft.saucedemo.listeners;

import com.codecraft.saucedemo.annotations.Regression;
import com.codecraft.saucedemo.annotations.Smoke;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * Maps {@code @Smoke}/{@code @Regression} to TestNG groups so tests can be
 * filtered at the command line: {@code -Dgroups=smoke}.
 */
public class WebAnnotationTransformer implements IAnnotationTransformer {

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        if (testMethod == null) {
            return;
        }
        java.util.List<String> groups = new java.util.ArrayList<>(java.util.Arrays.asList(annotation.getGroups()));
        if (testMethod.isAnnotationPresent(Smoke.class)) {
            groups.add("smoke");
        }
        if (testMethod.isAnnotationPresent(Regression.class)) {
            groups.add("regression");
        }
        annotation.setGroups(groups.toArray(new String[0]));
    }
}
