package interfaces;

import java.util.Properties;

/**
 * Interface for classes that can be configured via properties.
 * Implemented by classes that load configuration from external sources.
 */
public interface Configurable {

    /**
     * Loads configuration from a Properties object.
     * @param config The configuration properties
     */
    void loadConfig(Properties config);

    /**
     * Gets a configuration value by key.
     * @param key The configuration key
     * @return The configuration value
     */
    String getConfigValue(String key);

    /**
     * Gets a configuration value by key with a default.
     * @param key The configuration key
     * @param defaultValue The default value if key not found
     * @return The configuration value
     */
    String getConfigValue(String key, String defaultValue);

    /**
     * Gets a numeric configuration value by key.
     * @param key The configuration key
     * @param defaultValue The default value if key not found
     * @return The numeric configuration value
     */
    int getConfigInt(String key, int defaultValue);

    /**
     * Reloads the configuration from source.
     */
    void reloadConfig();
}