package com.keithcontridas.tests;

import com.keithcontridas.base.BaseTest;
import com.keithcontridas.pages.DropdownPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertEquals;

/**
 * Test suite for dropdown functionality.
 * Tests dropdown selection and interaction.
 */
public class DropdownTests extends BaseTest {

    /**
     * Test: Select option by visible text.
     * Verifies that dropdown options can be selected and retrieved.
     */
    @Test(
            description = "Verify dropdown option selection by visible text",
            groups = {"smoke", "regression"}
    )
    public void testSelectDropdownOptionByVisibleText() {
        // Arrange
        logger.info("TEST: Select dropdown option by visible text");
        assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");

        // Act
        DropdownPage dropdownPage = homePage.clickDropdownLink();
        dropdownPage.selectDropdownOption("Option 1");

        // Assert
        String selectedOption = dropdownPage.getSelectedOption();
        assertEquals(selectedOption, "Option 1", "Option 1 should be selected, but got: " + selectedOption);
        assertTrue(dropdownPage.isDropdownPageLoaded(), "Dropdown page should remain loaded");
    }

    /**
     * Test: Select option 2 from dropdown.
     */
    @Test(
            description = "Verify dropdown option 2 selection",
            groups = {"regression"}
    )
    public void testSelectDropdownOptionTwo() {
        // Arrange
        logger.info("TEST: Select dropdown option 2");

        // Act
        DropdownPage dropdownPage = homePage.clickDropdownLink();
        dropdownPage.selectDropdownOption("Option 2");

        // Assert
        String selectedOption = dropdownPage.getSelectedOption();
        assertEquals(selectedOption, "Option 2", "Option 2 should be selected, but got: " + selectedOption);
    }
}
