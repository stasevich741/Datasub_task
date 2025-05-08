package web;

import io.qameta.allure.Description;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("web")
@DisplayName("Тесты для формы на главной странице в блоке Request A Quote")
@TmsLink("testrail")
@Link("docs")
public class US_1_1_FillFormMainPageTest extends BaseTest {

    @DisplayName("Проверка успешной отправки при минимальном заполнении")
    @Description("""
            Проверка, что форма отправляется при заполнении только обязательных полей.
            Имя, емейл, выпадающее меню и текст сообщения
            """)
    @TmsLink("link")
    @Owner("кто-то")
    @Test
    public void fillRequiredFieldsRightDataSuccess_PositiveCheck() {
        mainPageSteps
                .openMainPage()
                .fillRequiredFieldsRightData()
                .successMassageAppears();
    }

    @DisplayName("Отправка формы со всеми обязательными полями пустыми")
    @Description("""
            Проверка, что когда ни одно из обязательных полей не заполнено,
            сообщение об успехе не появится
            """)
    @TmsLink("link")
    @Owner("кто-то")
    @Test
    public void allRequiredFieldsEmpty_NegativeCheck() {
        mainPageSteps
                .openMainPage()
                .successMassageDoesntAppears();
    }
}

