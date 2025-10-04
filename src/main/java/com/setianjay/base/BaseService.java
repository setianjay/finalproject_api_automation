package com.setianjay.base;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.config.manager.RestAssuredManager;
import com.setianjay.enums.HttpMethod;
import com.setianjay.util.JsonUtils;
import com.setianjay.util.LoggerUtils;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;

import java.util.Map;

import static io.restassured.RestAssured.given;

public abstract class BaseService {
    protected final Logger logger = LoggerUtils.getLogger(this.getClass());

    /**
     * Get default request specification
     */
    protected RequestSpecification getRequest() {
        return given()
                .contentType("application/json")
                .accept("application/json")
                .header("Accept-Encoding", "gzip, deflate")
                .header("Accept-Language", "en-US,en;q=0.5")
                .header("X-Requested-With", "XMLHttpRequest");
    }

    /**
     * Get request specification with authentication token
     */
    protected RequestSpecification getAuthRequest(String token) {
        return getRequest()
                .header("Authorization", "Bearer " + token);
    }

    /**
     * Execute HTTP request with full flexibility
     */
    protected Response execute(
            HttpMethod httpMethod,
            String endpoint,
            Object requestBody,
            Map<String, Object> customHeaders,
            Map<String, Object> queryParams,
            Map<String, Object> pathParams,
            String token) throws JsonProcessingException {

        RequestSpecification request = token != null ? getAuthRequest(token) : getRequest();

        // Add custom headers
        if (customHeaders != null && !customHeaders.isEmpty()) {
            request.headers(customHeaders);
            logger.info(customHeaders.toString());
        }

        // Add request body
        if (requestBody != null) {
            String requestBodyJson = JsonUtils.toJson(requestBody);
            logger.info("Request: {}", requestBodyJson);
            request.body(requestBodyJson);
        }

        // Add query parameters
        if (queryParams != null && !queryParams.isEmpty()) {
            request.queryParams(queryParams);
            logger.info("Query Param: {}", queryParams);
        }

        // Add path parameters
        if (pathParams != null && !pathParams.isEmpty()) {
            request.pathParams(pathParams);
            logger.info("Path Params: {}", pathParams);
        }

        String fullEndpoint = RestAssuredManager.getCurrentBaseUri() + endpoint;
        LoggerUtils.startPerformanceTracking("duration");

        Response response = switch (httpMethod) {
            case GET -> request.when().get(fullEndpoint);
            case POST -> request.when().post(fullEndpoint);
            case PUT -> request.when().put(fullEndpoint);
            case PATCH -> request.when().patch(fullEndpoint);
            case DELETE -> request.when().delete(fullEndpoint);
            default -> throw new IllegalArgumentException("Unsupported HTTP method: " + httpMethod);
        };

        LoggerUtils.endPerformanceTracking(logger, "duration", fullEndpoint);
        logger.info("Response: {}", response.asString());

        return response;
    }

    /**
     * Simplified execute for common cases
     */
    protected Response executeSimple(HttpMethod method, String endpoint, Object body, String token) throws JsonProcessingException {
        return execute(method, endpoint, body, null, null, null, token);
    }
}
