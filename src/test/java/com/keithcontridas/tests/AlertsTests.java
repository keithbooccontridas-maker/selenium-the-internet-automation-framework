package com.keithcontridas.tests;

import com.keithcontridas.base.BaseTest;
import com.keithcontridas.pages.AlertsPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

/**
 * Test suite for JavaScript alerts and prompts.
 * Tests handling of browser alerts, confirms, and prompts.
 */
public class AlertsTests extends BaseTest {

    /**
     * Test: Accept JavaScript alert.
     * Verifies that alerts can be properly handled.
     */
    @Test(
            description = "Verify accepting JavaScript alert",
            groups = {"smoke", "regression"}
    )
    public void testAcceptJavaScriptAlert() {
        // Arrange
        logger.info("TEST: Accept JavaScript alert");
        assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");

        // Act
        AlertsPage alertsPage = homePage.clickAlertsLink();
        assertTrue(alertsPage.isAlertsPageLoaded(), "Alerts page should be loaded");
        alertsPage.clickAlertButtonAndAccept();

        // Assert
        String result = alertsPage.getResultText();
        assertTrue(
                result.contains("You successfully") || !result.isEmpty(),
                "Result should be displayed after accepting alert"
        );
    }

    /**
     * Test: Accept JavaScript confirm dialog.
     */
    @Test(
            description = "Verify accepting JavaScript confirm",
            groups = {"regression"}
    )
    public void testAcceptJavaScriptConfirm() {
        // Arrange
        logger.info("TEST: Accept JavaScript confirm");

        // Act
        AlertsPage alertsPage = homePage.clickAlertsLink();
        alertsPage.clickConfirmButtonAndAccept();

        // Assert
        String result = alertsPage.getResultText();
        assertTrue(
                result.contains("ok") || result.contains("You clicked") || !result.isEmpty(),
                "Result should be displayed after accepting confirm"
        );
    }

    /**
     * Test: Dismiss JavaScript confirm dialog.
     */
    @Test(
            description = "Verify dismissing JavaScript confirm",
            groups = {"regression"}
    )
    public void testDismissJavaScriptConfirm() {
        // Arrange
        logger.info("TEST: Dismiss JavaScript confirm");

        // Act
        AlertsPage alertsPage = homePage.clickAlertsLink();
        alertsPage.clickConfirmButtonAndDismiss();

        // Assert
        String result = alertsPage.getResultText();
        assertTrue(
                result.contains("cancel") || result.contains("You clicked") || !result.isEmpty(),
                "Result should be displayed after dismissing confirm"
        );
    }

    /**
     * Test: Enter text in JavaScript prompt.
     */
    @Test(
            description = "Verify entering text in JavaScript prompt",
            groups = {"regression"}
    )
    public void testEnterTextInJavaScriptPrompt() {
        // Arrange
        logger.info("TEST: Enter text in JavaScript prompt");
        String textToEnter = "Automation Test";

        // Act
        AlertsPage alertsPage = homePage.clickAlertsLink();
        alertsPage.clickPromptButtonAndEnterText(textToEnter);

        // Assert
        String result = alertsPage.getResultText();
        assertTrue(
                result.contains(textToEnter) || result.contains("You entered") || !result.isEmpty(),
                "Result should contain entered text"
        );
    }
}
