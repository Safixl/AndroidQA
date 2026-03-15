package tests;

import config.AppConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import io.qameta.allure.Description;
import screens.secondapp.AlchemyMainScreen;

public class AlchemyTest extends BaseTest {

    @Test
    @DisplayName("Получение подсказки за просмотр рекламы")
    @Description("Проверка увеличения количества подсказок после просмотра рекламы")
    void hintsShouldIncreaseAfterAd() throws Exception {
        startApp(AppConfig.SECOND_APP);
        AlchemyMainScreen screen = new AlchemyMainScreen();
        screen.pressPlay();
        screen.addHint();
        int hints = screen.getHintsCount();
        screen.watchAd();
        screen.spamClose();
        int newHints = screen.getHintsCount();
        Assertions.assertEquals(newHints,(hints + 2),
                "Количество подсказок должно быть на 2 больше");
    }
}