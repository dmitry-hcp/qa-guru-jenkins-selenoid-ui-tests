package qaguru.dmtr.ivnv;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static qaguru.dmtr.ivnv.config.Endpoints.*;

@Feature("Student registration")
@Owner("Dmitry Ivanov")
public class StudentRegistrationFormTests extends TestBase {

    @Test
    @Story("Successful registration")
    @DisplayName("Form should submit with all valid fields")
    void shouldSubmitWithValidData() {
        step("Open Student Registration page", () -> {
            studentRegistrationFormPage
                    .openPage(AUTOMATION_PRACTICE_FORM)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill registration data", () -> {
            studentRegistrationFormPage
                    .typeUserFirstName(randomTestData.firstName)
                    .typeUserLastName(randomTestData.lastName)
                    .typeUserEmail(randomTestData.validUserEmail)
                    .setGender(randomTestData.userGender)
                    .typeUserMobileNumber(randomTestData.validUserMobileNumber)
                    .setBirthDay(randomTestData.birthDay, randomTestData.birthMonth, randomTestData.birthYear)
                    .setSubject(randomTestData.subjectValue)
                    .setHobby(randomTestData.hobbyValue)
                    .uploadPicture(randomTestData.pictureFileName)
                    .typeCurrentAddress(randomTestData.userAddress)
                    .setStateAndCity(randomTestData.stateOption, randomTestData.cityOption)
                    .submitForm();
        });
        step("Check registration results data", () -> {
            tableComponent
                    .resultsContainerShouldAppear()
                    .resultsContainerTitleShouldHave("Thanks for submitting the form")
                    .resultsContainerTableRowShouldHave("Student Name", randomTestData.studentFullName)
                    .resultsContainerTableRowShouldHave("Student Email", randomTestData.validUserEmail)
                    .resultsContainerTableRowShouldHave("Gender", randomTestData.userGender)
                    .resultsContainerTableRowShouldHave("Mobile", randomTestData.validUserMobileNumber)
                    .resultsContainerTableRowShouldHave("Date of Birth", randomTestData.fullDateOfBirth)
                    .resultsContainerTableRowShouldHave("Subjects", randomTestData.subjectValue)
                    .resultsContainerTableRowShouldHave("Hobbies", randomTestData.hobbyValue)
                    .resultsContainerTableRowShouldHave("Picture", randomTestData.pictureFileName)
                    .resultsContainerTableRowShouldHave("Address", randomTestData.userAddress)
                    .resultsContainerTableRowShouldHave("State and City", randomTestData.stateAndCityValue);
        });
    }

    @Test
    @Story("Successful registration")
    @DisplayName("Form should submit with valid required fields")
    void shouldSubmitWithValidRequiredFields() {
        step("Open Student Registration page", () -> {
            studentRegistrationFormPage
                    .openPage(AUTOMATION_PRACTICE_FORM)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill registration data", () -> {
            studentRegistrationFormPage
                    .typeUserFirstName(randomTestData.firstName)
                    .typeUserLastName(randomTestData.lastName)
                    .setGender(randomTestData.userGender)
                    .typeUserMobileNumber(randomTestData.validUserMobileNumber)
                    .submitForm();
        });
        step("Check registration results data", () -> {
            tableComponent
                    .resultsContainerShouldAppear()
                    .resultsContainerTitleShouldHave("Thanks for submitting the form")
                    .resultsContainerTableRowShouldHave("Student Name", randomTestData.studentFullName)
                    .resultsContainerTableValueShouldBeEmpty("Student Email")
                    .resultsContainerTableRowShouldHave("Gender", randomTestData.userGender)
                    .resultsContainerTableRowShouldHave("Mobile", randomTestData.validUserMobileNumber)
                    .dateOfBirthShouldNotBeEmpty("Date of Birth")
                    .resultsContainerTableValueShouldBeEmpty("Subjects")
                    .resultsContainerTableValueShouldBeEmpty("Hobbies")
                    .resultsContainerTableValueShouldBeEmpty("Picture")
                    .resultsContainerTableValueShouldBeEmpty("Address")
                    .resultsContainerTableValueShouldBeEmpty("State and City");
        });
    }

