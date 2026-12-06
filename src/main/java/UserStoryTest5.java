import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object da US-05: efetuar um disparo simples no tabuleiro adversário.
 */
public class UserStoryTest5 {

    private static final String URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentButton =
            By.xpath("//button[contains(@class,'fc-cta-consent') or normalize-space(.)='Consent']");
    private final By readyButton = By.xpath(
            "//button[starts-with(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'ready')]");
    private final By attackTitle = deepestElementWithText("attack your opponent");

    // Células do tabuleiro adversário (o localizador principal é tentado primeiro).
    private final By attackCells = By.cssSelector(".opponent .cell, .opponent td");
    private final By attackCellsFallback = By.cssSelector(".opponent [class*='cell'], .opponent [class*='square']");

    private String cellHtmlBeforeShot;

    /**
     * Cria o Page Object da US-05.
     *
     * @param driver WebDriver já inicializado
     */
    public UserStoryTest5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    /** Abre a página do jogo com a janela maximizada. */
    public void openGamePage() {
        driver.get(URL);
        driver.manage().window().maximize();
    }

    /** Aceita a janela de consentimento de dados, se aparecer. */
    public void acceptConsentIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(consentButton))
                    .click();
        } catch (TimeoutException | ElementClickInterceptedException e) {
            // a janela não apareceu: não há nada a fazer
        }
    }

    /**
     * Se existir uma fase de colocação de navios com botão "Ready", confirma-a.
     * Caso contrário não faz nada.
     */
    private void confirmShipPlacementIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(readyButton))
                    .click();
        } catch (TimeoutException | ElementClickInterceptedException e) {
            // não há fase de colocação ou já terminou
        }
    }

    /** Espera que o tabuleiro "Attack your opponent!" esteja visível. */
    public void waitForAttackBoard() {
        confirmShipPlacementIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(attackTitle));
    }

    /** Clica na primeira célula do tabuleiro adversário e guarda o seu estado anterior. */
    public void attackFirstCell() {
        WebElement cell = wait.until(d -> {
            List<WebElement> cells = findAttackCells();
            return (!cells.isEmpty() && cells.get(0).isDisplayed()) ? cells.get(0) : null;
        });
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", cell);
        cellHtmlBeforeShot = cell.getAttribute("outerHTML");
        try {
            cell.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cell);
        }
        humanPause(800);
    }

    /**
     * Verifica se a primeira célula mudou depois do disparo.
     *
     * @return true se a célula clicada mudou (acertou ou falhou)
     */
    public boolean isFirstCellMarked() {
        try {
            return wait.until(d -> {
                List<WebElement> cells = findAttackCells();
                return !cells.isEmpty()
                        && !cellHtmlBeforeShot.equals(cells.get(0).getAttribute("outerHTML"));
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Devolve as células do tabuleiro adversário.
     *
     * @return lista de células (vazia se ainda não existirem)
     */
    private List<WebElement> findAttackCells() {
        List<WebElement> cells = driver.findElements(attackCells);
        if (cells.isEmpty()) {
            cells = driver.findElements(attackCellsFallback);
        }
        return cells;
    }

    /**
     * Constrói um localizador XPath para o elemento mais interior cujo texto contém
     * (sem distinguir maiúsculas de minúsculas) um dos textos indicados.
     *
     * @param lowerTexts textos em minúsculas
     * @return localizador XPath
     */
    private static By deepestElementWithText(String... lowerTexts) {
        StringBuilder cond = new StringBuilder("(");
        for (int i = 0; i < lowerTexts.length; i++) {
            if (i > 0) {
                cond.append(" or ");
            }
            cond.append("contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'")
                    .append(lowerTexts[i]).append("')");
        }
        cond.append(")");
        return By.xpath("//*[not(self::script or self::style)][" + cond + "][not(*[" + cond + "])]");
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