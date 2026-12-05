import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Teste JUnit para a US-02: iniciar partida contra o robot no Battleship Online.
 */
class UserStoryTest2Test {

    private WebDriver driver;
    private UserStoryTest2 page;

    /**
     * Prepara o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        page = new UserStoryTest2(driver);
    }

    /**
     * Fecha o browser após cada execução de teste.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que o jogador consegue selecionar "Play vs robot", confirmar o nickname
     * e entrar na sala de jogo contra o computador.
     */
    @Test
    void testStartMatchAgainstRobot() {
        page.openGamePage();
        page.clickPlayVsRobot();
        page.enterNicknameAndSubmit("test");

        assertTrue(page.isMatchEntered(), "A sala de jogo contra o robot deveria carregar após confirmar o nickname.");
    }
}