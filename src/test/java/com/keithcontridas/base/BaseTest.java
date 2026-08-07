package com.keithcontridas.base;

import com.keithcontridas.config.ConfigManager;
import com.keithcontridas.driver.DriverFactory;
import com.keithcontridas.pages.HomePage;
import com.keithcontridas.utils.Logger;
import com.keithcontridas.utils.ScreenshotUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Base test class that all test classes extend.
 * Provides centralized WebDriver setup, teardown, and common test utilities.
 *
 * Industry Best Practice: Base test classes reduce boilerplate code and ensure
 * consistent initialization and cleanup across all tests.
 * Benefits:
 * - Centralized browser initialization
 * - Automatic screenshot on failure
 * - Consistent wait configurations
 * - Easy test result logging
 * - Simple parameter handling
 * - Improved maintainability
 *
 * This pattern is used by all major testing frameworks including Selenium Grid,
 * Appium, WebdriverIO, and enterprise QA platforms.
 */
public class BaseTest {

    protected WebDriver driver;
    protected HomePage homePage;
    protected Logger logger = Logger.getInstance();
    protected ConfigManager configManager = ConfigManager.getInstance();

    /**
     * Setup method executed before each test.
     * Initializes WebDriver, navigates to base URL, and logs test start.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        try {
            // Get browser from configuration
            String browser = configManager.getConfig().browser();
            boolean headless = configManager.getConfig().headless();

            // Log test initialization
            logger.info("==========================================");
            logger.info("Initializing WebDriver: browser=" + browser + ", headless=" + headless);

            // Create WebDriver instance using DriverFactory
            driver = DriverFactory.createDriver(browser, headless);

            // Configure driver timeouts
            int implicitWait = configManager.getConfig().implicitWait();
            driver.manage().timeouts().implicitlyWait(
                    java.time.Duration.ofSeconds(implicitWait)
            );

            // Maximize window if configured
            if (configManager.getConfig().windowMaximize()) {
                driver.manage().window().maximize();
            } else {
                int width = configManager.getConfig().windowWidth();
                int height = configManager.getConfig().windowHeight();
                driver.manage().window().setSize(
                        new org.openqa.selenium.Dimension(width, height)
                );
            }

            // Navigate to base URL
            String baseUrl = configManager.getBaseUrl();
            logger.info("Navigating to: " + baseUrl);
            driver.navigate().to(baseUrl);

            // Initialize HomePage
            homePage = new HomePage(driver);
            
            waitForPageToBeReady();
            logger.info("Home page initialized and ready");

            logger.info("WebDriver initialization completed successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize WebDriver: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Teardown method executed after each test.
     * Captures screenshot on failure and closes WebDriver.
     *
     * @param testResult the result of the test execution
     */
    @AfterMethod
    public void tearDown(ITestResult testResult) {
        try {
            String testName = testResult.getMethod().getMethodName();

            // Capture screenshot on failure
            if (!testResult.isSuccess() && configManager.getConfig().screenshotOnFailure()) {
                try {
                    String screenshotPath = ScreenshotUtils.captureScreenshot(driver, testName);
                    logger.error("Test failed. Screenshot captured: " + screenshotPath);
                } catch (Exception screenshotException) {
                    logger.error("Failed to capture screenshot: " + screenshotException.getMessage());
                }
            }

            // Log test result
            if (testResult.isSuccess()) {
                logger.info("Test passed: " + testName);
            } else if (testResult.getStatus() == ITestResult.FAILURE) {
                logger.error("Test failed: " + testName);
                if (testResult.getThrowable() != null) {
                    logger.error("Failure reason: " + testResult.getThrowable().getMessage());
                }
            } else if (testResult.getStatus() == ITestResult.SKIP) {
                logger.warn("Test skipped: " + testName);
            }

            logger.info("==========================================");
        } catch (Exception e) {
            logger.error("Error in tearDown: " + e.getMessage(), e);
        } finally {
            // Close WebDriver
            if (driver != null) {
                DriverFactory.quitDriver(driver);
            }
        }
    }

    /**
     * Navigate back to home page.
     * Useful for tests that need to reset to the home page.
     */
    protected void navigateToHomePage() {
        logger.info("Navigating back to home page");
        driver.navigate().to(configManager.getBaseUrl());
        homePage = new HomePage(driver);
    }

    /**
     * Get the current URL.
     *
     * @return the current page URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get the page title.
     *
     * @return the current page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }

    private void waitForPageToBeReady() {
        logger.info("Waiting for the page to finish loading");
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(configManager.getConfig().pageLoadTimeout())
        );
        wait.until((webDriver) -> {
            JavascriptExecutor js = (JavascriptExecutor) webDriver;
            Object readyState = js.executeScript("return document.readyState");
            return "complete".equals(readyState);
        });
    }
}
