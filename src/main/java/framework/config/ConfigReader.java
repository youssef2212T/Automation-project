package framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) {
                PROPS.load(in);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read config.properties", e);
        }
    }

    private ConfigReader() {
    }

    private static String get(String key, String defaultValue) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override.trim();
        }
        return PROPS.getProperty(key, defaultValue).trim();
    }

    public static String baseUrl() {
        String url = get("base.url", "https://automationexercise.com");
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public static String homeUrl() {
        return baseUrl() + "/";
    }

    public static String browser() {
        return get("browser", "firefox").toLowerCase();
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless", "false"));
    }

    public static int explicitWaitSeconds() {
        return Integer.parseInt(get("explicit.wait.seconds", "15"));
    }

    public static int pageLoadTimeoutSeconds() {
        return Integer.parseInt(get("page.load.timeout.seconds", "60"));
    }

    public static String adblockExtensionPath() {
        return get("adblock.extension.path", "");
    }
}
