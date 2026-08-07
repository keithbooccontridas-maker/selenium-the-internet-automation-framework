package com.keithcontridas.utils;

import com.keithcontridas.config.ConfigManager;
import com.keithcontridas.exception.FrameworkException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for capturing screenshots during test execution.
 * Screenshots are automatically captured on test failures.
 *
 * Industry Best Practice: Screenshots are essential for debugging test failures.
 * They provide visual evidence of the application state at the point of failure.
 * Properly organized and timestamped screenshots make debugging much faster.
 */
public class ScreenshotUtils {

    private static final Logger logger = Logger.getInstance();
    private static final String SCREENSHOT_PATH = resolveScreenshotPath();

    private static String resolveScreenshotPath() {
        String configuredPath = ConfigManager.getInstance().getConfig().screenshotPath();
        Path path = Paths.get(configuredPath);
        if (!path.isAbsolute()) {
            path = Paths.get(System.getProperty("user.dir")).resolve(path);
        }
        return path.toString();
    }

    private static File ensureDirectory(String path) {
        File directory = new File(path);
        if (!directory.exists() && !directory.mkdirs()) {
            logger.warn("Failed to create screenshot directory: " + path);
        }
        return directory;
    }

    /**
     * Capture a screenshot of the current browser window.
     *
     * @param driver     the WebDriver instance
     * @param testName   the name of the test (used for filename)
     * @return the file path of the captured screenshot
     * @throws FrameworkException if screenshot capture fails
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String filename = testName + "_" + timestamp + ".png";
            String filepath = SCREENSHOT_PATH + File.separator + filename;

            // Create directory if it doesn't exist
            File directory = ensureDirectory(SCREENSHOT_PATH);

            // Take screenshot
            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(filepath);
            FileUtils.copyFile(sourceFile, destinationFile);

            logger.info("Screenshot captured: " + filepath);
            return filepath;
        } catch (IOException e) {
            throw new FrameworkException("Failed to capture screenshot: " + e.getMessage(), e);
        }
    }

    /**
     * Capture a screenshot with a specific filename (without timestamp).
     *
     * @param driver   the WebDriver instance
     * @param filename the desired filename
     * @return the file path of the captured screenshot
     * @throws FrameworkException if screenshot capture fails
     */
    public static String captureScreenshotWithFilename(WebDriver driver, String filename) {
        try {
            String filepath = SCREENSHOT_PATH + File.separator + filename + ".png";

            // Create directory if it doesn't exist
            File directory = ensureDirectory(SCREENSHOT_PATH);

            // Take screenshot
            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(filepath);
            FileUtils.copyFile(sourceFile, destinationFile);

            logger.info("Screenshot captured: " + filepath);
            return filepath;
        } catch (IOException e) {
            throw new FrameworkException("Failed to capture screenshot: " + e.getMessage(), e);
        }
    }

    /**
     * Capture screenshot as Base64 string for embedding in reports.
     * Useful for HTML reports where you want to embed screenshots directly.
     *
     * @param driver the WebDriver instance
     * @return Base64 encoded screenshot string
     * @throws FrameworkException if screenshot capture fails
     */
    public static String captureScreenshotAsBase64(WebDriver driver) {
        try {
            logger.debug("Capturing screenshot as Base64");
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            logger.error("Failed to capture screenshot as Base64", e);
            throw new FrameworkException("Failed to capture screenshot as Base64: " + e.getMessage(), e);
        }
    }
}
