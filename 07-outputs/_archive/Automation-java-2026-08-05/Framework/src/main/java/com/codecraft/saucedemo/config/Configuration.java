package com.codecraft.saucedemo.config;

import org.aeonbits.owner.Config;

/**
 * Typed configuration accessor. Per 03-standards/playwright-java-standards.md
 * "Configuration Standards" — system properties win, then the active env file,
 * then the shared default file.
 */
@Config.Sources({
        "system:properties",
        "classpath:config-${env}.properties",
        "classpath:config.properties"
})
public interface Configuration extends Config {

    @Key("env")
    @DefaultValue("prod")
    String env();

    @Key("org")
    @DefaultValue("codecraft")
    String org();

    @Key("baseUrl")
    @DefaultValue("https://www.saucedemo.com")
    String baseUrl();

    @Key("browser")
    @DefaultValue("CHROME")
    String browser();

    @Key("headless")
    @DefaultValue("true")
    boolean headless();

    @Key("runMode")
    @DefaultValue("local")
    String runMode();

    @Key("defaultTimeoutMs")
    @DefaultValue("15000")
    int defaultTimeoutMs();

    @Key("navigationTimeoutMs")
    @DefaultValue("20000")
    int navigationTimeoutMs();

    @Key("username")
    @DefaultValue("standard_user")
    String username();

    @Key("password")
    @DefaultValue("secret_sauce")
    String password();
}
