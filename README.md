# Appium Mobile Framework

Java mobile UI automation framework using Appium, Selenium, TestNG, and Allure.
The current suite targets the Appium ApiDemos Android application.

## Requirements

- Java 17 and Maven
- Appium server with the UiAutomator2 driver
- Android SDK and a running emulator or connected Android device
- The ApiDemos application installed on the selected device

## Configuration

Update `src/main/resources/config.properties` for the Appium server URL,
Android platform version, and application package/activity. The device name
defaults to `emulator-5554`; override it with `DEVICE_NAME` in the shell. Java
does not load `.env` files automatically.

```powershell
$env:DEVICE_NAME = "<your emulator or device name>"
```

## Run

Start Appium and the Android device, then run:

```powershell
mvn clean test
```

Tests require a configured Android device; this repository currently has no
device-backed GitHub Actions workflow.
