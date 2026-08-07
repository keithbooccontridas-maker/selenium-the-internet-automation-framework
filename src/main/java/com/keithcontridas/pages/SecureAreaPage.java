package com.keithcontridas.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * SecureAreaPage for The Internet test application.
 * Represents the secure area page shown after successful login.
 * Provides methods for verifying successful login and interacting with secure content.
 */
public class SecureAreaPage extends BasePage {

    // Locators
    private static final By STATUS_ALERT = By.id("flash");
    private static final By LOGOUT_BUTTON = By.xpath("//a[@href='/logout']");
    private static final By PAGE_HEADING = By.xpath("//h2[contains(text(), 'Secure')]");

    /**
     * Initialize SecureAreaPage with WebDriver.
     *
     * @param driver the WebDriver instance
     */
    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Get the alert text that appears after successful login.
     * Alert typically contains "You logged into a secure area!" or "You logged out of the secure area!".
     *
     * @return the alert message text
     */
    public String getAlertText() {
        logger.info("Getting alert text");
        return getText(STATUS_ALERT);
    }

    /**
     * Get only the main message from the alert, stripping the close button.
     *
     * @return the alert message without extra whitespace
     */
    public String getAlertMessage() {
        logger.info("Getting alert message");
        String alertText = getAlertText();
        return alertText.split("×")[0].trim();
    }

    /**
     * Check if the login successful message is displayed.
     *
     * @return true if "logged in" message is visible
     */
    public boolean isLoginSuccessfulMessageDisplayed() {
        String alertText = getAlertText();
        return alertText.contains("logged in") || alertText.contains("logged into");
    }

    /**
     * Check if the logout message is displayed.
     *
     * @return true if "logged out" message is visible
     */
    public boolean isLogoutMessageDisplayed() {
        String alertText = getAlertText();
        return alertText.contains("logged out");
    }

    /**
     * Click the logout button and navigate back to LoginPage.
     *
     * @return LoginPage instance
     */
    public LoginPage logout() {
        logger.info("Clicking logout button");
        click(LOGOUT_BUTTON);
        return new LoginPage(driver);
    }

    /**
     * Verify that the secure area page is loaded.
     *
     * @return true if secure area page is displayed
     */
    public boolean isSecureAreaPageLoaded() {
        return isElementDisplayed(PAGE_HEADING);
    }

    /**
     * Get the page heading text.
     *
     * @return the heading text
     */
    public String getPageHeading() {
        return getText(PAGE_HEADING);
    }
}
