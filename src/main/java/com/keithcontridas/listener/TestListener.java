package com.keithcontridas.listener;

import com.keithcontridas.utils.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for test execution events.
 * Provides logging and reporting capabilities for test lifecycle events.
 *
 * Industry Best Practice: Test listeners are essential for:
 * - Capturing test execution events
 * - Logging detailed execution information
 * - Tracking test pass/fail/skip rates
 * - Integration with reporting tools
 * - Monitoring and analytics
 *
 * This pattern is used by industry-leading frameworks including
 * Extent Reports, Allure Reports, and enterprise QA platforms.
 */
public class TestListener implements ITestListener {

    private static final Logger logger = Logger.getInstance();

    /**
     * Invoked before the TestNG suite starts.
     *
     * @param context the test context
     */
    @Override
    public void onStart(ITestContext context) {
        logger.info("╔════════════════════════════════════════════════════════════════╗");
        logger.info("║               TEST SUITE STARTED                               ║");
        logger.info("║ Suite Name: " + padRight(context.getSuite().getName(), 51) + "║");
        logger.info("║ Total Tests: " + padRight(String.valueOf(context.getAllTestMethods().length), 50) + "║");
        logger.info("╚════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Invoked after the TestNG suite has completed.
     *
     * @param context the test context
     */
    @Override
    public void onFinish(ITestContext context) {
        logger.info("╔════════════════════════════════════════════════════════════════╗");
        logger.info("║               TEST SUITE FINISHED                              ║");
        logger.info("║ Passed: " + padRight(String.valueOf(context.getPassedTests().size()), 55) + "║");
        logger.info("║ Failed: " + padRight(String.valueOf(context.getFailedTests().size()), 55) + "║");
        logger.info("║ Skipped: " + padRight(String.valueOf(context.getSkippedTests().size()), 54) + "║");
        logger.info("║ Total: " + padRight(String.valueOf(context.getAllTestMethods().length), 56) + "║");
        logger.info("╚════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Invoked when a test method starts.
     *
     * @param result the test result
     */
    @Override
    public void onTestStart(ITestResult result) {
        logger.info("▶ Test Started: " + result.getMethod().getMethodName());
        String description = result.getMethod().getDescription();
        if (description != null && !description.isEmpty()) {
            logger.info("  Description: " + description);
        }
    }

    /**
     * Invoked when a test method successfully completes.
     *
     * @param result the test result
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("✓ Test Passed: " + result.getMethod().getMethodName());
        logger.info("  Duration: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
    }

    /**
     * Invoked when a test method fails.
     *
     * @param result the test result
     */
    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("✗ Test Failed: " + result.getMethod().getMethodName());
        logger.error("  Duration: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
        if (result.getThrowable() != null) {
            logger.error("  Error: " + result.getThrowable().getMessage());
            logger.error("  Stack trace: " + getStackTrace(result.getThrowable()));
        }
    }

    /**
     * Invoked when a test method is skipped.
     *
     * @param result the test result
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("⊘ Test Skipped: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            logger.warn("  Reason: " + result.getThrowable().getMessage());
        }
    }

    /**
     * Invoked when a test fails but within the success percentage.
     *
     * @param result the test result
     */
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        logger.warn("⚠ Test Failed But Within Success Percentage: " + result.getMethod().getMethodName());
    }

    /**
     * Helper method to get a formatted stack trace from a throwable.
     *
     * @param throwable the exception
     * @return formatted stack trace
     */
    private String getStackTrace(Throwable throwable) {
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] elements = throwable.getStackTrace();
        for (int i = 0; i < Math.min(elements.length, 5); i++) {
            sb.append("\n    at ").append(elements[i]);
        }
        if (elements.length > 5) {
            sb.append("\n    ... and ").append(elements.length - 5).append(" more");
        }
        return sb.toString();
    }

    /**
     * Helper method to pad strings for better logging format.
     *
     * @param str the string to pad
     * @param len the desired length
     * @return padded string
     */
    private String padRight(String str, int len) {
        StringBuilder sb = new StringBuilder(str);
        while (sb.length() < len) {
            sb.append(" ");
        }
        return sb.toString();
    }
}
