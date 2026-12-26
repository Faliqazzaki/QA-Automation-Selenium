package com.qa.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads framework configuration from {@code config.properties} with support for
 * JVM system property overrides (for example, {@code -Dbrowser=chrome}).
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = loadProperties();

    private ConfigReader() {
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException("Configuration file not found on classpath: " + CONFIG_FILE);
            }
            props.load(input);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load configuration file: " + CONFIG_FILE, e);
        }
    }

    private static String get(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }
        return PROPERTIES.getProperty(key, defaultValue).trim();
    }

    /** Returns the target browser name (for example, {@code firefox} or {@code chrome}). */
    public static String getBrowser() {
        return get("browser", "firefox");
    }

    /** Returns whether the browser should run in headless mode. */
    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless", "false"));
    }

    /** Returns the base URL under test. */
    public static String getBaseUrl() {
        return get("base.url", "");
    }

    /** Returns the default explicit wait timeout in seconds. */
    public static long getTimeoutSeconds() {
        return Long.parseLong(get("timeout.seconds", "10"));
    }
}
