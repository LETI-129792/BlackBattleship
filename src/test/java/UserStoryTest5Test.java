import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de testes JUnit para a US-05: disparo simples no tabuleiro adversário.
 */
public class UserStoryTest5Test {

    private WebDriver driver;
    private UserStoryTest5 userStory5;

    /**
     * Inicializa o browser, aceita o consentimento, entra numa partida contra o robot
     * (com nickname) e cria o Page Object da US-05.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory5 = new UserStoryTest5(driver);
        UserStoryTest2 arranque = new UserStoryTest2(driver);
        arranque.openGamePage();
        userStory5.acceptConsentIfPresent();
        arranque.clickPlayVsRobot();
        arranque.enterNicknameAndSubmit("test");
    }

    /**
     * O jogador dispara numa célula do tabuleiro adversário e a célula fica marcada.
     */
    @Test
    @DisplayName("UserStoryTest5 - Deve efetuar um disparo simples no tabuleiro adversário")
    public void testSimpleShot() {
        userStory5.waitForAttackBoard();
        userStory5.attackFirstCell();

        assertTrue(userStory5.isFirstCellMarked(),
                "A célula atacada deveria ficar marcada (acerto ou falha).");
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