    @Test
    @Story("Unsuccessful registration")
    @DisplayName("Form should not submit without first name")
    void shouldNotSubmitWithoutFirstName() {
        step("Open Student Registration page", () -> {
            studentRegistrationFormPage
                    .openPage(AUTOMATION_PRACTICE_FORM)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill registration data without first name", () -> {
            studentRegistrationFormPage
                    .typeUserLastName(randomTestData.lastName)
                    .setGender(randomTestData.userGender)
                    .typeUserMobileNumber(randomTestData.validUserMobileNumber)
                    .submitForm();
        });
        step("Check registration results data", () -> {
            tableComponent
                    .resultsContainerShouldNotExist();
        });
    }

    @Test
    @Story("Unsuccessful registration")
    @DisplayName("Form should not submit without last name")
    void shouldNotSubmitWithoutLastName() {
        step("Open Student Registration page", () -> {
            studentRegistrationFormPage
                    .openPage(AUTOMATION_PRACTICE_FORM)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill registration data without last name", () -> {
            studentRegistrationFormPage
                    .typeUserFirstName(randomTestData.firstName)
                    .setGender(randomTestData.userGender)
                    .typeUserMobileNumber(randomTestData.validUserMobileNumber)
                    .submitForm();
        });
        step("Check registration results data", () -> {
            tableComponent
                    .resultsContainerShouldNotExist();
        });
    }

    @Test
    @Story("Unsuccessful registration")
    @DisplayName("Form should not submit without gender")
    void shouldNotSubmitWithoutGender() {
        step("Open Student Registration page", () -> {
            studentRegistrationFormPage
                    .openPage(AUTOMATION_PRACTICE_FORM)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill registration data without gender", () -> {
            studentRegistrationFormPage
                    .typeUserFirstName(randomTestData.firstName)
                    .typeUserLastName(randomTestData.lastName)
                    .typeUserMobileNumber(randomTestData.validUserMobileNumber)
                    .submitForm();
        });
        step("Check registration results data", () -> {
            tableComponent
                    .resultsContainerShouldNotExist();
        });
    }

    @Test
    @Story("Unsuccessful registration")
    @DisplayName("Form should not submit without mobile number")
    void shouldNotSubmitWithoutMobileNumber() {
        step("Open Student Registration page", () -> {
            studentRegistrationFormPage
                    .openPage(AUTOMATION_PRACTICE_FORM)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill registration data without mobile number", () -> {
            studentRegistrationFormPage
                    .typeUserFirstName(randomTestData.firstName)
                    .typeUserLastName(randomTestData.lastName)
                    .setGender(randomTestData.userGender)
                    .submitForm();
        });
        step("Check registration results data", () -> {
            tableComponent
                    .resultsContainerShouldNotExist();
        });
    }

    @Test
    @Story("Unsuccessful registration")
    @DisplayName("Form should not submit with wrong mobile number")
    void shouldNotSubmitWithWrongMobileNumber() {
        step("Open Student Registration page", () -> {
            studentRegistrationFormPage
                    .openPage(AUTOMATION_PRACTICE_FORM)
                    .removeDemoQaObstructiveElements();
        });
        step("Fill registration data with wrong mobile number", () -> {
            studentRegistrationFormPage
                    .typeUserFirstName(randomTestData.firstName)
                    .typeUserLastName(randomTestData.lastName)
                    .setGender(randomTestData.userGender)
                    .typeUserMobileNumber(randomTestData.invalidUserMobileNumber)
                    .submitForm();
        });
        step("Check registration results data", () -> {
            tableComponent
                    .resultsContainerShouldNotExist();
        });
    }
}