package util;

import interfaces.Configurable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class for loading configuration from properties files.
 * Implements Configurable interface for configuration management.
 */
public class ConfigLoader implements Configurable {

    private Properties config;
    private String configFilePath;

    public ConfigLoader(String configFilePath) {
        this.configFilePath = configFilePath;
        this.config = new Properties();
        loadConfigFile();
    }

    private void loadConfigFile() {
        try (InputStream input = new FileInputStream(configFilePath)) {
            config.load(input);
        } catch (IOException e) {
            System.err.println("Error loading config file: " + e.getMessage());
        }
    }

    @Override
    public void loadConfig(Properties config) {
        this.config = config;
    }

    @Override
    public String getConfigValue(String key) {
        return config.getProperty(key);
    }

    @Override
    public String getConfigValue(String key, String defaultValue) {
        return config.getProperty(key, defaultValue);
    }

    @Override
    public int getConfigInt(String key, int defaultValue) {
        String value = config.getProperty(key);
        if (value != null) {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.err.println("Invalid integer value for " + key);
            }
        }
        return defaultValue;
    }

    @Override
    public void reloadConfig() {
        this.config = new Properties();
        loadConfigFile();
    }

    public Properties getConfig() {
        return config;
    }
}