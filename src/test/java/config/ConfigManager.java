package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Thread-safe, environment-aware configuration loader.
 * <p>
 * Environment is selected via the "env" system property (defaults to "qa"):
 *   mvn test -Denv=staging
 * <p>
 * Any property can be overridden at runtime without touching the properties
 * file, e.g. for secrets that must never be committed to source control:
 *   mvn test -Denv=qa -Dauth.token=xxxxx
 * <p>
 * Each thread gets its own Properties instance so parallel test execution
 * (testng.xml parallel="methods") never sees another thread's config.
 */
public final class ConfigManager {

    private static final String DEFAULT_ENV = "qa";
    private static final ThreadLocal<Properties> PROPERTIES = new ThreadLocal<>();

    private ConfigManager() {
    }

    private static Properties properties() {
        Properties props = PROPERTIES.get();
        if (props == null) {
            String env = System.getProperty("env", DEFAULT_ENV).toLowerCase();
            String path = "src/test/resources/config/config-" + env + ".properties";
            props = new Properties();
            try (FileInputStream fis = new FileInputStream(path)) {
                props.load(fis);
            } catch (IOException e) {
                throw new IllegalStateException(
                        "Unable to load configuration for env '" + env + "' at " + path
                                + ". Check that the file exists and -Denv points to a valid environment.", e);
            }
            PROPERTIES.set(props);
        }
        return props;
    }

    /** Reloads config for the current thread on next access (useful between test classes if env changes). */
    public static void reset() {
        PROPERTIES.remove();
    }

    /**
     * Resolves a property, giving precedence to a JVM system property of the
     * same name (so secrets/overrides never need to touch the properties file).
     */
    public static String get(String key) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        String value = properties().getProperty(key);
        if (value == null) {
            throw new IllegalStateException("Missing required config key: " + key);
        }
        return value;
    }

    public static String get(String key, String defaultValue) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        return properties().getProperty(key, defaultValue);
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static long getLong(String key, long defaultValue) {
        String value = properties().getProperty(key);
        return value == null ? defaultValue : Long.parseLong(value);
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static String currentEnv() {
        return get("env.name", System.getProperty("env", DEFAULT_ENV));
    }
}
