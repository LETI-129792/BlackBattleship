package iscteiul.ista.blackbattleship.suite122620.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite122620.pages.UserStory8Page;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;

/**
 * Classe de teste JUnit 5 com Selenide para validar a User Story 8.
 */
@Epic("Battleship Online - Papergames.io")
@Feature("TestSuite_122620")
public class UserStory8Test {

    private UserStory8Page page;

    @BeforeAll
    static void setUpAll() {
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1265x1372";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    void setUp() {
        Selenide.clearBrowserCookies();
        page = open("/en/battleship", UserStory8Page.class);
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("UserStory8 - Enviar mensagem no chat durante a partida")
    @Description("Inicia partida contra o robot, escreve 'Boa sorte ISCTE' no chat e valida o envio.")
    void testUserStory8() {
        page.startGameAgainstRobot("test");
        page.sendChatMessage("Boa sorte ISCTE");
        page.verifyMessageInChat("Boa sorte ISCTE");
    }
}