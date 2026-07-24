package qaguru.dmtr.ivnv;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import qaguru.dmtr.ivnv.pages.TextBoxPage;
import qaguru.dmtr.ivnv.pages.StudentRegistrationFormPage;
import qaguru.dmtr.ivnv.pages.components.TableComponent;
import qaguru.dmtr.ivnv.testdata.RandomTestData;

import static com.codeborne.selenide.Selenide.*;

public class TestBase {
    TextBoxPage textBoxPage =  new TextBoxPage();
    StudentRegistrationFormPage studentRegistrationFormPage =  new StudentRegistrationFormPage();
    TableComponent tableComponent = new TableComponent();
    RandomTestData randomTestData = new RandomTestData();

    @BeforeAll
    public static void setup() {
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.browserSize = "1280x1024";
        Configuration.remote = "https://user1:1234@selenoid.qa.guru/wd/hub";
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

}