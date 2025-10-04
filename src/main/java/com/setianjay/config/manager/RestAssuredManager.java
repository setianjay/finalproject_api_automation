package com.setianjay.config.manager;

import com.setianjay.util.LoggerUtils;
import io.restassured.RestAssured;
import io.restassured.config.ConnectionConfig;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;
import org.slf4j.Logger;

import java.util.concurrent.TimeUnit;

public class RestAssuredManager {
    private static final int DEFAULT_CONNECTION_TIMEOUT = 30000;
    private static final int DEFAULT_SOCKET_TIMEOUT = 60000;
    private static final int DEFAULT_MAX_CONNECTION = 100;
    private static final int DEFAULT_MAX_PER_ROUTE = 20;
    private static final long DEFAULT_IDLE_TIME = 30L;
    public static final String DEFAULT_BASE_PATH = "http://localhost:8080";

    private static final Logger logger = LoggerUtils.getLogger(RestAssuredManager.class);

    @Getter
    private static RestAssuredConfig restAssuredConfig;
    /**
     * -- GETTER --
     * Get current RestAssured specification
     *
     */
    @Getter
    private static RequestSpecification requestSpecification;

    /**
     * -- GETTER --
     * Check if RestAssured sudah diinisialisasi
     *
     */
    @Getter
    private static boolean isInitialized = false;

    private RestAssuredManager() {
        throw new UnsupportedOperationException("RestAssuredManager is a utility class and cannot be instantiated");
    }

    /**
     * Initialize RestAssured configuration
     */
    public static void initialize(String baseUri) {
        if (!isInitialized) {
            try {
                logger.info("Initializing RestAssured configuration...");

                // Setup RestAssured configuration
                setupConfiguration();
                setupSpecification();
                setBasePath(baseUri);
                isInitialized = true;

                logger.info("RestAssured configuration initialized successfully");

            } catch (Exception e) {
                logger.error("RestAssured configuration initialization failed", e);
                throw new RuntimeException("RestAssured setup failed", e);
            }
        } else {
            logger.debug("RestAssured already initialized, skipping...");
        }
    }


    /**
     * Setup RestAssured configuration
     */
    private static void setupConfiguration() {
        logger.debug("Setting up RestAssured configuration parameters...");

        // Get timeouts from environment or use defaults
        int connectionTimeout = DotEnvManager.getInt(DotEnvManager.HTTP_CONNECTION_TIMEOUT, DEFAULT_CONNECTION_TIMEOUT);
        int socketTimeout = DotEnvManager.getInt(DotEnvManager.HTTP_SOCKET_TIMEOUT, DEFAULT_SOCKET_TIMEOUT);
        int maxConnections = DotEnvManager.getInt(DotEnvManager.HTTP_MAX_CONNECTIONS, DEFAULT_MAX_CONNECTION);
        int maxPerRoute = DotEnvManager.getInt(DotEnvManager.HTTP_MAX_PER_ROUTE, DEFAULT_MAX_PER_ROUTE);

        restAssuredConfig = RestAssuredConfig.config()
                .connectionConfig(ConnectionConfig.connectionConfig()
                        .closeIdleConnectionsAfterEachResponseAfter(DEFAULT_IDLE_TIME, TimeUnit.SECONDS))
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", connectionTimeout)
                        .setParam("http.socket.timeout", socketTimeout)
                        .setParam("http.conn-manager.max-total", maxConnections)
                        .setParam("http.conn-manager.max-per-route", maxPerRoute));

        logger.debug("RestAssured configuration parameters: connectionTimeout={}ms, socketTimeout={}ms, maxConnections={}, maxPerRoute={}",
                connectionTimeout, socketTimeout, maxConnections, maxPerRoute);

        // Apply configuration to RestAssured
        RestAssured.config = restAssuredConfig;

    }

    /**
     * Setup default RestAssured specification
     *
     */
    private static void setupSpecification() {
        requestSpecification = RestAssured.given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .header("Accept-Encoding", "gzip, deflate")
                .header("Accept-Language", "en-US,en;q=0.5")
                .header("X-Requested-With", "XMLHttpRequest");
    }

    /**
     * Set base URI untuk RestAssured
     *
     * @param baseAuth Base URI yang akan digunakan
     */
    private static void setBasePath(String baseAuth) {
        if (baseAuth != null && !baseAuth.trim().isEmpty()) {
            RestAssured.baseURI = baseAuth;
            logger.info("Base URI set to: {}", baseAuth);
        } else {
            logger.warn("Base URI is null or empty, skipping...");
        }
    }

    /**
     * Set base URI from environment variable
     *
     * @param envKey Environment variable key for base URI
     */
    public static void setBasePathFromEnv(String envKey) {
        String basePath = DotEnvManager.get(envKey);
        if (basePath != null) {
            setBasePath(basePath);
        } else {
            logger.warn("Environment variable '{}' for base URI not found", envKey);
        }
    }

//    public static void setAdditionalHeader(Map<String, String> headers) {
//        requestSpecification.headers(headers);
//    }

    /**
     * Reset dan cleanup RestAssured configuration
     */
    public static void cleanup() {
        try {
            if (isInitialized) {
                logger.info("Cleaning up RestAssured configuration...");

                // Reset RestAssured
                RestAssured.reset();

                // Clear static references
                restAssuredConfig = null;
                isInitialized = false;
                requestSpecification = null;

                logger.info("RestAssured cleanup completed successfully");
            }
        } catch (Exception e) {
            logger.error("Failed during RestAssured cleanup", e);
        }
    }

    /**
     * Get current base URI
     *
     * @return Current base URI
     */
    public static String getCurrentBaseUri() {
        return RestAssured.baseURI;
    }
}
