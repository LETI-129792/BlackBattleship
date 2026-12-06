import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object da US-06: utilizar ferramentas especiais de ataque.
 */
public class UserStoryTest6 {

    private static final String URL = "https://papergames.io/en/battleship";

    /**
     * Localizadores CSS candidatos para os botões das ferramentas especiais, tentados por ordem.
     * Se nenhum funcionar, confirme o localizador com o Inspect Element e coloque-o em primeiro lugar.
     */
    private static final String[] TOOL_CSS = {
            "[class*='weapon'] button",
            "button[class*='weapon']",
            "[class*='weapon'] img",
            "[class*='special'] button",
            "button[class*='bomb'], button[class*='missile']",
            "[class*='tools'] button"
    };

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentButton =
            By.xpath("//button[contains(@class,'fc-cta-consent') or normalize-space(.)='Consent']");
    private final By readyButton = By.xpath(
            "//button[starts-with(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'ready')]");
    private final By attackTitle = deepestElementWithText("attack your opponent");
    private final By attackCells = By.cssSelector(".opponent .cell, .opponent td");
    private final By attackCellsFallback = By.cssSelector(".opponent [class*='cell'], .opponent [class*='square']");

    /** Localizador CSS que encontrou as ferramentas (apenas para diagnóstico). */
    private String lastToolCss = "(nenhum)";

    /** Estado (HTML) de cada célula antes de usar a ferramenta. */
    private List<String> cellsHtmlBefore = new ArrayList<>();

    /**
     * Cria o Page Object da US-06.
     *
     * @param driver WebDriver já inicializado
     */
    public UserStoryTest6(WebDriver driver) {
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

    /**
     * Seleciona a primeira ferramenta especial da barra inferior.
     *
     * @throws NoSuchElementException se nenhum dos localizadores candidatos encontrar ferramentas
     */
    public void selectFirstTool() {
        List<WebElement> tools;
        try {
            tools = wait.until(d -> {
                List<WebElement> found = findTools();
                return found.isEmpty() ? null : found;
            });
        } catch (TimeoutException e) {
            throw new NoSuchElementException(
                    "Nenhuma ferramenta especial encontrada. Confirme o localizador em TOOL_CSS com o Inspect Element.");
        }
        // A primeira arma (alt="default") é o disparo normal e já vem selecionada: escolhe-se a primeira especial.
        WebElement tool = null;
        for (WebElement t : tools) {
            String html = t.getAttribute("outerHTML");
            boolean isDefault = html.toLowerCase().contains("alt=\"default\"");
            boolean usable = t.isEnabled() && !html.toLowerCase().matches("(?s).*class=\"[^\"]*(disabled|locked)[^\"]*\".*");
            System.out.println("[US6] Ferramenta (" + lastToolCss + ") default=" + isDefault + " ativa=" + usable
                    + " | " + html.substring(0, Math.min(300, html.length())));
            if (tool == null && !isDefault && usable) {
                tool = t;
            }
        }
        if (tool == null) {
            throw new NoSuchElementException(
                    "Não há nenhuma ferramenta especial disponível (só o disparo normal). "
                            + "Veja nas mensagens [US6] se as outras armas estão desativadas.");
        }
        try {
            tool.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tool);
        }
        final WebElement chosen = tool;
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3)).until(d -> {
                String cls = chosen.getAttribute("class");
                return cls != null && cls.contains("is-selected");
            });
        } catch (TimeoutException | StaleElementReferenceException e) {
            // segue em frente: o resultado final dirá se a ferramenta foi usada
        }
        humanPause(800);
    }

    /** Usa a ferramenta selecionada numa célula central do tabuleiro adversário. */
    public void useToolOnCell() {
        List<WebElement> cells = wait.until(d -> {
            List<WebElement> found = findAttackCells();
            return found.isEmpty() ? null : found;
        });

        cellsHtmlBefore = new ArrayList<>();
        for (WebElement c : cells) {
            cellsHtmlBefore.add(c.getAttribute("outerHTML"));
        }

        WebElement target = cells.get(Math.min(44, cells.size() - 1));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", target);
        try {
            target.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", target);
        }
        humanPause(800);
    }

    /**
     * Conta as células do tabuleiro adversário cujo estado mudou depois de usar a ferramenta.
     *
     * @return número de células atingidas/reveladas
     */
    public int countRevealedCells() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8)).until(d -> countChangedCells() > 1);
        } catch (TimeoutException e) {
            // devolve o valor final abaixo
        }
        int changed = countChangedCells();
        System.out.println("[US6] Células do tabuleiro: " + findAttackCells().size()
                + " | guardadas antes: " + cellsHtmlBefore.size()
                + " | alteradas: " + changed);
        return changed;
    }

    /**
     * Compara o HTML atual de cada célula com o guardado antes do ataque.
     *
     * @return número de células diferentes
     */
    private int countChangedCells() {
        List<WebElement> cells = findAttackCells();
        int changed = 0;
        for (int i = 0; i < cells.size() && i < cellsHtmlBefore.size(); i++) {
            try {
                if (!cellsHtmlBefore.get(i).equals(cells.get(i).getAttribute("outerHTML"))) {
                    changed++;
                }
            } catch (StaleElementReferenceException e) {
                // a célula foi re-renderizada; será avaliada na próxima tentativa
            }
        }
        return changed;
    }

    /**
     * Devolve os botões das ferramentas visíveis (usa o primeiro localizador candidato que encontre algo).
     *
     * @return lista de ferramentas visíveis (vazia se não existirem)
     */
    private List<WebElement> findTools() {
        for (String css : TOOL_CSS) {
            List<WebElement> visible = new ArrayList<>();
            for (WebElement e : driver.findElements(By.cssSelector(css))) {
                try {
                    if (e.isDisplayed()) {
                        visible.add(e);
                    }
                } catch (StaleElementReferenceException ignored) {
                    // ignora elementos re-renderizados
                }
            }
            if (!visible.isEmpty()) {
                lastToolCss = css;
                return visible;
            }
        }
        return new ArrayList<>();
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