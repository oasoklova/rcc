package io.student.rcc.test;

import com.codeborne.selenide.Selenide;
import io.student.rcc.config.Config;
import io.student.rcc.jupiter.annotation.User;
import io.student.rcc.model.UserJson;
import io.student.rcc.page.LoginPage;
import io.student.rcc.page.RegisterPage;
import io.student.rcc.utils.UserDataGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RegistrationTests {

    private static final Config CFG = Config.getInstance();
    private UserDataGenerator generator = new UserDataGenerator();

    @BeforeEach
    public void openRegistrationPage() {
        Selenide.open(CFG.registerUrl());
    }

    @Test
    @DisplayName("Должен зарегистрировать нового пользователя с ником")
    public void shouldRegisterNewUserWithNickname() {
        String password = generator.generatedPassword();

        Selenide.page(RegisterPage.class)
                .isTitleRegisterPageTextDisplayed()
                .setUsername(generator.generatedUsername())
                .setPassword(password)
                .confirmРassword(password)
                .tapOnSubmitButton()
                .isWelcomeTitleDisplayed()
                .isLoginLinkDisplayed();
    }

    @Test
    @User
    @DisplayName("Проверка ошибки при регистрации существующего пользователя")
    public void shouldShowErrorWhenRegisteringExistingUser(UserJson user) {
        Selenide.page(RegisterPage.class)
                .isTitleRegisterPageTextDisplayed()
                .setUsername(user.username())
                .setPassword(user.password())
                .confirmРassword(user.password())
                .tapOnSubmitButton()
                .isErrorExistUserDisplayed();
    }

    @Test
    @DisplayName("Проверка ошибки при несовпадении паролей")
    public void shouldShowErrorWhenPasswordsDoNotMatch() {
        Selenide.page(RegisterPage.class)
                .isTitleRegisterPageTextDisplayed()
                .setUsername(generator.generatedUsername())
                .setPassword(generator.generatedPassword())
                .confirmРassword(generator.generatedPassword())
                .tapOnSubmitButton()
                .isErrorPasswordIsNotEqualDisplayed();
    }

    @Test
    @DisplayName("Должен выполнить переход на страницу авторизации при клике на кнопку 'Уже есть аккаунт?'")
    public void shouldNavigateToLoginPageWhenAlreadyHaveAccountButtonClicked() {
        Selenide.page(RegisterPage.class)
                .isTitleRegisterPageTextDisplayed()
                .tapOnLoginLink();
        Selenide.page(LoginPage.class)
                .isLoginTitleDisplayed();
    }
}