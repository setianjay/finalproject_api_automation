package com.setianjay.config;

import com.setianjay.config.manager.DotEnvManager;
import com.setianjay.config.manager.RestAssuredManager;
import com.setianjay.util.LoggerUtils;
import org.slf4j.Logger;

public class AppConfig {
    private static final Logger logger = LoggerUtils.getLogger(AppConfig.class);
    private static boolean isFullyInitialized = false;

    private AppConfig() {
        throw new UnsupportedOperationException("JsonUtils is a utility class and cannot be instantiated");
    }

    public static void initializeAll() {
        if (!isFullyInitialized) {
            try {
                logger.info("Starting application configuration initialization...");

                // Initialize DotEnv
                DotEnvManager.initialize();

                // Initialize RestAssured
                RestAssuredManager.initialize(DotEnvManager.get(DotEnvManager.BASE_PATH, RestAssuredManager.DEFAULT_BASE_PATH));

                isFullyInitialized = true;
                logger.info("Application configuration initialization completed successfully");

                // Log configuration summary
                logConfigurationSummary();

            } catch (Exception e) {
                logger.error("Application configuration initialization failed", e);
                throw new RuntimeException("Application setup failed", e);
            }
        } else {
            logger.debug("Application already fully initialized, skipping...");
        }
    }

    /**
     * Cleanup semua application configurations
     */
    public static void cleanupAll() {
        try {
            logger.info("Starting application configuration cleanup...");

            // Cleanup
            RestAssuredManager.cleanup();
            DotEnvManager.cleanup();
            isFullyInitialized = false;

            logger.info("Application configuration cleanup completed successfully");

        } catch (Exception e) {
            logger.error("Failed during application configuration cleanup", e);
        }
    }

    /**
     * Check if all configurations are initialized
     *
     * @return true if fully initialized
     */
    public static boolean isFullyInitialized() {
        return isFullyInitialized &&
                DotEnvManager.isInitialized() &&
                RestAssuredManager.isInitialized();
    }

    /**
     * Reinitialize semua configurations
     * Useful untuk testing atau dynamic reconfiguration
     */
    public static void reinitialize() {
        logger.info("Reinitializing application configuration...");
        cleanupAll();
        initializeAll();
    }

    /**
     * Log configuration summary
     */
    private static void logConfigurationSummary() {
        logger.info("=== Configuration Summary ===");
        logger.info("DotEnv Initialized: {}", DotEnvManager.isInitialized());
        logger.info("RestAssured Initialized: {}", RestAssuredManager.isInitialized());
        logger.info("Current Base URI: {}", RestAssuredManager.getCurrentBaseUri());
        logger.info("Fully Initialized: {}", isFullyInitialized());
        logger.info("============================");
    }

}
