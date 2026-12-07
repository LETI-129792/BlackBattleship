package iscteiul.ista.blackbattleship.suite122620.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite122620.pages.UserStory10Page;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Classe de teste JUnit 5 com Selenide para validar a User Story 10.
 */
@Epic("Battleship Online - Papergames.io")
@Feature("TestSuite_122620")
public class UserStory10Test {

    private UserStory10Page page;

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
        page = open("/en/battleship", UserStory10Page.class);
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("UserStory10 - Iniciar nova partida apÃ³s desistir da anterior")
    @Description("Inicia uma partida contra o robot, desiste, regressa ao menu e inicia um novo jogo.")
    void testUserStory10() {
        page.startFirstGameAgainstRobot("test");
        page.waitForOpponentBoard();
        page.abortCurrentGame();

        page.startNewGameFromMenu();
        page.waitForOpponentBoard();
    }
}