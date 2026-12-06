import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import static org.junit.jupiter.api.Assertions.assertTrue;


/**
 * Classe de testes JUnit 5 para o cenário UserStoryTest11 (Friends, RANKA e History).
 */
public class UserStoryTest11Test {


    private WebDriver driver;
    private UserStoryTest11 userStory11;


    /**
     * Inicializa o browser Chrome e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory11 = new UserStoryTest11(driver);
    }


    /**
     * Testa a navegação sequencial pelas secções Friends, RANKA e History.
     */
    @Test
    @DisplayName("UserStoryTest11 - Deve aceder a Friends, RANKA e History")
    public void testNavigateFriendsRankaAndHistory() {
        userStory11.openGamePage();


        // 1. Friends
        userStory11.clickFriends();
        assertTrue(userStory11.isSectionOpened(),
                "Deveria abrir a secção ou diálogo de Friends.");


        // 2. Voltar ao início e clicar em RANKA
        userStory11.returnToHome();
        userStory11.clickRanka();
        assertTrue(userStory11.isSectionOpened(),
                "Deveria navegar para a página de classificações RANKA.");


        // 3. Voltar ao início e clicar em History
        userStory11.returnToHome();
        userStory11.clickHistory();
        assertTrue(userStory11.isSectionOpened(),
                "Deveria abrir a secção ou diálogo de History.");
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

