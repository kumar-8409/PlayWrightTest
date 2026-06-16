package com.example.config;

public final class TestConfig {
    private TestConfig() {
    }

    public static String browserName() {
        return System.getProperty("browser", "chromium").trim().toLowerCase();
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static String baseUrl() {
        return System.getProperty("baseUrl", "https://playwright.dev");
    }

    public static int defaultTimeoutMillis() {
        return Integer.parseInt(System.getProperty("timeout", "30000"));
    }
}
