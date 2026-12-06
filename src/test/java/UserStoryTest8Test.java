import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de testes JUnit para a US-08: mensagens no chat da partida.
 */
public class UserStoryTest8Test {

    private WebDriver driver;
    private UserStoryTest8 userStory8;

    /**
     * Inicializa o browser, aceita o consentimento, entra numa partida contra o robot
     * (com nickname) e cria o Page Object da US-08.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory8 = new UserStoryTest8(driver);
        UserStoryTest2 arranque = new UserStoryTest2(driver);
        arranque.openGamePage();
        userStory8.acceptConsentIfPresent();
        arranque.clickPlayVsRobot();
        arranque.enterNicknameAndSubmit("test");
    }

    /**
     * A mensagem enviada fica visível no chat.
     */
    @Test
    @DisplayName("UserStoryTest8 - Deve enviar uma mensagem no chat da partida")
    public void testSendChatMessage() {
        userStory8.sendMessage("Boa sorte ISCTE");

        assertTrue(userStory8.isMessageDisplayed("Boa sorte ISCTE"),
                "A mensagem enviada deveria aparecer no chat.");
    }

    /**
     * Fecha o navegador após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}