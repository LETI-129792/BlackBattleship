package iscteiul.ista.blackbattleship.suite129799.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129799.pages.UserStory12Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 + Selenide para o cenário UserStoryTest12.
 */
public class UserStory12Test {

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
    }

    @Test
    @DisplayName("Selenide US-12 - Deve navegar para a página da Shop")
    public void testNavigateToShop() {
        UserStory12Page userStory12Page = page(UserStory12Page.class).openPage();
        userStory12Page.clickShop();

        assertTrue(userStory12Page.getCurrentUrl().contains("/en/shop"),
                "O URL deveria conter '/en/shop' após clicar na Shop.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}