package com.keithcontridas.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage for The Internet test application.
 * Provides methods for logging into the application.
 * Follows the Page Object Model pattern with explicit waits.
 */
public class LoginPage extends BasePage {

    // Locators (using private static final for constants)
    private static final By USERNAME_FIELD = By.id("username");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By PAGE_HEADING = By.xpath("//h2[text()='Login Page']");

    /**
     * Initialize LoginPage with WebDriver.
     *
     * @param driver the WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Enter username in the username field.
     * Uses explicit waits to ensure field is ready before entering text.
     *
     * @param username the username to enter
     * @return this LoginPage instance for method chaining
     */
    public LoginPage enterUsername(String username) {
        logger.info("Entering username: " + username);
        sendKeys(USERNAME_FIELD, username);
        return this;
    }

    /**
     * Enter password in the password field.
     * Uses explicit waits to ensure field is ready before entering text.
     *
     * @param password the password to enter
     * @return this LoginPage instance for method chaining
     */
    public LoginPage enterPassword(String password) {
        logger.info("Entering password");
        sendKeys(PASSWORD_FIELD, password);
        return this;
    }

    /**
     * Click the login button and navigate to SecureAreaPage.
     * Method name changed from clickLoginButton to login for consistency with industry patterns.
     *
     * @return SecureAreaPage instance
     */
    public SecureAreaPage login() {
        logger.info("Clicking login button");
        click(LOGIN_BUTTON);
        return new SecureAreaPage(driver);
    }

    /**
     * Fluent method to set username and password in sequence and login.
     * Demonstrates method chaining for cleaner test code.
     *
     * @param username the username
     * @param password the password
     * @return SecureAreaPage instance
     */
    public SecureAreaPage loginWithCredentials(String username, String password) {
        logger.info("Logging in with provided credentials");
        return enterUsername(username)
                .enterPassword(password)
                .login();
    }

    /**
     * Verify that the login page is displayed.
     *
     * @return true if login page is loaded
     */
    public boolean isLoginPageLoaded() {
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