package com.mobile.automation.base;

import com.mobile.automation.driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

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
            attachFailureDiagnostics();
        }
        DriverManager.quitDriver();
        logger.info("========== TEST COMPLETE: {} ==========",
                result.getName());
    }

    private void attachFailureDiagnostics() {
        AndroidDriver driver = DriverManager.getDriver();
        if (driver == null) {
            return;
        }

        try {
            byte[] pageSource = driver.getPageSource()
                    .getBytes(StandardCharsets.UTF_8);
            Allure.addAttachment("Appium page source", "application/xml",
                    new ByteArrayInputStream(pageSource), ".xml");
        } catch (WebDriverException e) {
            logger.warn("Unable to capture Appium page source", e);
        }

        try {
            byte[] screenshot = driver.getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Appium screenshot", "image/png",
                    new ByteArrayInputStream(screenshot), ".png");
        } catch (WebDriverException e) {
            logger.warn("Unable to capture Appium screenshot", e);
        }
    }
}