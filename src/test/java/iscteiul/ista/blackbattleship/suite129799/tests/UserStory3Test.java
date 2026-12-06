package iscteiul.ista.blackbattleship.suite129799.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129799.pages.UserStory3Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 + Selenide para o cenário UserStoryTest3.
 */
public class UserStory3Test {

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
    }

    @Test
    @DisplayName("Selenide US-03 - Deve aceder a Create tournament e Play with a friend")
    public void testCreateTournamentAndPlayWithFriend() {
        UserStory3Page userStory3Page = page(UserStory3Page.class).openPage();

        userStory3Page.clickCreateTournament();
        assertTrue(userStory3Page.isActionResponseVisible(),
                "Deveria abrir a secção ou janela de Create tournament.");

        userStory3Page.returnToHome();

        userStory3Page.clickPlayWithFriend();
        assertTrue(userStory3Page.isActionResponseVisible(),
                "Deveria abrir a secção ou janela de Play with a friend.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}