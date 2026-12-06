package iscteiul.ista.blackbattleship.suite129792.tests;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite129792.pages.UserStory4Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Teste JUnit 5 com Selenide e Allure para a US-04:
 * consultar regras e guias do jogo no Battleship Online.
 */
class UserStory4Test {

    private UserStory4Page page;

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
        page = open(UserStory4Page.URL, UserStory4Page.class);
    }

    /**
     * Fecha todas as janelas/separadores do browser após cada execução de teste.
     */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    /**
     * Verifica que o jogador consegue abrir a secção "Game guides" num novo separador
     * e navegar para a página de regras/guias.
     */
    @Test
    void testOpenGameGuides() {
        page.openGameGuidesAndSwitchWindow();
        page.verifyGameGuidesPageOpened();
    }
}