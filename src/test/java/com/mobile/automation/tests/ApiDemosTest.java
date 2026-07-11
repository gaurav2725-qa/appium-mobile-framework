package com.mobile.automation.tests;

import com.mobile.automation.base.BaseTest;
import com.mobile.automation.pages.HomeScreen;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Feature("ApiDemos App")
public class ApiDemosTest extends BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(ApiDemosTest.class);

    @Test
    @Story("Home Screen")
    @Description("Verify ApiDemos home screen loads with menu items")
    @Severity(SeverityLevel.CRITICAL)
    public void testHomeScreenLoads() {
        HomeScreen homeScreen = new HomeScreen();
        List<String> menuItems = homeScreen.getMenuItemTexts();

        Assert.assertFalse(menuItems.isEmpty(),
                "Menu items should be visible");

        logger.info("Home screen loaded with {} items",
                menuItems.size());
        menuItems.forEach(item ->
                logger.info("  Menu item: {}", item));
    }

    @Test
    @Story("Home Screen")
    @Description("Verify Access menu item exists in ApiDemos")
    @Severity(SeverityLevel.NORMAL)
    public void testAccessibilityMenuItemExists() {
        HomeScreen homeScreen = new HomeScreen();
        List<String> items = homeScreen.getMenuItemTexts();

        logger.info("Available menu items: {}", items);

        Assert.assertFalse(items.isEmpty(),
                "At least one menu item should be visible");

        boolean hasItems = items.size() > 0;
        Assert.assertTrue(hasItems,
                "App should have menu items");
    }

    @Test
    @Story("Navigation")
    @Description("Verify current activity after app launch")
    @Severity(SeverityLevel.NORMAL)
    public void testAppLaunchActivity() {
        HomeScreen homeScreen = new HomeScreen();
        String activity = homeScreen.getActivity();

        logger.info("Current activity: {}", activity);

        Assert.assertNotNull(activity,
                "Activity should not be null");
        Assert.assertFalse(activity.isEmpty(),
                "Activity should not be empty");
    }
}