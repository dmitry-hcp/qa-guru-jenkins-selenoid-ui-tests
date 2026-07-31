package qaguru.dmtr.ivnv;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import qaguru.dmtr.ivnv.config.Config;
import qaguru.dmtr.ivnv.helpers.Attach;
import qaguru.dmtr.ivnv.pages.TextBoxPage;
import qaguru.dmtr.ivnv.pages.StudentRegistrationFormPage;
import qaguru.dmtr.ivnv.pages.components.TableComponent;
import qaguru.dmtr.ivnv.testdata.RandomTestData;

import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Selenide.*;

public class TestBase {
    TextBoxPage textBoxPage =  new TextBoxPage();
    StudentRegistrationFormPage studentRegistrationFormPage =  new StudentRegistrationFormPage();
    TableComponent tableComponent = new TableComponent();
    RandomTestData randomTestData = new RandomTestData();

    @BeforeAll
    public static void setup() {
        Configuration.baseUrl = Config.baseUrl;
        Configuration.remote = Config.remote;
        Configuration.browser = Config.browser;
        Configuration.browserVersion = Config.browserVersion;
        Configuration.browserSize = Config.browserSize;
        Configuration.headless = Config.headless;
        DesiredCapabilities capabilities = new DesiredCapabilities();
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments(List.of("--disable-dev-shm-usage", "--no-sandbox"));
        capabilities.setCapability(ChromeOptions.CAPABILITY, chromeOptions);
        capabilities.setCapability("selenoid:options", Map.<String, Object>of(
                "enableVNC", true,
                "enableVideo", true
        ));
        Configuration.browserCapabilities = capabilities;
    }

    @BeforeEach
    void allureSetup() {
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @AfterEach
    void addAttachments() {
        Attach.screenshotAs("Last screenshot");
        Attach.pageSource();
        Attach.browserConsoleLogs();
        Attach.addVideo();
        closeWebDriver();
    }

}