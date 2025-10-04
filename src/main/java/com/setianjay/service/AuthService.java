package com.setianjay.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.base.BaseService;
import com.setianjay.config.manager.DotEnvManager;
import com.setianjay.model.request.auth.AuthRequest;
import com.setianjay.model.response.auth.AuthResponse;
import com.setianjay.util.JsonUtils;
import io.restassured.response.Response;

import static com.setianjay.enums.HttpMethod.POST;

public class AuthService extends BaseService {

    public Response loginService(String username, String password) throws JsonProcessingException {
        AuthRequest authRequest = new AuthRequest(username, password);
        return execute(POST, "/auth", authRequest, null, null, null, null);
    }

    /**
     * Generate token - Helper method for tests
     */
    public String generateToken() {
        try {
            String username = DotEnvManager.get(DotEnvManager.USERNAME);
            String password = DotEnvManager.get(DotEnvManager.PASSWORD);
            Response response = loginService(username, password);
            AuthResponse authResponse = JsonUtils.fromJson(response.body().asString(), AuthResponse.class);
            return authResponse.getToken();
        } catch (JsonProcessingException e) {
            logger.error("Failed to generate token", e);
            throw new RuntimeException("Token generation failed", e);
        }
    }
}
