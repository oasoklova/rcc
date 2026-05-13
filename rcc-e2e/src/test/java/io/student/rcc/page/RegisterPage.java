package io.student.rcc.page;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class RegisterPage {

    private final SelenideElement title = $x("//h1[contains(., 'Rococo')]");
    private final SelenideElement userNameInput = $("input#username");
    private final SelenideElement userPasswordInput = $("input#password");
    private final SelenideElement passwordConfirmInput = $("input#passwordSubmit");
    private final SelenideElement submitButton = $("button[type=submit]");
    private final SelenideElement alreadyExistAccountButton = $("a.form__link");
    private final SelenideElement existingUserError = $(".form__error.error__username");
    private final SelenideElement passwordMismatchError = $(".form__error.error__password");
    private final SelenideElement welcomeTitle = $(".form__subheader");
    private final SelenideElement redirectToMainButton = $(".form__submit");

    @Step("Проверить, что заголовок отображается")
    public RegisterPage isTitleRegisterPageTextDisplayed() {
            title.shouldBe(visible);
            return new RegisterPage();
        }

    @Step("Ввести имя пользователя {'username'}")
    public RegisterPage setUsername(String username) {
    userNameInput.setValue(username);
        return new RegisterPage();
    }

    @Step("Ввести пароль {'password'}")
    public RegisterPage setPassword(String password) {
        userPasswordInput.setValue(password);
        return new RegisterPage();
    }

    @Step("Подтвердить пароль {'password'}")
    public RegisterPage confirmРassword(String password) {
        passwordConfirmInput.setValue(password);
        return new RegisterPage();
    }

    @Step("Нажать на кнопку регистрации")
    public RegisterPage tapOnSubmitButton() {
        submitButton.click();
        return new RegisterPage();
    }

    @Step("Проверить, что ошибка о существующем пользователе отображается")
    public RegisterPage isErrorExistUserDisplayed() {
            existingUserError.shouldBe(visible);
            return new RegisterPage();
    }

    @Step("Проверить, что ошибка при несовпадении пароля отображается")
    public RegisterPage isErrorPasswordIsNotEqualDisplayed() {
        passwordMismatchError.shouldBe(visible);
        return new RegisterPage();
    }


    @Step("Проверить, что страница Приветствия отображается")
    public RegisterPage isWelcomeTitleDisplayed() {
        welcomeTitle.shouldBe(visible);
        return new RegisterPage();
    }

    @Step("Перейти на главную страницу")
    public RegisterPage isLoginLinkDisplayed() {
        redirectToMainButton.shouldBe(visible);
        return new RegisterPage();
    }

    @Step("Нажать на кнопку 'Уже есть аккаунт? '")
    public RegisterPage tapOnLoginLink() {
        alreadyExistAccountButton.click();
        return new RegisterPage();
    }

}
