import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para o cenário de definição de nickname na página inicial do Battleship Online.
 */
public class UserStoryTest1 {

    private static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By optionButtonLocator = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInputLocator = By.cssSelector(".input-xl");
    private final By continueButtonLocator = By.cssSelector(".p-3 > .btn");

    /**
     * Inicializa o Page Object com o WebDriver ativo.
     *
     * @param driver instância do WebDriver usada na sessão
     */
    public UserStoryTest1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo e ajusta o tamanho da janela.
     */
    public void openGamePage() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(1265, 1372));
    }

    /**
     * Abre a opção ou janela de definição de nickname.
     */
    public void openNicknameDialog() {
        WebElement optionButton = wait.until(ExpectedConditions.elementToBeClickable(optionButtonLocator));
        optionButton.click();
    }

    /**
     * Escreve o nickname indicado no campo de identificação do jogador.
     *
     * @param nickname nome a introduzir no campo
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInputLocator));
        input.clear();
        input.sendKeys(nickname);
    }

    /**
     * Clica no botão Continue para confirmar o nickname.
     */
    public void confirmNickname() {
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(continueButtonLocator));
        continueButton.click();
    }
}