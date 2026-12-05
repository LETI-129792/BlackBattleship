import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para o cenário de consulta das regras e guias do jogo Battleship Online (US-04).
 */
public class UserStoryTest4 {

    private static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By gameGuidesLinkLocator = By.xpath("//span[contains(.,'Game guides')]");

    /**
     * Inicializa o Page Object com o WebDriver ativo.
     *
     * @param driver instância do WebDriver usada na sessão
     */
    public UserStoryTest4(WebDriver driver) {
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
     * Clica na opção "Game guides" do menu lateral e muda o foco para a nova janela/separador aberto.
     */
    public void openGameGuidesAndSwitchWindow() {
        String originalWindow = driver.getWindowHandle();
        Set<String> existingWindows = driver.getWindowHandles();

        WebElement guidesLink = wait.until(ExpectedConditions.elementToBeClickable(gameGuidesLinkLocator));
        guidesLink.click();

        wait.until(d -> d.getWindowHandles().size() > existingWindows.size());
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    /**
     * Obtém o URL atual do separador ativo após abrir os guias do jogo.
     *
     * @return URL da página de guias/regras aberta
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}