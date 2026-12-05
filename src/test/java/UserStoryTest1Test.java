import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Teste JUnit para a US-01: definir nickname na página inicial do Battleship Online.
 */
class UserStoryTest1Test {

    private WebDriver driver;
    private UserStoryTest1 page;
    private WebDriverWait wait;

    /**
     * Prepara o WebDriver, o Page Object e a espera explícita antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        page = new UserStoryTest1(driver);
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
     * Verifica que o jogador consegue introduzir e confirmar um nickname na aplicação.
     */
    @Test
    void testDefineNickname() {
        String nickname = "Test";
        page.openGamePage();
        page.openNicknameDialog();

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".input-xl")));
        page.enterNickname(nickname);
        assertEquals(nickname, input.getAttribute("value"));

        page.confirmNickname();
        boolean dialogClosed = wait.until(
                ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".input-xl"))
        );
        assertTrue(dialogClosed);
    }
}