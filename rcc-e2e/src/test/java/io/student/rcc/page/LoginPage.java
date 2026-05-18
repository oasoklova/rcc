package io.student.rcc.page;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    private final SelenideElement title = $x("//h1[contains(., 'Rococo')]");
    private final SelenideElement usernameInput = $("input[name=username]");
    private final SelenideElement passwordInput = $("input[name=password]");
    private final SelenideElement submitButton = $("button[type=submit]");
    private final SelenideElement registrationButton = $("a.form__link");
    private final SelenideElement eyeButton = $("button.form__password-button");
    private final SelenideElement loginError = $(".form__error.login__error");

    @Step("Проверить, что отображается текст заголовка 'Rococo' на странице авторизации")
    public LoginPage isLoginTitleDisplayed() {
        title.shouldBe(visible);
        return this;
    }

    @Step("Войти c именем {'username'} и паролем {'password'}")
    public LoginPage loginAs(String username, String password) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        submitButton.click();
        return this;
    }

    @Step("Ввести имя пользователя {'username'}")
    public LoginPage setUsername(String username) {
        usernameInput.setValue(username);
        return this;
    }

    @Step("Ввести пароль {'password'}")
    public LoginPage setPassword(String password) {
        passwordInput.setValue(password);
        return this;
    }

    @Step("Кликнуть на кнопку 'Войти'")
    public LoginPage clickSubmitButton() {
        submitButton.click();
        return this;
    }

    @Step("Кликнуть на иконку глаза для отображения пароля")
    public LoginPage clickEyeButton() {
        eyeButton.click();
        return this;
    }

    @Step("Проверить, что пароль отображается в виде текста")
    public LoginPage isPasswordTextDisplayed() {
        ExpectedConditions.attributeToBe(passwordInput, "type", "text");
        return this;
    }

    @Step("Проверить, что пароль отображается в виде точек")
    public LoginPage isPasswordHidden() {
        ExpectedConditions.attributeToBe(passwordInput, "type", "password");
        return this;
    }

    @Step("Проверить, что отображается ошибка аутентификации")
    public LoginPage isLoginErrorDisplayed() {
        loginError.shouldBe(visible);
        return this;
    }

    @Step("Нажать на кнопку 'Войти'")
    public LoginPage clickRegistrationButton() {
        registrationButton.click();
        return this;
    }
}