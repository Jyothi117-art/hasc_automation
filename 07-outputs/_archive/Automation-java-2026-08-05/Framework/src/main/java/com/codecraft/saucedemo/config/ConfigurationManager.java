package com.codecraft.saucedemo.config;

import org.aeonbits.owner.ConfigCache;

/**
 * Single entry point for reading configuration. Reads {@code System.getProperty("env")}
 * (default "prod" — SauceDemo has one live environment, see TestPlan.md Section 8),
 * then loads config-<env>.properties + config.properties, cached via Owner's ConfigCache.
 */
public final class ConfigurationManager {

    private ConfigurationManager() {
    }

    public static Configuration config() {
        String env = System.getProperty("env", "prod");
        System.setProperty("env", env);
        return ConfigCache.getOrCreate(Configuration.class);
    }
}
