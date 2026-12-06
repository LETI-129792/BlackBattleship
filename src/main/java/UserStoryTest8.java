import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object da US-08: enviar mensagens no chat da partida.
 */
public class UserStoryTest8 {

    private static final String URL = "https://papergames.io/en/battleship";

    /**
     * Localizadores CSS candidatos para o campo de escrita do chat, tentados por ordem.
     * Se nenhum funcionar, confirme o localizador com o Inspect Element e coloque-o em primeiro lugar.
     */
    private static final String[] CHAT_INPUT_CSS = {
            "textarea[formcontrolname='message']",
            "input[placeholder*='message' i]",
            "textarea[placeholder*='message' i]",
            "input[placeholder*='chat' i]",
            "textarea[placeholder*='chat' i]",
            "app-chat input",
            "app-chat textarea",
            "[class*='chat'] input",
            "[class*='chat'] textarea"
    };

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentButton =
            By.xpath("//button[contains(@class,'fc-cta-consent') or normalize-space(.)='Consent']");
    private final By chatToggle = By.cssSelector("button[class*='chat'], [aria-label*='chat' i]");

    /**
     * Cria o Page Object da US-08.
     *
     * @param driver WebDriver já inicializado
     */
    public UserStoryTest8(WebDriver driver) {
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
     * Escreve uma mensagem no chat e envia-a com Enter.
     * Se o campo de chat não estiver visível, tenta primeiro abrir o chat.
     *
     * @param message texto da mensagem
     * @throws NoSuchElementException se não for encontrado o campo de escrita do chat
     */
    public void sendMessage(String message) {
        WebElement input = findVisibleChatInput();
        if (input == null) {
            List<WebElement> toggles = driver.findElements(chatToggle);
            if (!toggles.isEmpty()) {
                try {
                    toggles.get(0).click();
                } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
                    // segue para a espera abaixo
                }
                humanPause(800);
            }
        }
        try {
            input = wait.until(d -> findVisibleChatInput());
        } catch (TimeoutException e) {
            throw new NoSuchElementException(
                    "Campo de chat não encontrado. Confirme o localizador em CHAT_INPUT_CSS com o Inspect Element.");
        }
        // Um anúncio em vídeo pode intercetar o clique; nesse caso dá-se o foco por JavaScript.
        try {
            input.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", input);
        }
        input.sendKeys(message, Keys.ENTER);
        humanPause(800);
    }

    /**
     * Verifica se a mensagem enviada aparece no chat.
     *
     * @param message texto esperado
     * @return true se a mensagem aparece no chat
     */
    public boolean isMessageDisplayed(String message) {
        String lower = message.toLowerCase().replace("'", "");
        String cond = "contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'"
                + lower + "')";
        By messageLocator = By.xpath(
                "//*[not(self::script or self::style or self::input or self::textarea)][" + cond + "][not(*[" + cond + "])]");
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(messageLocator)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Procura o campo de escrita do chat entre os localizadores candidatos.
     *
     * @return o campo visível, ou null se não existir
     */
    private WebElement findVisibleChatInput() {
        for (String css : CHAT_INPUT_CSS) {
            for (WebElement e : driver.findElements(By.cssSelector(css))) {
                try {
                    if (e.isDisplayed() && e.isEnabled()) {
                        return e;
                    }
                } catch (StaleElementReferenceException ignored) {
                    // ignora elementos re-renderizados
                }
            }
        }
        return null;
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