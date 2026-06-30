package com.framework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Reads values from config.properties (browser name, base URL, waits, etc.)
 * Loaded once when the class is first used.
 */
public class ConfigReader {

    private static Properties properties;

    static {
        try {
            FileInputStream file = new FileInputStream(
                    "src/test/resources/config/config.properties");
            properties = new Properties();
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException("config.properties not found: " + e.getMessage());
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static int getInt(String key) {
        return Integer.parseInt(properties.getProperty(key));
    }
}
