package iscteiul.ista.blackbattleship.suite129799.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129799.pages.UserStory7Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 + Selenide para o cenário UserStoryTest7.
 */
public class UserStory7Test {

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 30000;
    }

    @Test
    @DisplayName("Selenide US-07 - Deve mostrar o tabuleiro do Robot e o botão Abort game")
    public void testOpponentBoardAndAbortButtonVisible() {
        UserStory7Page userStory7Page = page(UserStory7Page.class).openPage();
        userStory7Page.clickPlayVsRobot();

        assertTrue(userStory7Page.isOpponentBoardVisible(),
                "O tabuleiro do adversário (.opponent) deveria estar visível.");
        assertTrue(userStory7Page.isAbortGameButtonVisible(),
                "O botão 'Abort game' deveria estar visível na partida.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}