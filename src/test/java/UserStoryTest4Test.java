import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Teste JUnit para a US-04: consultar regras e guias do jogo no Battleship Online.
 */
class UserStoryTest4Test {

    private WebDriver driver;
    private UserStoryTest4 page;

    /**
     * Prepara o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        page = new UserStoryTest4(driver);
    }

    /**
     * Fecha todas as janelas do browser após cada execução de teste.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que o jogador consegue abrir a secção "Game guides" num novo separador
     * e navegar para a página de regras/guias.
     */
    @Test
    void testOpenGameGuides() {
        page.openGamePage();
        page.openGameGuidesAndSwitchWindow();

        String currentUrl = page.getCurrentUrl();
        assertNotEquals("https://papergames.io/en/battleship", currentUrl);
        assertTrue(currentUrl.contains("papergames.io"), "Deveria abrir a página de guias no domínio papergames.io.");
    }
}