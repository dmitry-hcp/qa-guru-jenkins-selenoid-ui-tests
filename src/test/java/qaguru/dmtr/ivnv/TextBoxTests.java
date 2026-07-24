package qaguru.dmtr.ivnv;

import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static qaguru.dmtr.ivnv.config.Endpoints.*;

@Owner("Dmitry Ivanov")
public class TextBoxTests extends TestBase {

    @Test
    @DisplayName("Form should be submitted with valid data")
    void shouldSubmitSimpleFormWithValidData() {
        step("Open Text Box Page", () -> {
            textBoxPage
                    .openPage(TEXT_BOX)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill form", () -> {
            textBoxPage
                    .typeUserName(randomTestData.studentFullName)
                    .submitForm();
        });
        step("Verify submitted data", () -> {
            textBoxPage
                    .fieldShouldHaveValue("name", "Name:" + randomTestData.studentFullName)
                    .fieldShouldNotExist("email")
                    .fieldShouldNotExist("currentAddress")
                    .fieldShouldNotExist("permanentAddress");
        });
    }

    @Test
    @DisplayName("Form should not accept invalid email")
    void shouldNotSubmitSimpleFormWithWrongEmail() {
        step("Open Text Box Page", () -> {
            textBoxPage
                    .openPage(TEXT_BOX)
                    .removeDemoQaObstructiveElements();
        });
        step("Submit form without email", () -> {
            textBoxPage
                    .removeDemoQaObstructiveElements()
                    .typeUserName(randomTestData.studentFullName)
                    .submitForm();
        });
        step("Try to submit form with invalid email", () -> {
            textBoxPage
                    .typeUserName(randomTestData.studentFullName)
                    .typeUserEmail(randomTestData.invalidUserEmail)
                    .submitForm();
        });
        step("Verify submitted data", () -> {
            textBoxPage
                    .fieldShouldHaveValue("name", "Name:" + randomTestData.studentFullName)
                    .fieldShouldNotExist("email")
                    .fieldShouldNotExist("currentAddress")
                    .fieldShouldNotExist("permanentAddress");
        });
    }
}
