package web.pages;


import com.codeborne.selenide.As;
import com.codeborne.selenide.SelenideElement;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.$x;
import static helpers.constants.BaseConstants.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MainPage {

    @As("Форма для заполнения")
    SelenideElement container = $(("#subscriptionForm"));
    @As("Поле для имени")
    SelenideElement name = $x(("//input[@placeholder='Your Name']"));
    @As("Поле для почты")
    SelenideElement mail = $x(("//input[@placeholder='Your Email']"));
    @As("Поле для сообщения")
    SelenideElement message = $x(("//textarea[@placeholder='Message']"));
    @As("Выпадающий список")
    SelenideElement serviceDropdown = $("#service");
    @As("Сообщение об успехе")
    SelenideElement formStatus = $("#formStatus");

    /**
     * Открыть главную страницу
     */
    public void openMainPage() {
        open(MAIN_PAGE);
    }

    /**
     * Заполнить минимально требуемые поля формы
     */
    public void fillRequiredFieldsRightData() {
        container.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(7));

        name.setValue(USER_NAME);
        mail.setValue(USER_EMAIL);
        serviceDropdown.selectOption(2);
        message.setValue(MESSAGE).submit();
    }

    /**
     * Проверить, что появилось сообщение об успехе
     */
    public void successMassageAppears() {
        formStatus.shouldHave(text(SUCCESS_MESSAGE));
    }

    /**
     * Проверить, что сообщение об успехе не появилось
     */
    public void successMassageDoesntAppears() {
        container.scrollIntoView(true)
                .shouldBe(visible, Duration.ofSeconds(7)).submit();
        formStatus.shouldNotHave(text(SUCCESS_MESSAGE));
    }
}
