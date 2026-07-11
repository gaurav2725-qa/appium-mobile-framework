package com.mobile.automation.driver;

import com.mobile.automation.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static final Logger logger =
            LoggerFactory.getLogger(DriverManager.class);

    private static final ThreadLocal<AndroidDriver> driverThread =
            new ThreadLocal<>();

    private DriverManager() {}

    public static void initDriver() {
        try {
            ConfigManager config = ConfigManager.getInstance();

            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName(config.get("device.name"))
                    .setPlatformVersion(config.get("platform.version"))
                    .setAppPackage(config.get("app.package"))
                    .setAppActivity(config.get("app.activity"))
                    .setAutoGrantPermissions(true)
                    .setNoReset(false)
                    .setFullReset(false);

            String serverUrl = config.get("appium.server.url");
            logger.info("Connecting to Appium server: {}", serverUrl);

            AndroidDriver driver = new AndroidDriver(
                    new URL(serverUrl), options);

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(
                            config.getInt("implicit.wait", 10)));

            driverThread.set(driver);
            logger.info("AndroidDriver initialised successfully");

        } catch (MalformedURLException e) {
            throw new RuntimeException(
                    "Invalid Appium server URL", e);
        }
    }

    public static AndroidDriver getDriver() {
        return driverThread.get();
    }

    public static void quitDriver() {
        AndroidDriver driver = driverThread.get();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
            logger.info("AndroidDriver quit successfully");
        }
    }
}