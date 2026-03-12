package io.github.lukakurkhuli.aqa.core;

public final class Config {
    private Config() {}

    public static String baseUrl() {
        return get("baseUrl", "https://www.saucedemo.com/");
    }

    public static String browser() {
        return get("browser", "chrome");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless", "true"));
    }

    private static String get(String key, String defaultValue) {
        String value = System.getProperty(key);
        return (value == null || value.isBlank()) ? defaultValue : value.trim();
    }
}

