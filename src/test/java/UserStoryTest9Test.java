import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Teste JUnit para a US-09: desistir da partida em curso no Battleship Online.
 */
class UserStoryTest9Test {

    private WebDriver driver;
    private UserStoryTest9 page;

    /**
     * Prepara o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        page = new UserStoryTest9(driver);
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
     * Verifica que o jogador consegue iniciar uma partida contra o robot e desistir com sucesso.
     */
    @Test
    void testResignMatch() {
        page.openGamePage();
        page.startMatchAgainstRobot("test");
        page.resignMatch();

        assertTrue(page.isResignConfirmed(), "A desistência da partida deveria ser confirmada.");
    }
}