package com.codecraft.saucedemo.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a test method as part of the Regression suite.
 * Mapped to the TestNG "regression" group by {@link com.codecraft.saucedemo.listeners.WebAnnotationTransformer}.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Regression {
}
