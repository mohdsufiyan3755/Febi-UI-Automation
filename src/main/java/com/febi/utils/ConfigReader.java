package com.febi.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.febi.constants.FrameworkConstants;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(FrameworkConstants.CONFIG_FILE)) {
            if (input == null) {
                throw new RuntimeException("Config file not found: " + FrameworkConstants.CONFIG_FILE);
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config file", e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String value = System.getProperty(key);
        if (value != null && !value.isBlank()) return value;
        value = System.getenv(key.toUpperCase().replace('.', '_'));
        if (value != null && !value.isBlank()) return value;
        return PROPERTIES.getProperty(key);
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
