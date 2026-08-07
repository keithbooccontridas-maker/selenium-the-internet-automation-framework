package com.keithcontridas.exception;

/**
 * Custom exception thrown when an element is not found within the specified timeout period.
 * Provides context-specific error handling throughout the framework.
 */
public class TimeoutException extends RuntimeException {

    public TimeoutException(String message) {
        super(message);
    }

    public TimeoutException(String message, Throwable cause) {
        super(message, cause);
    }
}
