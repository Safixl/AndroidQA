package tests;

import config.AppConfig;
import config.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
public class BaseTest {

    protected AndroidDriver driver;

    protected void startApp(AppConfig app) throws Exception {
        driver = DriverManager.createDriver(app);
    }

    @AfterEach
    void tearDown() {
        DriverManager.disableAirplaneMode();
        DriverManager.quitDriver();
    }
}