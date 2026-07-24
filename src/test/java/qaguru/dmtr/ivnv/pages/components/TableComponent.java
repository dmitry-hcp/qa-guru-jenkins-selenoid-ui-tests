package qaguru.dmtr.ivnv.pages.components;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class TableComponent {
    private final SelenideElement resultsContainer = ($(".modal-dialog"));
    private final SelenideElement resultsContainerTitle = ($("#example-modal-sizes-title-lg"));
    private final SelenideElement resultsContainerTable = ($(".table-responsive"));

    @Step("Results table should appear")
    public TableComponent resultsContainerShouldAppear() {
        resultsContainer.should(appear);

        return this;
    };

    @Step("Results table should not exist")
    public TableComponent resultsContainerShouldNotExist() {
        resultsContainer.shouldNot(exist);

        return this;
    };

    @Step("Results table value should be: \"{textValue}\"")
    public TableComponent resultsContainerTitleShouldHave(String textValue) {
        resultsContainerTitle.shouldHave(text(textValue));

        return this;
    };

    @Step("Key \"{key}\" should have value \"{value}\"")
    public TableComponent resultsContainerTableRowShouldHave(String key, String value) {
        resultsContainerTable.$(byText(key)).parent().shouldHave(text(value));

        return this;
    };

    @Step("Key \"{key}\" should have empty value")
    public TableComponent resultsContainerTableValueShouldBeEmpty(String key) {
        resultsContainerTable.$(byText(key)).parent().$$("td").get(1).shouldBe(empty);

        return this;
    };

    @Step("Date of Birth should have a default value")
    public TableComponent dateOfBirthShouldNotBeEmpty(String key) {
        resultsContainerTable.$(byText(key)).parent().$$("td").get(1).shouldNotBe(empty);

        return this;
    };
}
