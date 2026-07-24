package qaguru.dmtr.ivnv.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byId;
import static com.codeborne.selenide.Selenide.*;

public class TextBoxPage {
    private final SelenideElement userNameInput = $("#userName");
    private final SelenideElement userEmailInput = ($("#userEmail"));
    private final SelenideElement submitButton = ($("#submit"));
    private final SelenideElement outputResults = ($("#output"));

    @Step("Open the Text Box Page: {path}")
    public TextBoxPage openPage(String path) {
        open(path);

        return this;
    }

    @Step("Remove obstructive elements")
    public TextBoxPage removeDemoQaObstructiveElements() {
        executeJavaScript("""
                document.getElementById('fixedban')?.remove();
                document.querySelector('footer')?.remove();
                """);

        return this;
    };

    @Step("Type full name \"{userName}\"")
    public TextBoxPage typeUserName(String userName) {
        userNameInput.setValue(userName);

        return this;
    }

    @Step("Type email \"{email}\"")
    public TextBoxPage typeUserEmail(String email) {
        userEmailInput.setValue(email);

        return this;
    }

    @Step("Submit text box form")
    public TextBoxPage submitForm() {
        submitButton.click();

        return this;
    }

    @Step("Field \"{key}\" should have value \"{value}\"")
    public TextBoxPage fieldShouldHaveValue(String key, String value) {
        outputResults.$(byId(key)).shouldHave(text(value));

        return this;
    }

    @Step("Field \"{key}\" should not exist")
    public TextBoxPage fieldShouldNotExist(String key) {
        outputResults.$(byId(key)).shouldNot(exist);

        return this;
    }
}
