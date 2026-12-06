import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de testes JUnit para a US-06: ferramentas especiais de ataque.
 */
public class UserStoryTest6Test {

    private WebDriver driver;
    private UserStoryTest6 userStory6;

    /**
     * Inicializa o browser, aceita o consentimento, entra numa partida contra o robot
     * (com nickname) e cria o Page Object da US-06.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory6 = new UserStoryTest6(driver);
        UserStoryTest2 arranque = new UserStoryTest2(driver);
        arranque.openGamePage();
        userStory6.acceptConsentIfPresent();
        arranque.clickPlayVsRobot();
        arranque.enterNicknameAndSubmit("test");
    }

    /**
     * O jogador usa uma ferramenta especial e várias células são afetadas.
     */
    @Test
    @DisplayName("UserStoryTest6 - Deve usar uma ferramenta especial e afetar várias células")
    public void testSpecialTool() {
        userStory6.waitForAttackBoard();
        userStory6.selectFirstTool();
        userStory6.useToolOnCell();

        assertTrue(userStory6.countRevealedCells() > 1,
                "A ferramenta deveria afetar mais do que uma célula.");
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