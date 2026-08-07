package com.keithcontridas.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;
import com.keithcontridas.exception.FrameworkException;
import com.keithcontridas.utils.Logger;

/**
 * Factory class for creating WebDriver instances.
 * Supports multiple browser types: Chrome, Firefox, Edge, Safari.
 *
 * Industry Best Practice: Factory pattern is used by Selenium Grid, Appium, and enterprise frameworks.
 * This pattern provides:
 * - Centralized driver creation logic
 * - Easy support for multiple browsers
 * - Simple browser switching in configuration
 * - Consistent browser options across the framework
 */
public class DriverFactory {

    private static final Logger logger = Logger.getInstance();

    /**
     * Create a WebDriver instance based on the provided browser type.
     *
     * @param browserName the browser name (chrome, firefox, edge, safari)
     * @param isHeadless  whether to run in headless mode (Chrome, Firefox, Edge only)
     * @return configured WebDriver instance
     * @throws FrameworkException if browser type is not supported
     */
    public static WebDriver createDriver(String browserName, boolean isHeadless) {
        String normalizedBrowserName = (browserName == null || browserName.isBlank()) ? "chrome" : browserName.trim();
        logger.info("Creating WebDriver for browser: " + normalizedBrowserName + " (Headless: " + isHeadless + ")");

        Browser browser = Browser.fromString(normalizedBrowserName);

        return switch (browser) {
            case CHROME -> createChromeDriver(isHeadless);
            case FIREFOX -> createFirefoxDriver(isHeadless);
            case EDGE -> createEdgeDriver(isHeadless);
            case SAFARI -> createSafariDriver();
        };
    }

    /**
     * Create Chrome WebDriver with appropriate options.
     *
     * @param isHeadless whether to run in headless mode
     * @return Chrome WebDriver instance
     */
    private static WebDriver createChromeDriver(boolean isHeadless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        if (isHeadless) {
            options.addArguments("--headless=new");
        }

        // Performance and stability options
        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu",
                "--disable-extensions",
                "--disable-plugins",
                "--disable-default-apps",
                "--disable-sync",
                "--disable-translate",
                "--disable-background-networking",
                "--disable-client-side-phishing-detection",
                "--disable-component-extensions-with-background-pages",
                "--disable-default-apps",
                "--enable-automation",
                "--disable-popup-blocking"
        );

        options.setAcceptInsecureCerts(true);
        logger.debug("Chrome WebDriver created with headless=" + isHeadless);
        return new ChromeDriver(options);
    }

    /**
     * Create Firefox WebDriver with appropriate options.
     *
     * @param isHeadless whether to run in headless mode
     * @return Firefox WebDriver instance
     */
    private static WebDriver createFirefoxDriver(boolean isHeadless) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();

        if (isHeadless) {
            options.addArguments("--headless");
        }

        options.setAcceptInsecureCerts(true);
        logger.debug("Firefox WebDriver created with headless=" + isHeadless);
        return new FirefoxDriver(options);
    }

    /**
     * Create Edge WebDriver with appropriate options.
     *
     * @param isHeadless whether to run in headless mode
     * @return Edge WebDriver instance
     */
    private static WebDriver createEdgeDriver(boolean isHeadless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();

        if (isHeadless) {
            options.addArguments("--headless=new");
        }

        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu"
        );

        options.setAcceptInsecureCerts(true);
        logger.debug("Edge WebDriver created with headless=" + isHeadless);
        return new EdgeDriver(options);
    }

    /**
     * Create Safari WebDriver.
     * Note: Safari doesn't support headless mode natively.
     *
     * @return Safari WebDriver instance
     */
    private static WebDriver createSafariDriver() {
        logger.warn("Safari WebDriver does not support headless mode. Running in normal mode.");
        logger.debug("Safari WebDriver created");
        return new SafariDriver();
    }

    /**
     * Safely close a WebDriver instance.
     *
     * @param driver the WebDriver to close
     */
    public static void quitDriver(WebDriver driver) {
        if (driver != null) {
            try {
                driver.quit();
                logger.info("WebDriver closed successfully");
            } catch (Exception e) {
                logger.error("Error closing WebDriver: " + e.getMessage(), e);
            }
        }
    }
}
