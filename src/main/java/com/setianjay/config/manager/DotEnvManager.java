package com.setianjay.config.manager;

import com.setianjay.util.LoggerUtils;
import io.github.cdimascio.dotenv.Dotenv;
import lombok.Getter;
import org.slf4j.Logger;

public class DotEnvManager {
    public static final String BASE_PATH = "BASE_PATH";
    public static final String HTTP_CONNECTION_TIMEOUT = "HTTP_CONNECTION_TIMEOUT";
    public static final String HTTP_SOCKET_TIMEOUT = "HTTP_SOCKET_TIMEOUT";
    public static final String HTTP_MAX_CONNECTIONS = "HTTP_MAX_CONNECTIONS";
    public static final String HTTP_MAX_PER_ROUTE = "HTTP_MAX_PER_ROUTE";
    public static final String DATA_PATH = "DATA_PATH";
    public static final String USERNAME = "USERNAME";
    public static final String PASSWORD = "PASSWORD";

    private static final Logger logger = LoggerUtils.getLogger(DotEnvManager.class);
    private static Dotenv dotenv;
    /**
     * -- GETTER --
     *  Check if DotEnv is initialized
     *
     */
    @Getter
    private static boolean isInitialized = false;

    private DotEnvManager() {
        throw new UnsupportedOperationException("DotEnvManager is a utility class and cannot be instantiated");
    }

    /**
     * Initialize DotEnv configuration
     */
    public static void initialize() {
        if (!isInitialized) {
            try {
                logger.info("Initializing DotEnv configuration...");

                dotenv = Dotenv.configure()
                        .directory("./")  // Root directory
                        .filename(".env") // File name
                        .ignoreIfMalformed()
                        .ignoreIfMissing()
                        .load();

                isInitialized = true;
                logger.info("DotEnv configuration initialized successfully");

                // Log loaded environment info (tanpa expose sensitive data)
                logEnvironmentInfo();

            } catch (Exception e) {
                logger.error("DotEnv configuration initialization failed", e);
                throw new RuntimeException("DotEnv setup failed", e);
            }
        } else {
            logger.debug("DotEnv already initialized, skipping...");
        }
    }

    /**
     * Get environment variable value
     * @param key Environment variable key
     * @return Environment variable value
     */
    public static String get(String key) {
        if (!isInitialized) {
            logger.warn("DotEnv not initialized, attempting to initialize...");
            initialize();
        }

        String value = dotenv != null ? dotenv.get(key) : System.getenv(key);

        if (value == null) {
            logger.warn("Environment variable '{}' not found", key);
        }

        return value;
    }

    /**
     * Get environment variable with default value
     * @param key Environment variable key
     * @param defaultValue Default value if key not found
     * @return Environment variable value or default value
     */
    public static String get(String key, String defaultValue) {
        String value = get(key);
        return value != null ? value : defaultValue;
    }

    /**
     * Get environment variable as integer
     * @param key Environment variable key
     * @param defaultValue Default value if key not found or invalid
     * @return Integer value
     */
    public static int getInt(String key, int defaultValue) {
        try {
            String value = get(key);
            return value != null ? Integer.parseInt(value) : defaultValue;
        } catch (NumberFormatException e) {
            logger.warn("Invalid integer value for key '{}', using default: {}", key, defaultValue);
            return defaultValue;
        }
    }

    /**
     * Get environment variable as boolean
     * @param key Environment variable key
     * @param defaultValue Default value if key not found
     * @return Boolean value
     */
    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key);
        if (value == null) {
            return defaultValue;
        }
        return "true".equalsIgnoreCase(value) || "1".equals(value);
    }

    /**
     * Check if environment variable exists
     * @param key Environment variable key
     * @return true if exists
     */
    public static boolean exists(String key) {
        return get(key) != null;
    }

    /**
     * Get current environment (dev, staging, prod, etc.)
     * @return Current environment
     */
    public static String getCurrentEnvironment() {
        return get("ENVIRONMENT", "development");
    }

    /**
     * Check if current environment is development
     * @return true if development environment
     */
    public static boolean isDevelopment() {
        return "development".equalsIgnoreCase(getCurrentEnvironment()) ||
                "dev".equalsIgnoreCase(getCurrentEnvironment());
    }

    /**
     * Check if current environment is production
     * @return true if production environment
     */
    public static boolean isProduction() {
        return "production".equalsIgnoreCase(getCurrentEnvironment()) ||
                "prod".equalsIgnoreCase(getCurrentEnvironment());
    }

    /**
     * Cleanup DotEnv resources
     */
    public static void cleanup() {
        try {
            if (isInitialized) {
                logger.info("Cleaning up DotEnv configuration...");

                dotenv = null;
                isInitialized = false;

                logger.info("DotEnv cleanup completed successfully");
            }
        } catch (Exception e) {
            logger.error("Failed during DotEnv cleanup", e);
        }
    }

    /**
     * Log environment information (without sensitive data)
     */
    private static void logEnvironmentInfo() {
        logger.info("Current environment: {}", getCurrentEnvironment());
        logger.info("DotEnv entries loaded: {}", dotenv != null ? dotenv.entries().size() : 0);

        // Log non-sensitive environment variables
        String[] safeKeys = {"ENVIRONMENT", "APP_NAME", "LOG_LEVEL", "DEBUG_MODE"};
        for (String key : safeKeys) {
            String value = get(key);
            if (value != null) {
                logger.debug("{}={}", key, value);
            }
        }
    }

    /**
     * Reload DotEnv configuration
     * Useful untuk testing atau dynamic configuration changes
     */
    public static void reload() {
        logger.info("Reloading DotEnv configuration...");
        cleanup();
        initialize();
    }
}
