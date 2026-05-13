package io.student.rcc.test;

import com.codeborne.selenide.Selenide;
import io.student.rcc.config.Config;
import io.student.rcc.jupiter.annotation.User;
import io.student.rcc.model.UserJson;
import io.student.rcc.page.LoginPage;
import io.student.rcc.page.MainPage;
import io.student.rcc.page.RegisterPage;
import io.student.rcc.utils.UserDataGenerator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LoginTests {

    private static final Config CFG = Config.getInstance();
    private UserDataGenerator generator = new UserDataGenerator();

    @BeforeEach
    public void openLoginPage() {
        Selenide.open(CFG.frontUrl(), MainPage.class)
                .tapOnLoginButton();
    }

    @AfterEach
    public void clearCookies() {
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();
    }

    @Test
    @User
    @DisplayName("Войти в учётную запись с валидными данными")
    public void shouldLoginWithValidCredentials(UserJson user) {
        Selenide.page(LoginPage.class)
                .isLoginTitleDisplayed()
                .setUsername(user.username())
                .setPassword(user.password())
                .clickSubmitButton();
        Selenide.page(MainPage.class)
                .isTitleDisplayed();
    }

    @Test
    @User
    @DisplayName("Показать ошибку при вводе невалидного пароля")
    public void shouldShowErrorWhenPasswordIsInvalid(UserJson user) {
        Selenide.page(LoginPage.class)
                .setUsername(user.username())
                .setPassword(generator.generatedPassword())
                .clickSubmitButton()
                .isLoginErrorDisplayed();
    }

    @Test
    @User
    @DisplayName("Показать ошибку при вводе неверного имени пользователя")
    public void shouldShowErrorWhenUsernameIsInvalid(UserJson user) {
        Selenide.page(LoginPage.class)
                .setUsername(generator.generatedUsername())
                .setPassword(user.password())
                .clickSubmitButton()
                .isLoginErrorDisplayed();
    }

    @Test
    @User
    @DisplayName("Показывать пароль при клике на иконку глаза")
    public void shouldTemporarilyRevealPasswordWhenToggleClicked(UserJson user) {
        Selenide.page(LoginPage.class)
                .setPassword(user.password())
                .clickEyeButton()
                .isPasswordTextDisplayed()
                .clickEyeButton()
                .isPasswordHidden();
    }

    @Test
    @DisplayName("Проверка перехода на страницу регистрации со страницы логина")
    public void shouldNavigateToRegistrationPage() {
        Selenide.page(LoginPage.class)
                .clickRegistrationButton();
        Selenide.page(RegisterPage.class)
                .isTitleRegisterPageTextDisplayed();
    }
}