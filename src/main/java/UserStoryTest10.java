import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object da US-10: depois de desistir de uma partida, regressar ao menu inicial
 * e começar uma nova partida contra o robot.
 */
public class UserStoryTest10 {

    private static final String URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector(".fc-cta-consent, button[aria-label='Consent']");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn");
    private final By nicknameInput = By.cssSelector(".input-xl");
    private final By opponentBoard = By.cssSelector(".opponent");
    private final By abortOrResignButton = By.xpath("//button[contains(.,'Abort game') or contains(.,'Resign')]");
    private final By confirmLeaveButton = By.cssSelector(".btn-danger");

    /**
     * Cria o Page Object da US-10.
     *
     * @param driver WebDriver já inicializado
     */
    public UserStoryTest10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /** Abre a página do jogo com a janela maximizada e fecha o aviso de cookies, se aparecer. */
    public void openGamePage() {
        driver.manage().window().maximize();
        driver.get(URL);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(cookieConsentButton))
                    .click();
        } catch (TimeoutException | ElementClickInterceptedException e) {
            // o aviso de cookies não apareceu
        }
        humanPause(1000);
    }

    /**
     * Clica em "Play vs robot". Se aparecer a janela do nickname, preenche-a e confirma.
     */
    public void clickPlayVsRobot() {
        safeClick(playVsRobotButton);
        humanPause(1500);

        List<WebElement> inputs = driver.findElements(nicknameInput);
        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
            WebElement input = inputs.get(0);
            try {
                input.sendKeys("test", Keys.ENTER);
            } catch (ElementNotInteractableException e) {
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].value = 'test'; arguments[0].dispatchEvent(new Event('input', {bubbles: true}));",
                        input);
                input.sendKeys(Keys.ENTER);
            }
            humanPause(1500);
        }
    }

    /**
     * Verifica se o tabuleiro do adversário está visível, ou seja, se a partida começou.
     *
     * @return true se a partida começou
     */
    public boolean isOpponentBoardVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(opponentBoard)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Desiste da partida (botão "Abort game" ou "Resign") e confirma a saída. */
    public void resignMatch() {
        WebElement resignButton = wait.until(ExpectedConditions.presenceOfElementLocated(abortOrResignButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", resignButton);
        wait.until(ExpectedConditions.elementToBeClickable(confirmLeaveButton)).click();
        humanPause(1500);
    }

    /**
     * Verifica se o jogador voltou ao menu inicial: o botão "Play vs robot" está visível
     * e o botão "Abort game"/"Resign" (que só existe numa partida) já não está.
     *
     * @return true se o jogador está no menu inicial
     */
    public boolean isBackAtHome() {
        try {
            return wait.until(d -> isDisplayedNow(playVsRobotButton) && !isDisplayedNow(abortOrResignButton));
        } catch (TimeoutException e) {
            // Diagnóstico: mostra o que está realmente no ecrã
            System.out.println("[US10] Play vs robot visível: " + isDisplayedNow(playVsRobotButton)
                    + " | Abort/Resign visível: " + isDisplayedNow(abortOrResignButton)
                    + " | URL: " + driver.getCurrentUrl());
            return false;
        }
    }

    /**
     * Indica se existe algum elemento visível com o localizador dado (sem esperar).
     *
     * @param locator localizador do elemento
     * @return true se pelo menos um elemento está visível
     */
    private boolean isDisplayedNow(By locator) {
        for (WebElement e : driver.findElements(locator)) {
            try {
                if (e.isDisplayed()) {
                    return true;
                }
            } catch (StaleElementReferenceException ignored) {
                // elemento redesenhado: ignora
            }
        }
        return false;
    }

    /**
     * Faz scroll até ao elemento e clica nele, usando JavaScript se o clique for intercetado.
     *
     * @param locator localizador do elemento
     */
    private void safeClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Pausa breve para simular a utilização humana da GUI.
     *
     * @param millis tempo de espera em milissegundos
     */
    private void humanPause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}