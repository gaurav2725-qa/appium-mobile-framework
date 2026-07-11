package com.mobile.automation.pages;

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

    @Step("Get all menu items")
    public List<String> getMenuItemTexts() {
        logger.info("Getting all menu items");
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
        List<WebElement> items = findElements(MENU_ITEMS);
        return items.stream()
                .anyMatch(el -> el.getText().equals(itemText));
    }

    @Step("Get current activity")
    public String getActivity() {
        return driver.currentActivity();
    }
}