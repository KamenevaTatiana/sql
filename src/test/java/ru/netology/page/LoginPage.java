package ru.netology.page;

import com.codeborne.selenide.SelenideElement;
import ru.netology.data.DataHelper;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private final SelenideElement loginField = $("[data-test-id='login'] input");
    private final SelenideElement passwordField = $("[data-test-id='password'] input");
    private final SelenideElement loginButton = $("[data-test-id='action-login']");
    private final SelenideElement errorNotification = $("[data-test-id='error-notification']");

    public void errorVisible(String expectedText) {
        errorNotification.shouldBe(visible).shouldHave(text(expectedText));
    }

    public VerificationPage validLogin(DataHelper.AuhtInfo auhtInfo) {
        loginField.setValue(auhtInfo.getLogin());
        passwordField.setValue(auhtInfo.getPassword());
        loginButton.click();
        return new VerificationPage();
    }
}