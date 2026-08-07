package com.keithcontridas.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * AlertsPage for The Internet test application.
 * Provides methods for handling JavaScript alerts and confirmations.
 * Demonstrates how to interact with browser alerts in a Page Object Model.
 */
public class AlertsPage extends BasePage {

    // Locators
    private static final By JS_ALERT_BUTTON = By.xpath("//button[text()='Click for JS Alert']");
    private static final By JS_CONFIRM_BUTTON = By.xpath("//button[text()='Click for JS Confirm']");
    private static final By JS_PROMPT_BUTTON = By.xpath("//button[text()='Click for JS Prompt']");
    private static final By RESULT_TEXT = By.id("result");
    private static final By PAGE_HEADING = By.xpath("//h3");

    /**
     * Initialize AlertsPage with WebDriver.
     *
     * @param driver the WebDriver instance
     */
    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Click button to trigger a JavaScript alert and accept it.
     *
     * @return this AlertsPage instance for method chaining
     */
    public AlertsPage clickAlertButtonAndAccept() {
        logger.info("Clicking alert button and accepting");
        click(JS_ALERT_BUTTON);
        acceptAlert();
        return this;
    }

    /**
     * Click button to trigger a JavaScript confirm dialog and accept it.
     *
     * @return this AlertsPage instance for method chaining
     */
    public AlertsPage clickConfirmButtonAndAccept() {
        logger.info("Clicking confirm button and accepting");
        click(JS_CONFIRM_BUTTON);
        acceptAlert();
        return this;
    }

    /**
     * Click button to trigger a JavaScript confirm dialog and dismiss it.
     *
     * @return this AlertsPage instance for method chaining
     */
    public AlertsPage clickConfirmButtonAndDismiss() {
        logger.info("Clicking confirm button and dismissing");
        click(JS_CONFIRM_BUTTON);
        dismissAlert();
        return this;
    }

    /**
     * Click button to trigger a prompt dialog and enter text.
     *
     * @param text the text to enter in the prompt
     * @return this AlertsPage instance for method chaining
     */
    public AlertsPage clickPromptButtonAndEnterText(String text) {
        logger.info("Clicking prompt button and entering text: " + text);
        click(JS_PROMPT_BUTTON);
        enterTextInPrompt(text);
        return this;
    }

    /**
     * Accept the current alert.
     */
    private void acceptAlert() {
        logger.debug("Accepting alert");
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    /**
     * Dismiss the current alert.
     */
    private void dismissAlert() {
        logger.debug("Dismissing alert");
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    /**
     * Enter text in a prompt alert and accept it.
     *
     * @param text the text to enter
     */
    private void enterTextInPrompt(String text) {
        logger.debug("Entering text in prompt: " + text);
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    /**
     * Get the result text displayed after interacting with alerts.
     *
     * @return the result message
     */
    public String getResultText() {
        logger.info("Getting result text");
        return getText(RESULT_TEXT);
    }

    /**
     * Verify that the alerts page is loaded.
     *
     * @return true if alerts page is displayed
     */
    public boolean isAlertsPageLoaded() {
        return isElementDisplayed(PAGE_HEADING);
    }
}
