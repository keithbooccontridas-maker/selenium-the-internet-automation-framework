package com.keithcontridas.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Centralized logging utility class.
 * Provides convenient methods for logging at different levels: DEBUG, INFO, WARN, ERROR.
 *
 * Industry Best Practice: Centralized logging reduces code duplication and ensures consistent
 * logging across the framework. All output is managed by Log4j2 configuration (log4j2.xml).
 * This allows flexibility in output format, rotation, and filtering without code changes.
 */
public class LoggerUtil {

    private static final LoggerUtil instance = new LoggerUtil();
    private final Logger logger;

    private LoggerUtil() {
        this.logger = LogManager.getLogger(LoggerUtil.class);
    }

    /**
     * Get singleton instance of Logger.
     *
     * @return LoggerUtil instance
     */
    public static LoggerUtil getInstance() {
        return instance;
    }

    /**
     * Log a message at INFO level.
     * Use for general informational messages about test execution flow.
     *
     * @param message the message to log
     */
    public void info(String message) {
        logger.info(message);
    }

    /**
     * Log a message at DEBUG level.
     * Use for detailed information useful for debugging.
     *
     * @param message the message to log
     */
    public void debug(String message) {
        logger.debug(message);
    }

    /**
     * Log a message at WARN level.
     * Use for potentially harmful or unexpected situations.
     *
     * @param message the message to log
     */
    public void warn(String message) {
        logger.warn(message);
    }

    /**
     * Log a message at ERROR level without exception details.
     *
     * @param message the message to log
     */
    public void error(String message) {
        logger.error(message);
    }

    /**
     * Log a message at ERROR level with exception details.
     * Include the exception for better debugging.
     *
     * @param message   the message to log
     * @param exception the exception to log
     */
    public void error(String message, Throwable exception) {
        logger.error(message, exception);
    }

    /**
     * Log a fatal error message.
     * Use for severe errors that may cause application termination.
     *
     * @param message the message to log
     */
    public void fatal(String message) {
        logger.fatal(message);
    }

    /**
     * Log a fatal error message with exception details.
     *
     * @param message   the message to log
     * @param exception the exception to log
     */
    public void fatal(String message, Throwable exception) {
        logger.fatal(message, exception);
    }
}
