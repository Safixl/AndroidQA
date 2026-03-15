package config;

public enum AppConfig {
    VK_VIDEO("C:\\Users\\NewUser\\IdeaProjects\\AndroidQA\\apps\\com.vk.vkvideo.apk"),
    SECOND_APP("C:\\Users\\NewUser\\IdeaProjects\\AndroidQA\\apps\\com.ilyin.alchemy.apk");

    public final String appPath;

    AppConfig(String appPath) {

        this.appPath = appPath;
    }
}