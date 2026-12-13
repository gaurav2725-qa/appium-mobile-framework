package com.mobile.automation.pages;

import com.mobile.automation.config.ConfigManager;
import com.mobile.automation.driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class BasePage {

    private static final Logger logger =
            LoggerFactory.getLogger(BasePage.class);

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigManager.getInstance()
                        .getInt("explicit.wait", 30)));
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        logger.info("Clicking element");
        element.click();
    }

    protected void click(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));
        logger.info("Clicking: {}", locator);
        element.click();
    }

    protected String getText(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    protected WebElement findElement(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void scrollDown() {
        driver.executeScript("mobile: scrollGesture", Map.of(
                "left", 100, "top", 100,
                "width", 200, "height", 200,
                "direction", "down",
                "percent", 3.0
        ));
        logger.info("Scrolled down");
    }

    protected String getCurrentActivity() {
        return driver.currentActivity();
    }
}