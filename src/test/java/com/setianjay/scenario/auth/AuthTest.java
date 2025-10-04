package com.setianjay.scenario.auth;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.annotations.TestInformation;
import com.setianjay.base.BaseTest;
import com.setianjay.data.AuthDataProvider;
import com.setianjay.model.data.auth.AuthTestData;
import com.setianjay.model.response.auth.AuthResponse;
import com.setianjay.service.AuthService;
import com.setianjay.util.JsonUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class AuthTest extends BaseTest {
    private AuthService authService;
    private String username;
    private String password;

    @Override
    protected void customSetupBeforeClass() {
        authService = new AuthService();
    }

    @Override
    protected void customTearDownAfterMethod() {
        username = null;
        password = null;
    }

    @Override
    protected void customTearDownAfterClass() {
        authService = null;
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Valid login with right username and password")
    public void validLoginWithRightUsernameAndPassword(AuthTestData authTestData) throws JsonProcessingException {
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertNotNull(authResponse.getToken());
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Valid login to check valid token")
    public void validLoginToCheckValidToken(AuthTestData authTestData) throws JsonProcessingException {
        int VALID_TOKEN_LENGTH = 15;
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertNotNull(authResponse.getToken());
        assertEquals(authResponse.getToken().length(), VALID_TOKEN_LENGTH);
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Invalid login with empty username")
    public void invalidLoginWithEmptyUsername(AuthTestData authTestData) throws JsonProcessingException {
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertEquals(authResponse.getReason(), authTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Invalid login with empty password")
    public void invalidLoginWithEmptyPassword(AuthTestData authTestData) throws JsonProcessingException {
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertEquals(authResponse.getReason(), authTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Invalid login with empty username and password")
    public void invalidLoginWithEmptyUsernameAndPassword(AuthTestData authTestData) throws JsonProcessingException {
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertEquals(authResponse.getReason(), authTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Invalid login with null username")
    public void invalidLoginWithNullUsername(AuthTestData authTestData) throws JsonProcessingException {
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertEquals(authResponse.getReason(), authTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Invalid login with null password")
    public void invalidLoginWithNullPassword(AuthTestData authTestData) throws JsonProcessingException {
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertEquals(authResponse.getReason(), authTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "authTestData", dataProviderClass = AuthDataProvider.class)
    @TestInformation(testCase = "Invalid login with null username and password")
    public void invalidLoginWithNullUsernameAndPassword(AuthTestData authTestData) throws JsonProcessingException {
        username = authTestData.getRequest().getUsername();
        password = authTestData.getRequest().getPassword();
        Response response = authService.loginService(username, password);
        AuthResponse authResponse = JsonUtils.fromJson(response.asString(), AuthResponse.class);

        assertEquals(response.getStatusCode(), authTestData.getExpected().getStatusCode());
        assertEquals(authResponse.getReason(), authTestData.getExpected().getMessage());
    }
}
