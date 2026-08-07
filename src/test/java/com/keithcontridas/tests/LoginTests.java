package com.keithcontridas.tests;

import com.keithcontridas.base.BaseTest;
import com.keithcontridas.pages.LoginPage;
import com.keithcontridas.pages.SecureAreaPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertEquals;

/**
 * Test suite for login functionality.
 * Tests authentication workflows on The Internet application.
 *
 * Industry Best Practice: Tests should have:
 * - Descriptive names that explain what is being tested
 * - Arrange-Act-Assert pattern for clarity
 * - Logical grouping using TestNG groups (smoke, regression, etc.)
 * - Proper assertions with meaningful messages
 * - Single responsibility (one test per scenario)
 * - Independent tests that don't depend on other tests
 */
public class LoginTests extends BaseTest {

    private static final String VALID_USERNAME = "tomsmith";
    private static final String VALID_PASSWORD = "SuperSecretPassword!";
    private static final String INVALID_USERNAME = "invalid_user";
    private static final String INVALID_PASSWORD = "WrongPassword";

    /**
     * Test 1: Successful login with valid credentials.
     * Verifies that a user can successfully log in with correct credentials.
     *
     * Arrange: User is on the home page
     * Act: User navigates to login and enters valid credentials
     * Assert: User sees success message and is on secure area page
     */
    @Test(
            description = "Verify successful login with valid credentials",
            groups = {"smoke", "regression"}
    )
    public void testSuccessfulLoginWithValidCredentials() {
        // Arrange
        logger.info("TEST: Successful login with valid credentials");
        assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");

        // Act
        LoginPage loginPage = homePage.clickAuthenticationLink();
        assertTrue(loginPage.isLoginPageLoaded(), "Login page should be loaded");

        SecureAreaPage secureAreaPage = loginPage.loginWithCredentials(VALID_USERNAME, VALID_PASSWORD);

        // Assert
        assertTrue(secureAreaPage.isSecureAreaPageLoaded(), "Secure area page should be loaded");
        String alertText = secureAreaPage.getAlertText();
        assertTrue(
                alertText.contains("You logged into a secure area!"),
                "Alert should contain success message, but got: " + alertText
        );
        assertTrue(
                secureAreaPage.isLoginSuccessfulMessageDisplayed(),
                "Login success message should be displayed"
        );
    }

    /**
     * Test 2: Login failure with invalid username.
     * Verifies appropriate error handling with wrong username.
     */
    @Test(
            description = "Verify login fails with invalid username",
            groups = {"regression"}
    )
    public void testLoginFailureWithInvalidUsername() {
        // Arrange
        logger.info("TEST: Login failure with invalid username");

        // Act
        LoginPage loginPage = homePage.clickAuthenticationLink();
        SecureAreaPage secureAreaPage = loginPage.loginWithCredentials(INVALID_USERNAME, VALID_PASSWORD);

        // Assert
        String alertText = secureAreaPage.getAlertText();
        assertTrue(
                alertText.contains("invalid username") || alertText.toLowerCase().contains("invalid") || alertText.contains("unauthorized"),
                "Should show error message, got: " + alertText
        );
        assertFalse(
                secureAreaPage.isLoginSuccessfulMessageDisplayed(),
                "Success message should not be displayed for failed login"
        );
    }

    /**
     * Test 3: Login failure with invalid password.
     * Verifies appropriate error handling with wrong password.
     */
    @Test(
            description = "Verify login fails with invalid password",
            groups = {"regression"}
    )
    public void testLoginFailureWithInvalidPassword() {
        // Arrange
        logger.info("TEST: Login failure with invalid password");

        // Act
        LoginPage loginPage = homePage.clickAuthenticationLink();
        SecureAreaPage secureAreaPage = loginPage.loginWithCredentials(VALID_USERNAME, INVALID_PASSWORD);

        // Assert
        String alertText = secureAreaPage.getAlertText();
        assertTrue(
                alertText.contains("invalid password") || alertText.toLowerCase().contains("invalid") || alertText.contains("unauthorized"),
                "Should show error message, got: " + alertText
        );
        assertFalse(
                secureAreaPage.isLoginSuccessfulMessageDisplayed(),
                "Success message should not be displayed for failed login"
        );
    }

    /**
     * Test 4: Verify login page is displayed correctly.
     * Validates that all elements on the login page are present and visible.
     */
    @Test(
            description = "Verify login page elements are displayed",
            groups = {"smoke"}
    )
    public void testLoginPageElementsAreDisplayed() {
        // Arrange
        logger.info("TEST: Verify login page elements are displayed");

        // Act
        LoginPage loginPage = homePage.clickAuthenticationLink();

        // Assert
        assertTrue(loginPage.isLoginPageLoaded(), "Login page should be loaded");
        String heading = loginPage.getPageHeading();
        assertEquals(heading, "Login Page", "Page heading should be 'Login Page', but got: " + heading);
    }

    /**
     * Test 5: Successful login followed by logout.
     * Verifies the complete login-logout workflow.
     */
    @Test(
            description = "Verify successful login and logout workflow",
            groups = {"regression"}
    )
    public void testLoginAndLogoutWorkflow() {
        // Arrange
        logger.info("TEST: Successful login and logout workflow");

        // Act - Login
        LoginPage loginPage = homePage.clickAuthenticationLink();
        SecureAreaPage secureAreaPage = loginPage.loginWithCredentials(VALID_USERNAME, VALID_PASSWORD);

        // Assert - Logged in
        assertTrue(secureAreaPage.isSecureAreaPageLoaded(), "Should be on secure area page after login");
        assertTrue(secureAreaPage.isLoginSuccessfulMessageDisplayed(), "Login success message should be visible");

        // Act - Logout
        loginPage = secureAreaPage.logout();

        // Assert - Logged out
        assertTrue(loginPage.isLoginPageLoaded(), "Should be back on login page after logout");
    }
}
