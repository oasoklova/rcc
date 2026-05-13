package io.student.rcc.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {

    private final SelenideElement title = $x("//*[contains(text(), 'Ваши любимые')]");
    private final SelenideElement LoginButton = $x("//button[contains(., 'Войти')]");

    public MainPage isTitleDisplayed() {
        title.shouldBe(visible);
        return new MainPage();
    }

    public MainPage tapOnLoginButton() {
        LoginButton.click();
        return new MainPage();
    }

}
