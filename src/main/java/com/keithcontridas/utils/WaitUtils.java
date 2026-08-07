package com.keithcontridas.utils;

import com.keithcontridas.config.ConfigManager;
import com.keithcontridas.exception.TimeoutException;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Utility class for handling explicit waits in Selenium.
 * Replaces implicit waits with explicit waits, which is a Selenium 4 best practice.
 *
 * Industry Best Practice: Explicit waits are more reliable and flexible than implicit waits.
 * They allow waiting for specific conditions rather than a fixed time period.
 * This reduces test flakiness and makes tests more robust.
 *
 * Used by industry-leading frameworks like Selenium Grid, Appium, and enterprise QA tools.
 */
public class WaitUtils {

    private static final Logger logger = Logger.getInstance();
    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Initialize WaitUtils with a WebDriver instance.
     * Creates a WebDriverWait with the explicit wait timeout from configuration.
     *
     * @param driver the WebDriver instance
     */
    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        int explicitWaitTime = ConfigManager.getInstance().getConfig().explicitWait();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWaitTime));
    }

    /**
     * Wait for an element to be present in the DOM.
     * Does not require the element to be visible or enabled.
     *
     * @param locator the element locator
     * @return the WebElement
     * @throws TimeoutException if element is not found within the timeout
     */
    public WebElement waitForElementPresence(By locator) {
        logger.debug("Waiting for element presence: " + locator);
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Element not found within timeout: " + locator, e);
        }
    }

    /**
     * Wait for an element to be visible on the page.
     * Element must be present, displayed, and have non-zero dimensions.
     *
     * @param locator the element locator
     * @return the visible WebElement
     * @throws TimeoutException if element is not visible within the timeout
     */
    public WebElement waitForElementVisibility(By locator) {
        logger.debug("Waiting for element visibility: " + locator);
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Element not visible within timeout: " + locator, e);
        }
    }

    /**
     * Wait for an element to be clickable (visible and enabled).
     *
     * @param locator the element locator
     * @return the clickable WebElement
     * @throws TimeoutException if element is not clickable within the timeout
     */
    public WebElement waitForElementClickability(By locator) {
        logger.debug("Waiting for element clickability: " + locator);
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Element not clickable within timeout: " + locator, e);
        }
    }

    /**
     * Wait for an element to disappear from the DOM.
     *
     * @param locator the element locator
     * @return true if element disappears within timeout
     * @throws TimeoutException if element is still present after timeout
     */
    public boolean waitForElementInvisibility(By locator) {
        logger.debug("Waiting for element invisibility: " + locator);
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Element still visible after timeout: " + locator, e);
        }
    }

    /**
     * Wait for text to appear in an element.
     *
     * @param locator the element locator
     * @param text    the text to wait for
     * @return true if text appears within timeout
     * @throws TimeoutException if text doesn't appear within timeout
     */
    public boolean waitForTextInElement(By locator, String text) {
        logger.debug("Waiting for text '" + text + "' in element: " + locator);
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Text '" + text + "' not found in element: " + locator, e);
        }
    }

    /**
     * Wait for an element to be displayed (same as visibility but with WebElement parameter).
     *
     * @param element the WebElement to wait for
     * @return true if element is displayed within timeout
     * @throws TimeoutException if element is not displayed within timeout
     */
    public boolean waitForElementDisplayed(WebElement element) {
        logger.debug("Waiting for element to be displayed");
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)) != null;
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Element not displayed within timeout", e);
        }
    }

    /**
     * Wait for element to be enabled.
     *
     * @param locator the element locator
     * @return the enabled WebElement
     * @throws TimeoutException if element is not enabled within timeout
     */
    public WebElement waitForElementEnabled(By locator) {
        logger.debug("Waiting for element to be enabled: " + locator);
        try {
            return wait.until(driver -> {
                WebElement element = driver.findElement(locator);
                return element.isEnabled() ? element : null;
            });
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Element not enabled within timeout: " + locator, e);
        }
    }

    /**
     * Perform a fluent wait with custom condition.
     * Used for complex wait scenarios not covered by ExpectedConditions.
     *
     * @param condition the condition to wait for
     * @param <T>       the return type
     * @return the result of the condition
     * @throws TimeoutException if condition is not met within timeout
     */
    public <T> T waitForCustomCondition(java.util.function.Function<WebDriver, T> condition) {
        logger.debug("Waiting for custom condition");
        try {
            return wait.until(condition);
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Custom condition not met within timeout", e);
        }
    }

    /**
     * Wait for element to be stale (removed from DOM).
     * Useful for detecting when an element has been replaced.
     *
     * @param element the WebElement to wait for stale
     * @return true if element becomes stale within timeout
     * @throws TimeoutException if element remains in DOM after timeout
     */
    public boolean waitForElementStale(WebElement element) {
        logger.debug("Waiting for element to become stale");
        try {
            return wait.until(ExpectedConditions.stalenessOf(element));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new TimeoutException("Element did not become stale within timeout", e);
        }
    }
}
