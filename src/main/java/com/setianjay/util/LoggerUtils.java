package com.setianjay.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


public class LoggerUtils {

    // Common MDC keys
    private static final String OPERATION_ID_KEY = "operationId";
    private static final String CONTEXT_KEY = "context";
    private static final String USER_ID_KEY = "userId";
    private static final String SESSION_ID_KEY = "sessionId";
    private static final String THREAD_ID_KEY = "threadId";
    private static final String MODULE_KEY = "module";

    // Performance tracking
    private static final Map<String, Long> performanceTracker = new ConcurrentHashMap<>();

    // Private constructor untuk utility class
    private LoggerUtils() {
        throw new UnsupportedOperationException("LoggerUtils is a utility class and cannot be instantiated");
    }

    // ========== LOGGER FACTORY METHODS ==========

    /**
     * Get logger instance untuk specific class
     * @param clazz Class yang membutuhkan logger
     * @return Logger instance
     */
    public static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }

    /**
     * Get logger instance dengan custom name
     * @param name Logger name
     * @return Logger instance
     */
    public static Logger getLogger(String name) {
        return LoggerFactory.getLogger(name);
    }

    // ========== MDC CONTEXT MANAGEMENT ==========

    /**
     * Set operation context dengan auto-generated operation ID
     * @param context Context name (e.g., "UserService", "PaymentProcessing")
     * @param module Module name (e.g., "authentication", "payment")
     * @return Generated operation ID
     */
    public static String setOperationContext(String context, String module) {
        String operationId = generateOperationId();
        setOperationContext(operationId, context, module);
        return operationId;
    }

    /**
     * Set operation context dengan specific operation ID
     * @param operationId Unique operation identifier
     * @param context Context name
     * @param module Module name
     */
    private static void setOperationContext(String operationId, String context, String module) {
        String threadId = Thread.currentThread().getName();

        MDC.put(OPERATION_ID_KEY, operationId);
        MDC.put(CONTEXT_KEY, context);
        MDC.put(MODULE_KEY, module);
        MDC.put(THREAD_ID_KEY, threadId);
    }

    /**
     * Set user context untuk tracking user-specific operations
     * @param userId User identifier
     * @param sessionId Session identifier (optional)
     */
    public static void setUserContext(String userId, String sessionId) {
        MDC.put(USER_ID_KEY, userId);
        if (sessionId != null && !sessionId.trim().isEmpty()) {
            MDC.put(SESSION_ID_KEY, sessionId);
        }
    }

    /**
     * Set custom MDC property
     * @param key Property key
     * @param value Property value
     */
    public static void setMdcProperty(String key, String value) {
        if (key != null && value != null) {
            MDC.put(key, value);
        }
    }

    /**
     * Get current operation ID dari MDC
     * @return Current operation ID atau null jika tidak ada
     */
    public static String getCurrentOperationId() {
        return MDC.get(OPERATION_ID_KEY);
    }

    /**
     * Get current context dari MDC
     * @return Current context atau null jika tidak ada
     */
    public static String getCurrentContext() {
        return MDC.get(CONTEXT_KEY);
    }

    /**
     * Get current user ID dari MDC
     * @return Current user ID atau null jika tidak ada
     */
    public static String getCurrentUserId() {
        return MDC.get(USER_ID_KEY);
    }

    /**
     * Clear all MDC context
     */
    public static void clearAllContext() {
        MDC.clear();
    }

    /**
     * Clear operation context dari MDC
     */
    public static void clearOperationContext() {
        MDC.remove(OPERATION_ID_KEY);
        MDC.remove(CONTEXT_KEY);
        MDC.remove(MODULE_KEY);
        MDC.remove(THREAD_ID_KEY);
    }

    /**
     * Clear user context dari MDC
     */
    public static void clearUserContext() {
        MDC.remove(USER_ID_KEY);
        MDC.remove(SESSION_ID_KEY);
    }

    /**
     * Clear specific MDC property
     * @param key Property key to remove
     */
    public static void clearMdcProperty(String key) {
        if (key != null) {
            MDC.remove(key);
        }
    }

    // ========== CONVENIENCE LOGGING METHODS ==========

    /**
     * Log operation start dengan context
     * @param logger Logger instance
     * @param operationName Operation name
     * @param description Optional description
     */
    public static void logOperationStart(Logger logger, String operationName, String description) {
        String operationId = getCurrentOperationId();
        if (description != null && !description.trim().isEmpty()) {
            logger.info("🚀 Starting operation: {} - {} [OpID: {}]", operationName, description, operationId);
        } else {
            logger.info("🚀 Starting operation: {} [OpID: {}]", operationName, operationId);
        }
    }

    /**
     * Log operation completion dengan context
     * @param logger Logger instance
     * @param operationName Operation name
     * @param success Operation success status
     */
    public static void logOperationEnd(Logger logger, String operationName, boolean success) {
        String operationId = getCurrentOperationId();
        String status = success ? "✅" : "❌";
        String statusText = success ? "Completed" : "Failed";

        logger.info("{} {} operation: {} [OpID: {}]", status, statusText, operationName, operationId);
    }

    /**
     * Log operation completion dengan duration
     * @param logger Logger instance
     * @param operationName Operation name
     * @param success Operation success status
     * @param durationMs Duration in milliseconds
     */
    public static void logOperationEnd(Logger logger, String operationName, boolean success, long durationMs) {
        String operationId = getCurrentOperationId();
        String status = success ? "✅" : "❌";
        String statusText = success ? "Completed" : "Failed";

        logger.info("{} {} operation: {} in {}ms [OpID: {}]",
                status, statusText, operationName, durationMs, operationId);
    }

    /**
     * Log error dengan context dan exception details
     * @param logger Logger instance
     * @param operationName Operation name
     * @param throwable Exception that occurred
     */
    public static void logError(Logger logger, String operationName, Throwable throwable) {
        String operationId = getCurrentOperationId();
        logger.error("❌ Error in operation: {} [OpID: {}] - {}",
                operationName, operationId, formatException(throwable), throwable);
    }

    /**
     * Log warning dengan context
     * @param logger Logger instance
     * @param message Warning message
     * @param details Optional details
     */
    public static void logWarning(Logger logger, String message, String details) {
        String operationId = getCurrentOperationId();
        if (details != null && !details.trim().isEmpty()) {
            logger.warn("⚠️ Warning: {} - {} [OpID: {}]", message, details, operationId);
        } else {
            logger.warn("⚠️ Warning: {} [OpID: {}]", message, operationId);
        }
    }

    /**
     * Log business event
     * @param logger Logger instance
     * @param eventName Event name
     * @param eventData Event data (will be masked if contains sensitive info)
     */
    public static void logBusinessEvent(Logger logger, String eventName, String eventData) {
        String operationId = getCurrentOperationId();
        String userId = getCurrentUserId();

        String maskedData = maskSensitiveData(eventData, "password", "token", "secret", "key");

        if (userId != null) {
            logger.info("📊 Business Event: {} by user {} [OpID: {}] - Data: {}",
                    eventName, userId, operationId, maskedData);
        } else {
            logger.info("📊 Business Event: {} [OpID: {}] - Data: {}",
                    eventName, operationId, maskedData);
        }
    }

    // ========== PERFORMANCE TRACKING ==========

    /**
     * Start performance tracking untuk operation
     * @param operationKey Unique key untuk operation
     */
    public static void startPerformanceTracking(String operationKey) {
        performanceTracker.put(operationKey, System.currentTimeMillis());
    }

    /**
     * End performance tracking dan log hasil
     * @param logger Logger instance
     * @param operationKey Operation key yang di-track
     * @param operationName Human readable operation name
     * @return Duration in milliseconds
     */
    public static long endPerformanceTracking(Logger logger, String operationKey, String operationName) {
        Long startTime = performanceTracker.remove(operationKey);
        if (startTime == null) {
            logger.warn("⚠️ Performance tracking not found for operation: {}", operationKey);
            return -1;
        }

        long duration = System.currentTimeMillis() - startTime;
        logPerformanceMetric(logger, operationName, duration);
        return duration;
    }

    /**
     * Log performance metrics
     * @param logger Logger instance
     * @param operation Operation name
     * @param durationMs Duration in milliseconds
     */
    public static void logPerformanceMetric(Logger logger, String operation, long durationMs) {
        String operationId = getCurrentOperationId();

        String performanceLevel;
        if (durationMs < 100) {
            performanceLevel = "🟢"; // Fast
        } else if (durationMs < 1000) {
            performanceLevel = "🟡"; // Moderate
        } else {
            performanceLevel = "🔴"; // Slow
        }

        logger.info("⏱️ Performance {}: {} took {}ms [OpID: {}]",
                performanceLevel, operation, durationMs, operationId);
    }

    /**
     * Execute operation dengan automatic performance tracking
     * @param logger Logger instance
     * @param operationName Operation name
     * @param operation Operation to execute
     * @param <T> Return type
     * @return Operation result
     * @throws Exception if operation fails
     */
    public static <T> T executeWithTracking(Logger logger, String operationName,
                                            ThrowingSupplier<T> operation) throws Exception {
        String trackingKey = operationName + "-" + System.currentTimeMillis();

        logOperationStart(logger, operationName, null);
        startPerformanceTracking(trackingKey);

        try {
            T result = operation.get();
            long duration = endPerformanceTracking(logger, trackingKey, operationName);
            logOperationEnd(logger, operationName, true, duration);
            return result;
        } catch (Exception e) {
            performanceTracker.remove(trackingKey); // Cleanup
            logError(logger, operationName, e);
            logOperationEnd(logger, operationName, false);
            throw e;
        }
    }

    // ========== DATA SECURITY & FORMATTING ==========

    /**
     * Mask sensitive data dalam logs
     * @param data Original data
     * @param sensitiveFields Fields to mask
     * @return Masked data
     */
    public static String maskSensitiveData(String data, String... sensitiveFields) {
        if (data == null || data.trim().isEmpty()) {
            return data;
        }

        String maskedData = data;
        for (String field : sensitiveFields) {
            // Mask JSON field values
            String jsonPattern = "(\"?" + field + "\"?\\s*[:=]\\s*[\"']?)([^\"',}\\s]+)([\"',}\\s]?)";
            maskedData = maskedData.replaceAll(jsonPattern, "$1***MASKED***$3");

            // Mask URL parameters
            String urlPattern = "(" + field + "=)([^&\\s]+)";
            maskedData = maskedData.replaceAll(urlPattern, "$1***MASKED***");
        }

        return maskedData;
    }

    /**
     * Format exception untuk logging dengan stack trace terbatas
     * @param throwable Exception to format
     * @return Formatted exception string
     */
    public static String formatException(Throwable throwable) {
        if (throwable == null) return "null";

        StringBuilder sb = new StringBuilder();
        sb.append(throwable.getClass().getSimpleName())
                .append(": ")
                .append(throwable.getMessage() != null ? throwable.getMessage() : "No message");

        if (throwable.getCause() != null) {
            sb.append(" (Caused by: ")
                    .append(throwable.getCause().getClass().getSimpleName())
                    .append(": ")
                    .append(throwable.getCause().getMessage() != null ?
                            throwable.getCause().getMessage() : "No message")
                    .append(")");
        }

        return sb.toString();
    }

    /**
     * Format exception dengan stack trace
     * @param throwable Exception to format
     * @param includeStackTrace Whether to include stack trace
     * @return Formatted exception string
     */
    public static String formatException(Throwable throwable, boolean includeStackTrace) {
        if (!includeStackTrace) {
            return formatException(throwable);
        }

        if (throwable == null) return "null";

        StringBuilder sb = new StringBuilder();
        sb.append(formatException(throwable));

        if (throwable.getStackTrace() != null && throwable.getStackTrace().length > 0) {
            sb.append(" | Stack: ");
            // Limit stack trace untuk readability
            int limit = Math.min(3, throwable.getStackTrace().length);
            for (int i = 0; i < limit; i++) {
                if (i > 0) sb.append(" -> ");
                StackTraceElement element = throwable.getStackTrace()[i];
                sb.append(element.getClassName())
                        .append(".")
                        .append(element.getMethodName())
                        .append("(")
                        .append(element.getLineNumber())
                        .append(")");
            }
        }

        return sb.toString();
    }

    /**
     * Truncate long strings untuk logging
     * @param data Original data
     * @param maxLength Maximum length
     * @return Truncated data
     */
    public static String truncateForLogging(String data, int maxLength) {
        if (data == null) return null;
        if (data.length() <= maxLength) return data;

        return data.substring(0, maxLength) + "... (truncated " +
                (data.length() - maxLength) + " chars)";
    }

    // ========== UTILITY METHODS ==========

    /**
     * Generate unique operation ID
     * @return Generated operation ID
     */
    private static String generateOperationId() {
        return "OP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    /**
     * Get current timestamp untuk logging
     * @return Current timestamp in ISO format
     */
    public static String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    /**
     * Get current timestamp dengan custom format
     * @param pattern DateTime pattern
     * @return Formatted timestamp
     */
    public static String getCurrentTimestamp(String pattern) {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * Check if current context has operation ID
     * @return true if operation ID exists in MDC
     */
    public static boolean hasOperationContext() {
        return getCurrentOperationId() != null;
    }

    /**
     * Get all current MDC properties as Map
     * @return Copy of current MDC properties
     */
    public static Map<String, String> getCurrentMdcProperties() {
        return MDC.getCopyOfContextMap();
    }

    // ========== FUNCTIONAL INTERFACE ==========

    /**
     * Functional interface untuk operations yang bisa throw exception
     * @param <T> Return type
     */
    @FunctionalInterface
    public interface ThrowingSupplier<T> {
        T get() throws Exception;
    }

}
