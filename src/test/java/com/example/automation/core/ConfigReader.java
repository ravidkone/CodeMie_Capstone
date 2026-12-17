package com.example.automation.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPS = new Properties();
    private static boolean loaded = false;

    private ConfigReader() {}

    private static synchronized void loadOnce() {
        if (loaded) return;

        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new IllegalStateException("config.properties not found in src/test/resources");
            }
            PROPS.load(is);
            loaded = true;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        loadOnce();

        // allow override via environment variables and JVM properties
        String sysProp = System.getProperty(key);
        if (sysProp != null && !sysProp.isBlank()) return sysProp;

        String envKey = key.toUpperCase().replace('.', '_');
        String env = System.getenv(envKey);
        if (env != null && !env.isBlank()) return env;

        String value = PROPS.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing config key: " + key);
        }
        return value.trim();
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static String requireNonBlank(String key) {
        String val = get(key);
        if (val.isBlank()) throw new IllegalArgumentException("Config key is blank: " + key);
        return val;
    }
}
