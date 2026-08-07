package com.keithcontridas.driver;

/**
 * Enum representing supported browsers in the framework.
 * Can be extended to support additional browsers.
 */
public enum Browser {
    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge"),
    SAFARI("safari");

    private final String name;

    Browser(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Get Browser enum from string value.
     *
     * @param browserName the browser name as string
     * @return Browser enum value
     */
    public static Browser fromString(String browserName) {
        try {
            return Browser.valueOf(browserName.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    String.format("Browser '%s' is not supported. Supported browsers: CHROME, FIREFOX, EDGE, SAFARI", browserName),
                    e
            );
        }
    }
}
