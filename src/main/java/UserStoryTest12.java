import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;


/**
 * Page Object Class correspondente ao cenário UserStoryTest12.
 * Encapsula o acesso à secção Shop do Battleship Online.
 */
public class UserStoryTest12 {


    private final WebDriver driver;
    private final WebDriverWait wait;


    private static final String BASE_URL = "https://papergames.io/en/battleship";


    // Localizador baseado no TestSuite_129799.side
    private final By shopLink = By.xpath("//a[contains(@href, '/en/shop') or contains(normalize-space(.), 'Shop')]");


    /**
     * Construtor da classe Page Object UserStoryTest12.
     *
     * @param driver instância do WebDriver utilizada nos testes
     */
    public UserStoryTest12(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    /**
     * Abre a página principal do jogo e define o tamanho da janela.
     */
    public void openGamePage() {
        driver.get(BASE_URL);
        driver.manage().window().setSize(new Dimension(1208, 1027));
        humanPause(1200);
    }


    /**
     * Clica na opção "Shop" do menu de navegação.
     */
    public void clickShop() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(shopLink));
        element.click();
        wait.until(ExpectedConditions.urlContains("/shop"));
        humanPause(1500);
    }


    /**
     * Obtém o URL atual da página.
     *
     * @return URL atual no browser
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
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

