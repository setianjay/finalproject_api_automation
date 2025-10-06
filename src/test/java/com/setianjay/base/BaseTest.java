package com.setianjay.base;

import com.setianjay.annotations.RequireToken;
import com.setianjay.config.AppConfig;
import com.setianjay.service.AuthService;
import com.setianjay.util.AnnotationUtil;
import com.setianjay.util.JsonUtils;
import com.setianjay.util.LoggerUtils;
import org.slf4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.*;

public abstract class BaseTest {
    private String testName;
    private String tokenAuth;

    protected Logger logger = LoggerUtils.getLogger(this.getClazz());

    @BeforeSuite
    public void setupSuite() {
        // AppConfig setup
        AppConfig.initializeAll();

        // Custom setup hook
        customSetupBeforeSuite();
    }

    @BeforeClass
    public void setupClass() {

        try {
            // Check whether the test class need token or not
            isTokenRequired();

            // Custom setup hook
            customSetupBeforeClass();

            logger.info("globalSetup completed successfully");

        } catch (Exception e) {
            logger.error("globalSetup failed", e);
            throw new RuntimeException("globalSetup failed", e);
        }
    }

    @BeforeMethod
    public void setupMethod(ITestResult result) {
        try {
            Test test = AnnotationUtil.findMethodAnnotation(
                    result.getTestClass().getRealClass(),
                    result.getMethod().getMethodName(),
                    Test.class);

            // method name
            testName = test.testName();

            // custom setup hook
            customSetupBeforeMethod();

            logger.info("Test setup completed successfully");

        } catch (Exception e) {
            logger.error("Setup failed", e);
            throw new RuntimeException("Test setup failed", e);
        }
    }

    @AfterMethod
    public void tearDownMethod() {

        try {
            // Clear request specification
            if (testName != null) {
                testName = null;
            }

            // Custom cleanup hook
            customTearDownAfterMethod();

            LoggerUtils.clearOperationContext();
        } catch (Exception e) {
            logger.error("Failed during tearDown: ", e);
        }
    }

    @AfterClass
    public void tearDownClass() {
        try {
            // Cleanup JsonUtils
//            JsonUtils.cleanup();

            // Cleanup Logger
            LoggerUtils.clearAllContext();

            // Custom cleanup hook
            customTearDownAfterClass();

            // Clear token auth
            tokenAuth = null;

            logger.info("globalTearDown completed successfully");
        } catch (Exception e) {
            logger.error("Failed during globalTearDown", e);
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        // Custom cleanup hook
        customTearDownAfterSuite();

        // AppConfig clear setup
        AppConfig.cleanupAll();
    }

    private void isTokenRequired() {
        if (getClazz().isAnnotationPresent(RequireToken.class)) {
            AuthService authService = new AuthService();
            tokenAuth = authService.generateToken();
        }
    }

    // ========== GETTER METHODS ==========

    protected Class<?> getClazz() {
        return this.getClass();
    }

    protected String getClazzName() {
        return getClazz().getSimpleName();
    }

    protected String getTestName() {
        return this.testName;
    }

    protected String getTokenAuth() {
        return this.tokenAuth;
    }

    // ========== HOOK METHODS ==========

    protected void customSetupBeforeSuite() {

    }

    protected void customTearDownAfterSuite() {

    }

    protected void customSetupBeforeClass() {

    }

    protected void customTearDownAfterClass() {

    }

    protected void customSetupBeforeMethod() {

    }

    protected void customTearDownAfterMethod() {

    }
}
