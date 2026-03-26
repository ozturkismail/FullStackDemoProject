package config;

public class ConfigManager {

    public static String getBaseUrl() {
        return System.getProperty("baseUrl", "http://localhost:8080");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static int getSlowMo() {
        return Integer.parseInt(System.getProperty("slowMo", "0"));
    }
}