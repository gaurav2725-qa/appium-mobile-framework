package com.mobile.automation.pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class HomeScreen extends BasePage {

    private static final Logger logger =
            LoggerFactory.getLogger(HomeScreen.class);

    private static final By MENU_ITEMS =
            By.className("android.widget.TextView");
    private static final By ACCESSIBILITY_ITEM =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"Accessibility\")");
    private static final By SYSTEM_UI_NOT_RESPONDING =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"System UI isn't responding\")");

    @Step("Get all menu items")
    public List<String> getMenuItemTexts() {
        logger.info("Getting all menu items");
        waitForMenuReady();
        List<WebElement> items = findElements(MENU_ITEMS);
        return items.stream()
                .map(WebElement::getText)
                .filter(text -> !text.isEmpty())
                .toList();
    }

    @Step("Click menu item: {itemText}")
    public void clickMenuItem(String itemText) {
        logger.info("Clicking menu item: {}", itemText);
        List<WebElement> items = findElements(MENU_ITEMS);
        items.stream()
                .filter(el -> el.getText().equals(itemText))
                .findFirst()
                .ifPresent(this::click);
    }

    @Step("Check if menu item exists: {itemText}")
    public boolean isMenuItemDisplayed(String itemText) {
        waitForMenuReady();
        return wait.until(d -> d.findElements(MENU_ITEMS).stream()
                .anyMatch(item -> itemText.equals(item.getText())));
    }

    private void waitForMenuReady() {
        wait.until(d -> !d.findElements(ACCESSIBILITY_ITEM).isEmpty()
                || !d.findElements(SYSTEM_UI_NOT_RESPONDING).isEmpty());
        if (!driver.findElements(SYSTEM_UI_NOT_RESPONDING).isEmpty()) {
            throw new IllegalStateException(
                    "Android System UI is not responding; inspect the attached emulator diagnostics");
        }
    }

    @Step("Get current activity")
    public String getActivity() {
        return driver.currentActivity();
    }
}