package web;


import com.codeborne.selenide.Browsers;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.junit5.TextReportExtension;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import web.steps.MainPageSteps;

import static com.codeborne.selenide.Selenide.page;

@FieldDefaults(level = AccessLevel.PROTECTED)
@ExtendWith(TextReportExtension.class)
abstract class BaseTest {

    MainPageSteps mainPageSteps = page();

    @BeforeAll
    public static void setUpAll() {
        Configuration.timeout = 10;
        Configuration.headless = true;
//        Configuration.holdBrowserOpen = true;
        Configuration.browser = Browsers.CHROME;
        Configuration.browserSize = "1820x1080";
        Configuration.reopenBrowserOnFail = true;
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }
}
