package qaguru.dmtr.ivnv.config;

public class Config {
    public static final String baseUrl = System.getProperty("baseUrl");
    public static final String login = System.getProperty("login");
    public static final String password = System.getProperty("password");
    public static final String domain = System.getProperty("domain");
    public static final String remote = System.getProperty("remote", "https://" + login + ":" + password + "@" + domain);
    public static final String browser = System.getProperty("browser");
    public static final String browserVersion = System.getProperty("browserVersion", "149");
    public static final String browserSize = System.getProperty("browserSize", "1280x1024");
    public static final boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
}
