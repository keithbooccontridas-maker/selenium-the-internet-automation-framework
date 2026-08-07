package com.keithcontridas.pages;

import com.keithcontridas.exception.FrameworkException;
import com.keithcontridas.utils.Logger;
import com.keithcontridas.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Base page class that all page object models extend.
 * Provides common methods and utilities for interacting with web elements.
 *
 * Industry Best Practice: A base page class reduces code duplication and ensures
 * consistent element interaction patterns across all page objects.
 * This pattern is used by Appium, Playwright, Cypress, and enterprise frameworks.
 * Benefits:
 * - Centralized element interaction logic
 * - Easy to maintain and update wait strategies
 * - Consistent error handling and logging
 * - Simplified page object implementations
 */
public class BasePage {

    protected WebDriver driver;
    protected WaitUtils waitUtils;
    protected Logger logger = Logger.getInstance();

    /**
     * Initialize a page object with WebDriver and WaitUtils.
     * Uses PageFactory to support @FindBy annotations in subclasses.
     *
     * @param driver the WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Click on an element after waiting for it to be clickable.
     * Automatically logs the action and handles common click exceptions.
     *
     * @param locator the element locator
     */
    public void click(By locator) {
        logger.debug("Clicking element: " + locator);
        WebElement element = waitUtils.waitForElementClickability(locator);
        try {
            element.click();
        } catch (Exception e) {
            logger.warn("Standard click failed, attempting JavaScript click: " + e.getMessage());
            scrollIntoView(element);
            executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Click on a WebElement after ensuring it's clickable.
     *
     * @param element the WebElement to click
     */
    public void click(WebElement element) {
        logger.debug("Clicking element");
        try {
            element.click();
        } catch (Exception e) {
            logger.warn("Standard click failed, attempting JavaScript click");
            scrollIntoView(element);
            executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Clear and send text to an input field.
     * Waits for element visibility before sending keys.
     *
     * @param locator the element locator
     * @param text    the text to send
     */
    public void sendKeys(By locator, String text) {
        logger.debug("Sending keys to element: " + locator + " with text: " + text);
        WebElement element = waitUtils.waitForElementVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Send text to a WebElement without clearing it first.
     * Useful for elements where clear() is not needed.
     *
     * @param element the WebElement
     * @param text    the text to send
     */
    public void sendKeys(WebElement element, String text) {
        logger.debug("Sending keys to element: " + text);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get text from an element.
     * Waits for element visibility to ensure it's rendered.
     *
     * @param locator the element locator
     * @return the element's text
     */
    public String getText(By locator) {
        logger.debug("Getting text from element: " + locator);
        WebElement element = waitUtils.waitForElementVisibility(locator);
        return element.getText();
    }

    /**
     * Get text from a WebElement.
     *
     * @param element the WebElement
     * @return the element's text
     */
    public String getText(WebElement element) {
        logger.debug("Getting text from element");
        return element.getText();
    }

    /**
     * Get an attribute value from an element.
     *
     * @param locator        the element locator
     * @param attributeName  the name of the attribute
     * @return the attribute value
     */
    public String getAttribute(By locator, String attributeName) {
        logger.debug("Getting attribute '" + attributeName + "' from element: " + locator);
        WebElement element = waitUtils.waitForElementPresence(locator);
        return element.getAttribute(attributeName);
    }

    /**
     * Check if an element is displayed on the page.
     *
     * @param locator the element locator
     * @return true if element is displayed, false otherwise
     */
    public boolean isElementDisplayed(By locator) {
        try {
            return waitUtils.waitForElementVisibility(locator).isDisplayed();
        } catch (Exception e) {
            logger.debug("Element not displayed: " + locator);
            return false;
        }
    }

    /**
     * Check if an element is enabled.
     *
     * @param locator the element locator
     * @return true if element is enabled, false otherwise
     */
    public boolean isElementEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (Exception e) {
            logger.debug("Element not enabled: " + locator);
            return false;
        }
    }

    /**
     * Check if an element exists in the DOM (without waiting).
     *
     * @param locator the element locator
     * @return true if element exists, false otherwise
     */
    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Find all elements matching a locator.
     *
     * @param locator the element locator
     * @return List of WebElements
     */
    public List<WebElement> findElements(By locator) {
        logger.debug("Finding all elements: " + locator);
        return driver.findElements(locator);
    }

    /**
     * Select an option from a dropdown by visible text.
     *
     * @param locator the dropdown locator
     * @param text    the visible text to select
     */
    public void selectByVisibleText(By locator, String text) {
        logger.debug("Selecting dropdown option by text: " + text + " from: " + locator);
        WebElement dropdown = waitUtils.waitForElementClickability(locator);
        Select select = new Select(dropdown);
        select.selectByVisibleText(text);
    }

    /**
     * Select an option from a dropdown by value.
     *
     * @param locator the dropdown locator
     * @param value   the value to select
     */
    public void selectByValue(By locator, String value) {
        logger.debug("Selecting dropdown option by value: " + value + " from: " + locator);
        WebElement dropdown = waitUtils.waitForElementClickability(locator);
        Select select = new Select(dropdown);
        select.selectByValue(value);
    }

    /**
     * Get the selected option text from a dropdown.
     *
     * @param locator the dropdown locator
     * @return the text of the selected option
     */
    public String getSelectedOptionText(By locator) {
        logger.debug("Getting selected option text from: " + locator);
        WebElement dropdown = driver.findElement(locator);
        Select select = new Select(dropdown);
        return select.getFirstSelectedOption().getText();
    }

    /**
     * Hover over an element using Actions.
     *
     * @param locator the element locator
     */
    public void hoverOverElement(By locator) {
        logger.debug("Hovering over element: " + locator);
        WebElement element = waitUtils.waitForElementVisibility(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * Scroll element into view.
     * Useful for scrolling to elements before interacting with them.
     *
     * @param element the WebElement to scroll to
     */
    public void scrollIntoView(WebElement element) {
        logger.debug("Scrolling element into view");
        executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Scroll the page by a specific amount of pixels.
     *
     * @param x horizontal pixels to scroll
     * @param y vertical pixels to scroll
     */
    public void scrollPage(int x, int y) {
        logger.debug("Scrolling page by: " + x + "," + y);
        executeScript("window.scrollBy(" + x + "," + y + ");");
    }

    /**
     * Execute JavaScript code.
     * Useful for complex interactions or getting calculated properties.
     *
     * @param script the JavaScript code to execute
     * @param args   arguments to pass to the script
     * @return the result of script execution
     */
    public Object executeScript(String script, Object... args) {
        logger.debug("Executing JavaScript: " + script);
        return ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script, args);
    }

    /**
     * Wait for a specific element to be invisible.
     *
     * @param locator the element locator
     */
    public void waitForElementInvisibility(By locator) {
        logger.debug("Waiting for element invisibility: " + locator);
        waitUtils.waitForElementInvisibility(locator);
    }

    /**
     * Switch to an iframe and return a new instance of the page for interacting with iframe content.
     * Usage: switchToFrame(By.id("frame"));
     *
     * @param frameLocator the locator for the iframe
     */
    public void switchToFrame(By frameLocator) {
        logger.debug("Switching to frame: " + frameLocator);
        WebElement frameElement = waitUtils.waitForElementPresence(frameLocator);
        driver.switchTo().frame(frameElement);
    }

    /**
     * Switch back to the main content from an iframe.
     */
    public void switchToMainContent() {
        logger.debug("Switching back to main content");
        driver.switchTo().defaultContent();
    }

    /**
     * Get the current page title.
     *
     * @return the page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Get the current page URL.
     *
     * @return the current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Navigate to a specific URL.
     *
     * @param url the URL to navigate to
     */
    public void navigateTo(String url) {
        logger.info("Navigating to: " + url);
        driver.navigate().to(url);
    }

    /**
     * Refresh the current page.
     */
    public void refreshPage() {
        logger.info("Refreshing page");
        driver.navigate().refresh();
    }

    /**
     * Get the inner text of the page (all visible text).
     *
     * @return the page text
     */
    public String getPageText() {
        return executeScript("return document.body.innerText;").toString();
    }

    /**
     * Check if element contains specific text.
     *
     * @param locator the element locator
     * @param text    the text to check for
     * @return true if element contains the text
     */
    public boolean doesElementContainText(By locator, String text) {
        logger.debug("Checking if element contains text: " + text);
        try {
            String elementText = getText(locator);
            return elementText.contains(text);
        } catch (Exception e) {
            logger.debug("Error checking element text: " + e.getMessage());
            return false;
        }
    }
}
