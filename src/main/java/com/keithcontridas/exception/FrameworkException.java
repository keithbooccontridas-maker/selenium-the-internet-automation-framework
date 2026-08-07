package com.keithcontridas.exception;

/**
 * Base custom exception for the framework.
 * Used for framework-level errors that are not Selenium-specific.
 */
public class FrameworkException extends RuntimeException {

    public FrameworkException(String message) {
        super(message);
    }

    public FrameworkException(String message, Throwable cause) {
        super(message, cause);
    }
}
