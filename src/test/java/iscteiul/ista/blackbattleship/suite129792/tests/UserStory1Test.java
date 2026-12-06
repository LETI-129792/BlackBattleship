package iscteiul.ista.blackbattleship.suite129792.tests;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite129792.pages.UserStory1Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Teste JUnit 5 com Selenide e Allure para a US-01:
 * definir nickname na página inicial do Battleship Online.
 */
class UserStory1Test {

    private UserStory1Page page;

    /**
     * Configura o Selenide e ativa o registo de passos no Allure Report.
     */
    @BeforeAll
    static void setUpAll() {
        Configuration.browserSize = "1265x1372";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    /**
     * Abre a página do jogo e inicializa o Page Object via Page Factory do Selenide.
     */
    @BeforeEach
    void setUp() {
        page = open(UserStory1Page.URL, UserStory1Page.class);
    }

    /**
     * Fecha o browser após cada teste para garantir isolamento entre execuções.
     */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    /**
     * Verifica que o jogador consegue introduzir e confirmar um nickname na aplicação.
     */
    @Test
    void testDefineNickname() {
        String nickname = "Test";

        page.openNicknameDialog();
        page.enterNickname(nickname);
        page.verifyNicknameValue(nickname);
        page.confirmNickname();
        page.verifyDialogClosed();
    }
}