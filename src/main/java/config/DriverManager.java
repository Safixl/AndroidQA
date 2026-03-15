package config;

import com.codeborne.selenide.WebDriverRunner;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static AndroidDriver driver;

    public static AndroidDriver createDriver(AppConfig app) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setDeviceName("Android 11")
                .setApp(app.appPath)
                .setNoReset(true)
                .setAutoGrantPermissions(true);

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723/wd/hub"),
                options
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverRunner.setWebDriver(driver);

        return driver;
    }

    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void enableAirplaneMode() {
        driver.executeScript("mobile: shell", java.util.Map.of(
                "command", "settings",
                "args", java.util.List.of("put", "global", "airplane_mode_on", "1")
        ));
    }

    public static void disableAirplaneMode() {
        driver.executeScript("mobile: shell", java.util.Map.of(
                "command", "settings",
                "args", java.util.List.of("put", "global", "airplane_mode_on", "0")
        ));
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}