package com.mobile.automation.base;

import com.mobile.automation.driver.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp(java.lang.reflect.Method method) {
        logger.info("========== TEST STARTING: {} ==========",
                method.getName());
        DriverManager.initDriver();
        logger.info("AndroidDriver ready");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("TEST FAILED: {}", result.getName());
        }
        DriverManager.quitDriver();
        logger.info("========== TEST COMPLETE: {} ==========",
                result.getName());
    }
}