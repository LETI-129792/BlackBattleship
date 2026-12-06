import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import static org.junit.jupiter.api.Assertions.assertTrue;


/**
 * Classe de testes JUnit 5 para o cenário UserStoryTest7 (visualização do tabuleiro e botão Abort game).
 */
public class UserStoryTest7Test {


    private WebDriver driver;
    private UserStoryTest7 userStory7;


    /**
     * Inicializa o browser Chrome e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory7 = new UserStoryTest7(driver);
    }


    /**
     * Testa a entrada numa partida contra o robot e valida que tanto o tabuleiro adversário
     * como o botão "Abort game" ficam visíveis.
     */
    @Test
    @DisplayName("UserStoryTest7 - Deve mostrar o tabuleiro do Robot e o botão Abort game")
    public void testOpponentBoardAndAbortButtonVisible() {
        userStory7.openGamePage();
        userStory7.clickPlayVsRobot();


        assertTrue(userStory7.isOpponentBoardVisible(),
                "O tabuleiro do adversário (.opponent) deveria estar visível.");
        assertTrue(userStory7.isAbortGameButtonVisible(),
                "O botão 'Abort game' deveria estar visível na partida.");
    }


    /**
     * Fecha o navegador após a conclusão de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

