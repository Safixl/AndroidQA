package utils;

import com.codeborne.selenide.Selenide;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import java.time.Duration;
import java.util.List;
import static com.codeborne.selenide.Selenide.$;

public class AdHandler {
    private final List<By> continueButtons = List.of(
            AppiumBy.id("m-playable-skip"),
            AppiumBy.xpath("//android.widget.RelativeLayout[@content-desc=\"pageIndex: 1\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup[1]/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.ImageView"),
            AppiumBy.xpath("//android.widget.RelativeLayout[@content-desc=\"pageIndex: 2\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup[1]/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.ImageView"),
            AppiumBy.xpath("//*[contains(@text,'Next')]"),
            AppiumBy.xpath("//*[contains(@text,'Continue')]"),
            AppiumBy.xpath("//*[contains(@text,'Skip')]")
    );
    private final List<By> closeButtons = List.of(
            AppiumBy.xpath("//*[contains(@content-desc,'close')]"),
            AppiumBy.xpath("//android.widget.RelativeLayout[@content-desc=\"pageIndex: 3\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.ImageView"),
            AppiumBy.xpath("//*[contains(@text,'Close')]"),
            AppiumBy.xpath("//*[contains(@text,'Done')]"),
            AppiumBy.xpath("//*[contains(@text,'Finish')]")
    );

    @Step("Обработать рекламное окно")
    public void handleAd() {
        long startTime = System.currentTimeMillis();
        long timeout = Duration.ofSeconds(60).toMillis();

        while (System.currentTimeMillis() - startTime < timeout) {

            for (By selector : continueButtons) {
                if ($(selector).exists()) {
                    $(selector).click();
                    Selenide.sleep(1000);
                }
            }

            for (By selector : closeButtons) {
                if ($(selector).exists()) {
                    $(selector).click();
                    return;
                }
            }
            Selenide.sleep(1000);
        }
    }
}