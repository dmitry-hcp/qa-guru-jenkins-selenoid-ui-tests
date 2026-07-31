package qaguru.dmtr.ivnv.config;

public class Config {
    public static final String baseUrl = System.getProperty("baseUrl", "https://demoqa.com");
    public static final String remote = System.getProperty("remote"); // "https://user1:1234@selenoid.qa.guru/wd/hub"
    public static final String browser = System.getProperty("browser", "chrome");
    public static final String browserVersion = System.getProperty("browserVersion", "149");
    public static final String browserSize = System.getProperty("browserSize", "1280x1024");
    public static final boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
}
