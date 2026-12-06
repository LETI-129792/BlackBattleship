import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para o cenário UserStoryTest3 (Create tournament e Play with a friend).
 */
public class UserStoryTest3Test {

    private WebDriver driver;
    private UserStoryTest3 userStory3;

    /**
     * Inicializa o browser Chrome e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory3 = new UserStoryTest3(driver);
    }

    /**
     * Testa o fluxo completo da US-03: aceder a "Create tournament", voltar ao início
     * e aceder a "Play with a friend".
     */
    @Test
    @DisplayName("UserStoryTest3 - Deve aceder a Create tournament e Play with a friend")
    public void testCreateTournamentAndPlayWithFriend() {
        userStory3.openGamePage();

        // Passo 1: Clicar em Create tournament
        userStory3.clickCreateTournament();
        assertTrue(userStory3.isActionResponseVisible(),
                "Deveria abrir a secção ou janela de Create tournament.");

        // Passo 2: Voltar ao início
        userStory3.returnToHome();

        // Passo 3: Clicar em Play with a friend
        userStory3.clickPlayWithFriend();
        assertTrue(userStory3.isActionResponseVisible(),
                "Deveria abrir a secção ou janela de Play with a friend.");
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