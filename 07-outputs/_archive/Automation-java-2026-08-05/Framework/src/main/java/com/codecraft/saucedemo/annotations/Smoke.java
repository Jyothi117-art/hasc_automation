package com.codecraft.saucedemo.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a test method as part of the Smoke suite.
 * Mapped to the TestNG "smoke" group by {@link com.codecraft.saucedemo.listeners.WebAnnotationTransformer}.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Smoke {
}
