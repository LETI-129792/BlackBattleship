import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para o cenário de início de partida contra o robot no Battleship Online (US-02).
 */
public class UserStoryTest2 {

    private static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playVsRobotButtonLocator = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInputLocator = By.cssSelector(".input-xl");

    /**
     * Inicializa o Page Object com o WebDriver ativo.
     *
     * @param driver instância do WebDriver usada na sessão
     */
    public UserStoryTest2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo e define o tamanho da janela.
     */
    public void openGamePage() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(1265, 1372));
    }

    /**
     * Clica no botão "Play vs robot" para iniciar uma partida contra o computador.
     */
    public void clickPlayVsRobot() {
        WebElement playButton = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButtonLocator));
        playButton.click();
    }

    /**
     * Introduz o nickname indicado e prime Enter para confirmar e entrar na sala contra o robot.
     *
     * @param nickname nome do jogador a introduzir
     */
    public void enterNicknameAndSubmit(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInputLocator));
        input.clear();
        input.sendKeys(nickname);
        input.sendKeys(Keys.ENTER);
    }

    /**
     * Aguarda que o diálogo de registo feche e verifica se a sala de jogo carregou.
     *
     * @return {@code true} se o diálogo desapareceu após a confirmação
     */
    public boolean isMatchEntered() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(nicknameInputLocator));
    }
}