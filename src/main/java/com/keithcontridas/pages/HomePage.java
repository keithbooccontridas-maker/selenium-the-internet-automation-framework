package com.keithcontridas.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * HomePage for The Internet test application.
 * Extends BasePage to inherit common methods and wait utilities.
 * Provides methods to interact with elements on the home page.
 */
public class HomePage extends BasePage {

    // Locators (using private static final for constants)
    // Using XPath for more reliable element location
    private static final By FORM_AUTHENTICATION_LINK = By.xpath("//a[contains(text(), 'Form Authentication')]");
    private static final By DROPDOWN_LINK = By.xpath("//a[contains(text(), 'Dropdown')]");
    private static final By TABLE_LINK = By.xpath("//a[contains(text(), 'Table')]");
    private static final By ALERT_LINK = By.xpath("//a[contains(text(), 'JavaScript Alerts')]");

    /**
     * Initialize HomePage with WebDriver.
     *
     * @param driver the WebDriver instance
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Click on Form Authentication link and navigate to LoginPage.
     * Name corrected from clickAuthticationLink (typo) to clickAuthenticationLink.
     *
     * @return LoginPage instance
     */
    public LoginPage clickAuthenticationLink() {
        logger.info("Clicking on Form Authentication link");
        click(FORM_AUTHENTICATION_LINK);
        return new LoginPage(driver);
    }

    /**
     * Click on Dropdown link and navigate to DropdownPage.
     *
     * @return DropdownPage instance
     */
    public DropdownPage clickDropdownLink() {
        logger.info("Clicking on Dropdown link");
        click(DROPDOWN_LINK);
        return new DropdownPage(driver);
    }

    /**
     * Click on Table link and navigate to TablePage.
     *
     * @return TablePage instance
     */
    public TablePage clickTableLink() {
        logger.info("Clicking on Table link");
        click(TABLE_LINK);
        return new TablePage(driver);
    }

    /**
     * Click on JavaScript Alerts link and navigate to AlertsPage.
     *
     * @return AlertsPage instance
     */
    public AlertsPage clickAlertsLink() {
        logger.info("Clicking on JavaScript Alerts link");
        click(ALERT_LINK);
        return new AlertsPage(driver);
    }

    /**
     * Verify home page is loaded by checking if authentication link is visible.
     *
     * @return true if home page is loaded
     */
    public boolean isHomePageLoaded() {
        return isElementDisplayed(FORM_AUTHENTICATION_LINK);
    }
}
