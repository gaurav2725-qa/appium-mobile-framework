# Appium Mobile Framework

Java mobile UI automation framework using Appium, Selenium, TestNG, and Allure.
The current suite targets the Appium ApiDemos Android application.

## Description and workflow

**Description:** A Java mobile UI automation framework using Appium, Selenium, TestNG, and Allure to test the
ApiDemos Android application.

**Workflow:**
1. Start Appium with UiAutomator2 and connect an Android emulator or device with ApiDemos
   installed.
2. The TestNG suite creates an Appium session using the configured server and device
   settings.
3. Tests interact with ApiDemos and report results through the test and Allure reporting
   setup.

**Run and validate:** With the device and Appium server ready, run `mvn clean test`.

## Requirements

- Java 17 and Maven
- Appium server with the UiAutomator2 driver
- Android SDK and a running emulator or connected Android device
- The ApiDemos application installed on the selected device

## Configuration

Set the Java and Android SDK environment variables before starting Appium.
The UiAutomator2 driver requires `JAVA_HOME`.

```powershell
$env:JAVA_HOME = "<path to JDK 17>"
$env:ANDROID_HOME = "<path to Android SDK>"
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
$env:PATH = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:PATH"
```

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

Tests require a configured Android device. GitHub Actions runs them on an
Android API 35 emulator, installs ApiDemos from the official Appium
`android-apidemos` v6.0.18 release, and starts Appium with UiAutomator2. The
workflow uses no external account or secret.
