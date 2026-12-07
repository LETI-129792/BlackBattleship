package iscteiul.ista.blackbattleship.suite122620.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite122620.pages.UserStory5Page;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para a US-05: disparo simples no tabuleiro adversário.
 */
@Epic("Battleship Online - Papergames.io")
@Feature("TestSuite_122620")
public class UserStory5Test {

    private UserStory5Page userStory5;

    @BeforeAll
    static void setUpAll() {
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1366x900";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    void setUp() {
        Selenide.clearBrowserCookies();
        userStory5 = open("/en/battleship", UserStory5Page.class);
        userStory5.acceptConsentIfPresent();
        userStory5.startGameAgainstRobot("test");
    }

    @Test
    @Story("UserStory5 - Disparo simples no tabuleiro adversário")
    @DisplayName("UserStoryTest5 - Deve efetuar um disparo simples no tabuleiro adversário")
    @Description("O jogador dispara numa célula do tabuleiro adversário e a célula fica marcada.")
    void testSimpleShot() {
        userStory5.waitForAttackBoard();
        userStory5.attackFirstCell();

        assertTrue(userStory5.isFirstCellMarked(),
                "A célula atacada deveria ficar marcada (acerto ou falha).");
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}