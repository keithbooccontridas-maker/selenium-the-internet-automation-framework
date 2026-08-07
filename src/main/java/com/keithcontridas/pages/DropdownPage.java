package com.keithcontridas.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * DropdownPage for The Internet test application.
 * Provides methods for interacting with dropdown elements.
 * Demonstrates usage of select operations in the Page Object Model.
 */
public class DropdownPage extends BasePage {

    // Locators
    private static final By DROPDOWN_MENU = By.id("dropdown");
    private static final By PAGE_HEADING = By.xpath("//h3[contains(text(), 'Dropdown')]");

    /**
     * Initialize DropdownPage with WebDriver.
     *
     * @param driver the WebDriver instance
     */
    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Select an option from the dropdown by visible text.
     *
     * @param optionText the visible text of the option to select
     * @return this DropdownPage instance for method chaining
     */
    public DropdownPage selectDropdownOption(String optionText) {
        logger.info("Selecting dropdown option: " + optionText);
        selectByVisibleText(DROPDOWN_MENU, optionText);
        return this;
    }

    /**
     * Select an option from the dropdown by value attribute.
     *
     * @param optionValue the value attribute of the option to select
     * @return this DropdownPage instance for method chaining
     */
    public DropdownPage selectDropdownOptionByValue(String optionValue) {
        logger.info("Selecting dropdown option by value: " + optionValue);
        selectByValue(DROPDOWN_MENU, optionValue);
        return this;
    }

    /**
     * Get the currently selected option text from the dropdown.
     *
     * @return the text of the selected option
     */
    public String getSelectedOption() {
        logger.info("Getting selected dropdown option");
        return getSelectedOptionText(DROPDOWN_MENU);
    }

    /**
     * Verify that the dropdown page is loaded.
     *
     * @return true if dropdown page is displayed
     */
    public boolean isDropdownPageLoaded() {
        return isElementDisplayed(PAGE_HEADING);
    }
}
