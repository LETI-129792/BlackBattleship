import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para o cenário de desistência da partida em curso no Battleship Online (US-09).
 */
public class UserStoryTest9 {

    private static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButtonLocator = By.cssSelector(".fc-cta-consent, button[aria-label='Consent']");
    private final By playVsRobotButtonLocator = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInputLocator = By.cssSelector(".input-xl");
    private final By abortOrResignButtonLocator = By.xpath("//button[contains(.,'Abort game') or contains(.,'Resign')]");
    private final By confirmLeaveButtonLocator = By.cssSelector(".btn-danger");

    /**
     * Inicializa o Page Object com o WebDriver ativo.
     *
     * @param driver instância do WebDriver usada na sessão
     */
    public UserStoryTest9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo, define o tamanho da janela e fecha o aviso de cookies se surgir.
     */
    public void openGamePage() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(1265, 1372));
        dismissCookiesIfPresent();
    }

    /**
     * Fecha o pop-up de consentimento de cookies caso esteja visível no ecrã.
     */
    public void dismissCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement consentButton = shortWait.until(ExpectedConditions.elementToBeClickable(cookieConsentButtonLocator));
            consentButton.click();
            shortWait.until(ExpectedConditions.invisibilityOf(consentButton));
        } catch (TimeoutException ignored) {
            // O banner de cookies não apareceu nesta execução
        }
    }

    /**
     * Inicia uma partida contra o robot e confirma o nickname do jogador.
     *
     * @param nickname nome do jogador a introduzir
     */
    public void startMatchAgainstRobot(String nickname) {
        WebElement playButton = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButtonLocator));
        playButton.click();

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInputLocator));
        input.clear();
        input.sendKeys(nickname);
        input.sendKeys(Keys.ENTER);
    }

    /**
     * Clica no botão para abandonar ou desistir da partida e confirma a saída no diálogo.
     */
    public void resignMatch() {
        WebElement resignButton = wait.until(ExpectedConditions.presenceOfElementLocated(abortOrResignButtonLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", resignButton);

        WebElement confirmButton = wait.until(ExpectedConditions.elementToBeClickable(confirmLeaveButtonLocator));
        confirmButton.click();
    }

    /**
     * Verifica se o diálogo de confirmação de desistência fechou após confirmar.
     *
     * @return {@code true} se o botão de confirmação deixou de estar visível
     */
    public boolean isResignConfirmed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(confirmLeaveButtonLocator));
    }
}