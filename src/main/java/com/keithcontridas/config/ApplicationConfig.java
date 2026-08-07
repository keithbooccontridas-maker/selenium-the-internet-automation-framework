package com.keithcontridas.config;

import org.aeonbits.owner.Config;

/**
 * Configuration interface for managing application settings using OWNER pattern.
 * Supports multiple environments (dev, qa, staging, production).
 * Properties are loaded from config.properties files.
 *
 * Industry Best Practice: Uses the OWNER library for type-safe, singleton configuration management.
 * This pattern is used by enterprise frameworks like Selenium Grid, Appium, and RestAssured.
 */
@Config.Sources({
        "file:src/main/resources/config/config.properties",
        "file:src/main/resources/config/config-${environment}.properties"
})
public interface ApplicationConfig extends Config {

    // Application Configuration
    @Key("app.name")
    String appName();

    @Key("app.version")
    String appVersion();

    // Environment Configuration
    @Key("environment")
    @Config.DefaultValue("qa")
    String environment();

    // Browser Configuration
    @Key("browser")
    @Config.DefaultValue("chrome")
    String browser();

    @Key("headless")
    @Config.DefaultValue("false")
    boolean headless();

    // URL Configuration
    @Key("base.url")
    @Config.DefaultValue("https://the-internet.herokuapp.com/")
    String baseUrl();

    @Key("base.url.qa")
    @Config.DefaultValue("https://the-internet.herokuapp.com/")
    String baseUrlQa();

    @Key("base.url.staging")
    @Config.DefaultValue("https://the-internet.herokuapp.com/")
    String baseUrlStaging();

    @Key("base.url.production")
    @Config.DefaultValue("https://the-internet.herokuapp.com/")
    String baseUrlProduction();

    // Timeout Configuration (in seconds)
    @Key("implicit.wait")
    @Config.DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @Config.DefaultValue("30")
    int explicitWait();

    @Key("page.load.timeout")
    @Config.DefaultValue("30")
    int pageLoadTimeout();

    @Key("script.timeout")
    @Config.DefaultValue("30")
    int scriptTimeout();

    // Window Configuration
    @Key("window.maximize")
    @Config.DefaultValue("true")
    boolean windowMaximize();

    @Key("window.width")
    @Config.DefaultValue("1920")
    int windowWidth();

    @Key("window.height")
    @Config.DefaultValue("1080")
    int windowHeight();

    // Screenshot Configuration
    @Key("screenshot.on.failure")
    @Config.DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("screenshot.path")
    @Config.DefaultValue("reports/screenshots")
    String screenshotPath();

    // Report Configuration
    @Key("report.path")
    @Config.DefaultValue("reports")
    String reportPath();

    @Key("report.theme")
    @Config.DefaultValue("dark")
    String reportTheme();

    @Key("report.title")
    @Config.DefaultValue("Automation Test Report")
    String reportTitle();

    // Log Configuration
    @Key("log.level")
    @Config.DefaultValue("info")
    String logLevel();

    @Key("log.path")
    @Config.DefaultValue("logs")
    String logPath();

    // Test Data Configuration
    @Key("testdata.path")
    @Config.DefaultValue("src/test/resources/testdata")
    String testDataPath();

    // Retry Configuration
    @Key("retry.count")
    @Config.DefaultValue("0")
    int retryCount();

    @Key("retry.failed.tests")
    @Config.DefaultValue("false")
    boolean retryFailedTests();

    // Parallel Execution
    @Key("parallel.execution")
    @Config.DefaultValue("false")
    boolean parallelExecution();

    @Key("thread.count")
    @Config.DefaultValue("1")
    int threadCount();
}
