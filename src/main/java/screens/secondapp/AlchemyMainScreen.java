package screens.secondapp;


import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;
import java.time.Duration;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import utils.AdHandler;

public class AlchemyMainScreen {

    private final AdHandler adHandler = new AdHandler();
    private SelenideElement playButton =
            $(AppiumBy.xpath("//android.widget.TextView[@text=\"Play\"]"));

    private SelenideElement addHintsButton =
            $(AppiumBy.xpath("//x2.f1/android.view.View/android.view.View/android." +
                    "view.View/android.view.View[1]/android.view.View[1]/android.view.View[2]"));

    private SelenideElement watchAdButton =
            $(AppiumBy.xpath("//android.widget.TextView[@text=\"Watch\"]"));

    private SelenideElement hintsCounter =
            $(AppiumBy.xpath("//x2.f1/android.view.View/android.view.View/android." +
                    "view.View/android.view.View[2]/android.view.View/android.view.View/android." +
                    "view.View/android.view.View[1]/android.view.View/android.widget.TextView"));

    @Step("Нажать на кнопку 'Играть' в главном меню")
    public void pressPlay() {
        playButton.shouldBe(visible).click();
    }

    @Step("Нажать на добавление подсказок")
    public void addHint() {
        sleep(5000);
        addHintsButton.shouldBe(visible).click();
    }

    @Step("Получить подсказку за просмотр рекламы")
    public void watchAd() {
        watchAdButton.shouldBe(visible, Duration.ofSeconds(20)).click();
    }

    @Step("Закрыть рекламу")
    public void spamClose() {
        adHandler.handleAd();
    }

    @Step("Получить текущее количество подсказок")
    public int getHintsCount() {

        return Integer.parseInt(
                hintsCounter.getText()
        );
    }
}