package com.keithcontridas.config;

import com.keithcontridas.exception.FrameworkException;
import org.aeonbits.owner.ConfigFactory;

import java.util.Locale;
import java.util.Optional;

/**
 * Singleton manager for accessing application configuration.
 * Implements the Singleton pattern to ensure only one instance of configuration exists throughout the application.
 * Leverages OWNER library for type-safe, externalized configuration management.
 *
 * Industry Best Practice: Configuration should be immutable, centralized, and thread-safe.
 * This implementation ensures that configuration is loaded once and cached for performance.
 */
public class ConfigManager {

    private static ConfigManager instance;
    private final ApplicationConfig config;

    private ConfigManager() {
        try {
            this.config = ConfigFactory.create(ApplicationConfig.class, System.getProperties());
        } catch (Exception e) {
            throw new FrameworkException("Failed to load configuration: " + e.getMessage(), e);
        }
    }

    /**
     * Get singleton instance of ConfigManager.
     *
     * @return ConfigManager instance
     */
    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    /**
     * Get the ApplicationConfig interface for accessing configuration properties.
     *
     * @return ApplicationConfig interface
     */
    public ApplicationConfig getConfig() {
        return config;
    }

    /**
     * Get the base URL for the current environment.
     * Resolves the appropriate URL based on the configured environment.
     *
     * @return the base URL for the current environment
     */
    public String getBaseUrl() {
        String environment = Optional.ofNullable(config.environment())
                .orElse("qa")
                .trim()
                .toLowerCase(Locale.ROOT);
        return switch (environment) {
            case "qa" -> config.baseUrlQa();
            case "staging" -> config.baseUrlStaging();
            case "production", "prod" -> config.baseUrlProduction();
            default -> config.baseUrl();
        };
    }
}
