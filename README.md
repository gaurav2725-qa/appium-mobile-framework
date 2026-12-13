# Appium Mobile Framework

Java mobile UI automation framework using Appium, Selenium, TestNG, and Allure.
The current suite targets the Appium ApiDemos Android application.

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

The framework uses explicit waits only. If a test fails in CI, it attaches the
current Android page source and screenshot to Allure results and preserves
those results with the Appium server log, emulator screenshot, and targeted
system-UI log lines as a workflow artifact. If Android reports that System UI
is not responding, the menu check fails with an environment-specific message
instead of a misleading locator timeout.
