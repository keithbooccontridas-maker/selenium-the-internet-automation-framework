package com.keithcontridas.utils;

/**
 * Convenience wrapper for logging.
 * Provides a simpler interface than LoggerUtil for basic logging operations.
 */
public class Logger {

    private static final Logger instance = new Logger();
    private final LoggerUtil loggerUtil = LoggerUtil.getInstance();

    private Logger() {
    }

    public static Logger getInstance() {
        return instance;
    }

    public void info(String message) {
        loggerUtil.info(message);
    }

    public void debug(String message) {
        loggerUtil.debug(message);
    }

    public void warn(String message) {
        loggerUtil.warn(message);
    }

    public void error(String message) {
        loggerUtil.error(message);
    }

    public void error(String message, Throwable exception) {
        loggerUtil.error(message, exception);
    }

    public void fatal(String message) {
        loggerUtil.fatal(message);
    }
}
