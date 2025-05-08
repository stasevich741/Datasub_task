package web.steps;

import io.qameta.allure.Step;
import web.pages.MainPage;

import static com.codeborne.selenide.Selenide.page;

public class MainPageSteps {

    private final MainPage mainPage = page();

    @Step("Открыть главную страницу")
    public MainPageSteps openMainPage(){
        mainPage.openMainPage();
        return this;
    }

    @Step("Заполнить обязательные поля валидными данными")
    public MainPageSteps fillRequiredFieldsRightData(){
        mainPage.fillRequiredFieldsRightData();
        return this;
    }

    @Step("Появилось сообщение об успехе")
    public MainPageSteps successMassageAppears(){
        mainPage.successMassageAppears();
        return this;
    }

    @Step("Сообщение об успехе не появилось")
    public MainPageSteps successMassageDoesntAppears(){
        mainPage.successMassageDoesntAppears();
        return this;
    }
}
