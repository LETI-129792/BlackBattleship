package iscteiul.ista.blackbattleship.suite129799.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129799.pages.UserStory11Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 + Selenide para o cenário UserStoryTest11.
 */
public class UserStory11Test {

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
    }

    @Test
    @DisplayName("Selenide US-11 - Deve aceder a Friends, RANKA e History")
    public void testNavigateFriendsRankaAndHistory() {
        UserStory11Page userStory11Page = page(UserStory11Page.class).openPage();

        userStory11Page.clickFriends();
        assertTrue(userStory11Page.isSectionOpened(),
                "Deveria abrir a secção ou diálogo de Friends.");

        userStory11Page.returnToHome();
        userStory11Page.clickRanka();
        assertTrue(userStory11Page.isSectionOpened(),
                "Deveria navegar para a página RANKA.");

        userStory11Page.returnToHome();
        userStory11Page.clickHistory();
        assertTrue(userStory11Page.isSectionOpened(),
                "Deveria abrir a secção ou diálogo de History.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}