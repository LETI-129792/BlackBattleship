import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.List;


/**
 * Page Object Class correspondente ao cenário UserStoryTest7.
 * Encapsula a entrada numa partida contra o robot e a verificação do tabuleiro e do botão Abort game.
 */
public class UserStoryTest7 {


    private final WebDriver driver;
    private final WebDriverWait wait;


    private static final String BASE_URL = "https://papergames.io/en/battleship";


    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn");
    private final By guestDialogInput = By.cssSelector("app-guest-registration-dialog input[formcontrolname='username'], mat-dialog-container input.input-xl");
    private final By guestDialogSubmit = By.cssSelector("app-guest-registration-dialog button[type='submit'], mat-dialog-container button[type='submit']");
    private final By opponentBoard = By.cssSelector(".opponent");
    private final By abortGameButton = By.xpath("//button[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'abort game')]");


    /**
     * Construtor da classe Page Object UserStoryTest7.
     *
     * @param driver instância do WebDriver utilizada nos testes
     */
    public UserStoryTest7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }


    /**
     * Abre a página principal do jogo com a janela maximizada.
     */
    public void openGamePage() {
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        humanPause(1200);
    }


    /**
     * Clica no botão "Play vs Robot" e preenche o nickname caso o modal de convidado apareça.
     */
    public void clickPlayVsRobot() {
        safeClick(playVsRobotButton);
        humanPause(1500);


        List<WebElement> dialogInputs = driver.findElements(guestDialogInput);
        if (!dialogInputs.isEmpty()) {
            WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(guestDialogInput));
            String nickname = "Player129799";


            try {
                wait.until(ExpectedConditions.elementToBeClickable(input));
                input.sendKeys(nickname);
            } catch (ElementNotInteractableException e) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript(
                        "arguments[0].focus();" +
                                "arguments[0].value = arguments[1];" +
                                "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                                "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                        input, nickname
                );
            }


            humanPause(500);


            if (!driver.findElements(guestDialogSubmit).isEmpty()) {
                safeClick(guestDialogSubmit);
            } else {
                input.sendKeys(Keys.ENTER);
            }
            humanPause(1500);
        }
    }


    /**
     * Verifica se o tabuleiro do adversário (Robot) está visível no ecrã.
     *
     * @return true se o tabuleiro estiver visível
     */
    public boolean isOpponentBoardVisible() {
        WebElement board = wait.until(ExpectedConditions.visibilityOfElementLocated(opponentBoard));
        humanPause(1000);
        return board.isDisplayed();
    }


    /**
     * Verifica se o botão "Abort game" (desistir) está visível no ecrã.
     *
     * @return true se o botão de desistir estiver visível
     */
    public boolean isAbortGameButtonVisible() {
        WebElement abortBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(abortGameButton));
        humanPause(1000);
        return abortBtn.isDisplayed();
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

