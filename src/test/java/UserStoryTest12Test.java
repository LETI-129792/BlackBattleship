import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import static org.junit.jupiter.api.Assertions.assertTrue;


/**
 * Classe de testes JUnit 5 para o cenário UserStoryTest12 (acesso à Shop).
 */
public class UserStoryTest12Test {


    private WebDriver driver;
    private UserStoryTest12 userStory12;


    /**
     * Inicializa o browser Chrome e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory12 = new UserStoryTest12(driver);
    }


    /**
     * Testa a navegação para a página da loja ("Shop") a partir do jogo.
     */
    @Test
    @DisplayName("UserStoryTest12 - Deve navegar para a página da Shop")
    public void testNavigateToShop() {
        userStory12.openGamePage();
        userStory12.clickShop();


        assertTrue(userStory12.getCurrentUrl().contains("/en/shop"),
                "O URL deveria conter '/en/shop' após clicar na Shop.");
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

