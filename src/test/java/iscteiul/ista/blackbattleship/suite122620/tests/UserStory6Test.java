package iscteiul.ista.blackbattleship.suite122620.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite122620.pages.UserStory6Page;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para a US-06: ferramentas especiais de ataque.
 */
@Epic("Battleship Online - Papergames.io")
@Feature("TestSuite_122620")
public class UserStory6Test {

    private UserStory6Page userStory6;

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
        userStory6 = open("/en/battleship", UserStory6Page.class);
        userStory6.acceptConsentIfPresent();
        userStory6.startGameAgainstRobot("test");
    }

    @Test
    @Story("UserStory6 - Utilizar ferramenta especial de ataque")
    @DisplayName("UserStoryTest6 - Deve usar uma ferramenta especial e afetar várias células")
    @Description("O jogador seleciona uma ferramenta especial e dispara numa célula central, afetando múltiplas células.")
    void testSpecialTool() {
        userStory6.waitForAttackBoard();
        userStory6.selectFirstTool();
        userStory6.useToolOnCell();

        assertTrue(userStory6.countRevealedCells() > 1,
                "A ferramenta deveria afetar mais do que uma célula.");
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}