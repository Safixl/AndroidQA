package screens.vkvideo;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

import java.time.Duration;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;

public class MainScreenVkVideo {
    private SelenideElement firstVideo =
            $(AppiumBy.xpath("(//android.widget." +
                    "ImageView[@resource-id=\"com.vk.vkvideo:id/preview\"])[2]"));
    private SelenideElement skipStartScreenButton =
            $(AppiumBy.id("com.vk.vkvideo:id/close_btn_left"));
    private SelenideElement skipButton =
            $(AppiumBy.id("com.vk.vkvideo:id/fast_login_tertiary_btn"));
    private SelenideElement video = $(AppiumBy.id("com.vk.vkvideo:id/playerContainer"));
    private SelenideElement timer =
            $(AppiumBy.id("com.vk.vkvideo:id/current_progress"));

    @Step("Скипаем предложение войти в аккаунт")
    public void skipStartScreens() {
        if (skipStartScreenButton.exists()) {
            skipStartScreenButton.shouldBe(visible).click();
        }
        if (skipButton.exists()) {
            skipButton.shouldBe(visible).click();
        }
    }

    @Step("Открываем первое видео")
    public void openFirstVideo() {

        firstVideo.shouldBe(visible).click();
    }

    @Step("Проверяем что таймер появился и видео грузиться")
    public boolean isVideoPlaying() {
        video.should(appear, Duration.ofSeconds(10)).click();
        String startTime = timer.shouldBe(visible, Duration.ofSeconds(15)).getText();
        timer.shouldNotHave(text(startTime), Duration.ofSeconds(10));
        return true;
    }
}