import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário UserStoryTest3.
 * Encapsula os elementos e ações para criar torneio ou jogar com um amigo no Battleship Online.
 */
public class UserStoryTest3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final By createTournamentLink = By.xpath("//*[self::a or self::button][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create tournament')]");
    private final By playWithFriendLink = By.xpath("//*[self::a or self::button][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'play with a friend')]");
    private final By modalDialog = By.cssSelector("mat-dialog-container, .modal-content");

    /**
     * Construtor da classe Page Object UserStoryTest3.
     *
     * @param driver instância do WebDriver utilizada nos testes
     */
    public UserStoryTest3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página principal do jogo e ajusta o tamanho da janela conforme gravado.
     */
    public void openGamePage() {
        driver.get(BASE_URL);
        driver.manage().window().setSize(new Dimension(1208, 1027));
        humanPause(1200);
    }

    /**
     * Clica na opção "Create tournament".
     */
    public void clickCreateTournament() {
        safeClick(createTournamentLink);
        humanPause(1500);
    }

    /**
     * Regressa à página inicial do Battleship Online.
     */
    public void returnToHome() {
        driver.get(BASE_URL);
        humanPause(1200);
    }

    /**
     * Clica na opção "Play with a friend".
     */
    public void clickPlayWithFriend() {
        safeClick(playWithFriendLink);
        humanPause(1500);
    }

    /**
     * Verifica se a interface respondeu à ação (abertura de janela/modal ou mudança de URL).
     *
     * @return true se um diálogo estiver visível ou se o URL tiver sido alterado
     */
    public boolean isActionResponseVisible() {
        boolean urlChanged = !driver.getCurrentUrl().equals(BASE_URL);
        boolean dialogOpen = !driver.findElements(modalDialog).isEmpty()
                && driver.findElements(modalDialog).get(0).isDisplayed();
        return urlChanged || dialogOpen;
    }

    /**
     * Faz scroll até ao elemento e clica nele, recorrendo a JavaScript caso um banner intercetar o clique.
     *
     * @param locator localizador do elemento a clicar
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
     * Pausa a execução brevemente para simular a utilização humana da GUI.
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