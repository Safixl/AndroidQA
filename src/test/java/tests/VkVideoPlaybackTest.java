package tests;

import config.AppConfig;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import screens.vkvideo.MainScreenVkVideo;

public class VkVideoPlaybackTest extends BaseTest {

    @Test
    @DisplayName("Запуск видео без сбоев")
    @Description("Видео воспроизводится")
    void videoShouldPlay() throws Exception {
        startApp(AppConfig.VK_VIDEO);
        MainScreenVkVideo screen = new MainScreenVkVideo();
        screen.skipStartScreens();
        screen.openFirstVideo();
        boolean playing = screen.isVideoPlaying();
        Assertions.assertTrue(playing,"Видео не воспроизводится");
    }
}