import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de testes JUnit para a US-10: desistir da partida, regressar ao menu inicial
 * e começar uma nova partida contra o robot.
 */
public class UserStoryTest10Test {

    private WebDriver driver;
    private UserStoryTest10 userStory10;

    /**
     * Abre o jogo, começa uma partida contra o robot e desiste dela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory10 = new UserStoryTest10(driver);
        userStory10.openGamePage();
        userStory10.clickPlayVsRobot();
        userStory10.resignMatch();
    }

    /**
     * Depois de desistir, o jogador regressa ao menu inicial.
     */
    @Test
    @DisplayName("UserStoryTest10 - Deve regressar ao menu inicial depois de desistir")
    public void testBackToHomeAfterResign() {
        assertTrue(userStory10.isBackAtHome(), "Deveria regressar ao menu inicial.");
    }

    /**
     * Depois de desistir, o jogador consegue começar uma nova partida.
     */
    @Test
    @DisplayName("UserStoryTest10 - Deve começar uma nova partida depois de desistir")
    public void testPlayAgainAfterResign() {
        assertTrue(userStory10.isBackAtHome(), "Deveria regressar ao menu inicial.");
        userStory10.clickPlayVsRobot();
        assertTrue(userStory10.isOpponentBoardVisible(), "Deveria começar uma nova partida.");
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