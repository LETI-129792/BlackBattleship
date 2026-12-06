import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.List;


/**
 * Page Object Class correspondente ao cenário UserStoryTest11.
 * Encapsula a navegação pelas secções Friends, RANKA e History.
 */
public class UserStoryTest11 {


    private final WebDriver driver;
    private final WebDriverWait wait;


    private static final String BASE_URL = "https://papergames.io/en/battleship";


    private final By friendsLink = By.xpath("//a[contains(@href, '/friends') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'friends')]");
    private final By rankaLink = By.xpath("//a[contains(@href, '/ranka') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'ranka')]");
    private final By historyLink = By.xpath("//a[contains(@href, '/history') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'history')]");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn");
    private final By guestDialogInput = By.cssSelector("app-guest-registration-dialog input[formcontrolname='username'], mat-dialog-container input.input-xl");
    private final By guestDialogSubmit = By.cssSelector("app-guest-registration-dialog button[type='submit'], mat-dialog-container button[type='submit']");
    private final By modalDialog = By.cssSelector("mat-dialog-container, .modal-content");


    /**
     * Construtor da classe Page Object UserStoryTest11.
     *
     * @param driver instância do WebDriver utilizada nos testes
     */
    public UserStoryTest11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    /**
     * Abre a página principal do jogo com a janela maximizada e garante uma sessão de convidado
     * caso os menus de utilizador (Friends, RANKA, History) ainda não estejam presentes.
     */
    public void openGamePage() {
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        humanPause(1200);
        ensureGuestSessionIfNeeded();
    }


    /**
     * Regressa à página inicial do Battleship Online.
     */
    public void returnToHome() {
        driver.get(BASE_URL);
        humanPause(1200);
    }


    /**
     * Clica na secção "Friends" do menu.
     */
    public void clickFriends() {
        safeClick(friendsLink);
        humanPause(1500);
    }


    /**
     * Clica na secção "RANKA" do menu.
     */
    public void clickRanka() {
        safeClick(rankaLink);
        humanPause(1500);
    }


    /**
     * Clica na secção "History" do menu.
     */
    public void clickHistory() {
        safeClick(historyLink);
        humanPause(1500);
    }


    /**
     * Verifica se a secção solicitada abriu (mudança de URL ou janela modal).
     *
     * @return true se a navegação ou modal ocorreu com sucesso
     */
    public boolean isSectionOpened() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(d ->
                    !d.getCurrentUrl().equals(BASE_URL)
                            || (!d.findElements(modalDialog).isEmpty() && d.findElements(modalDialog).get(0).isDisplayed())
            );
        } catch (TimeoutException ignored) {
            // Avalia o estado final imediatamente abaixo
        }
        boolean urlChanged = !driver.getCurrentUrl().equals(BASE_URL);
        boolean dialogOpen = !driver.findElements(modalDialog).isEmpty()
                && driver.findElements(modalDialog).get(0).isDisplayed();
        return urlChanged || dialogOpen;
    }


    /**
     * Se os links de perfil não estiverem presentes numa sessão limpa sem cookies,
     * regista um nickname de convidado para desbloquear o menu lateral.
     */
    private void ensureGuestSessionIfNeeded() {
        if (driver.findElements(friendsLink).isEmpty()) {
            safeClick(playVsRobotButton);
            humanPause(1200);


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
                humanPause(1200);
            }


            driver.get(BASE_URL);
            humanPause(1200);
        }
    }


    /**
     * Localiza o elemento e efetua o clique de forma resiliente, recorrendo a JavaScript
     * se o elemento estiver num menu colapsado ou intercetado por outro componente.
     *
     * @param locator localizador do elemento a clicar
     */
    private void safeClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(element))
                    .click();
        } catch (TimeoutException | ElementNotInteractableException e) {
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

