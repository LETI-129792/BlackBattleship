package iscteiul.ista.blackbattleship.suite122620.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object Selenide da US-06: utilizar ferramentas especiais de ataque.
 */
public class UserStory6Page {

    private static final String[] TOOL_CSS = {
            "[class*='weapon'] button",
            "button[class*='weapon']",
            "[class*='weapon'] img",
            "[class*='special'] button",
            "button[class*='bomb'], button[class*='missile']",
            "[class*='tools'] button"
    };

    private static final String CELLS_CSS = ".opponent .cell, .opponent td, .opponent [class*='cell'], .opponent [class*='square']";

    @FindBy(xpath = "//button[contains(@class,'fc-cta-consent') or normalize-space(.)='Consent']")
    private SelenideElement consentButton;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    @FindBy(xpath = "//button[starts-with(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'ready')]")
    private SelenideElement readyButton;

    @FindBy(css = ".opponent")
    private SelenideElement opponentBoard;

    @FindBy(css = CELLS_CSS)
    private ElementsCollection attackCells;

    private List<String> cellsHtmlBefore = new ArrayList<>();

    /**
     * Aceita a janela de consentimento de dados, se aparecer.
     */
    public void acceptConsentIfPresent() {
        if (consentButton.is(visible, Duration.ofSeconds(4))) {
            consentButton.click();
        }
    }

    /**
     * Clica em "Play vs robot" e preenche o nickname caso a janela modal apareça.
     *
     * @param nickname Nome do jogador a utilizar.
     */
    public void startGameAgainstRobot(String nickname) {
        playVsRobotButton.shouldBe(visible, Duration.ofSeconds(15)).scrollIntoCenter().click();
        sleep(1000);

        SelenideElement input = $$(".input-xl").filter(visible).first();
        if (input.exists() && input.is(visible)) {
            try {
                input.sendKeys(nickname, Keys.ENTER);
            } catch (Exception e) {
                executeJavaScript(
                        "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', {bubbles: true}));",
                        input, nickname);
                input.sendKeys(Keys.ENTER);
            }
        }
    }

    /**
     * Confirma a colocação de navios (se existir) e espera que o tabuleiro do adversário fique visível.
     */
    public void waitForAttackBoard() {
        long end = System.currentTimeMillis() + 30000;
        while (System.currentTimeMillis() < end) {
            if (readyButton.is(visible)) {
                try {
                    readyButton.click();
                } catch (Exception ignored) {
                    executeJavaScript("arguments[0].click();", readyButton);
                }
            }
            if (opponentBoard.is(visible)) {
                return;
            }
            sleep(400);
        }
        opponentBoard.shouldBe(visible, Duration.ofSeconds(5));
    }

    /**
     * Seleciona a primeira ferramenta especial ativa (ignorando a arma default).
     */
    public void selectFirstTool() {
        List<SelenideElement> tools = new ArrayList<>();
        long end = System.currentTimeMillis() + 15000;
        while (System.currentTimeMillis() < end && tools.isEmpty()) {
            for (String css : TOOL_CSS) {
                ElementsCollection found = $$(css).filter(visible);
                if (!found.isEmpty()) {
                    for (SelenideElement el : found) {
                        tools.add(el);
                    }
                    break;
                }
            }
            if (tools.isEmpty()) {
                sleep(300);
            }
        }

        if (tools.isEmpty()) {
            throw new NoSuchElementException("Nenhuma ferramenta especial encontrada.");
        }

        SelenideElement chosenTool = null;
        for (SelenideElement t : tools) {
            String html = t.getAttribute("outerHTML");
            if (html != null) {
                boolean isDefault = html.toLowerCase().contains("alt=\"default\"");
                boolean usable = t.isEnabled() && !html.toLowerCase().matches("(?s).*class=\"[^\"]*(disabled|locked)[^\"]*\".*");
                if (!isDefault && usable) {
                    chosenTool = t;
                    break;
                }
            }
        }

        if (chosenTool == null) {
            throw new NoSuchElementException("Não há nenhuma ferramenta especial disponível (só o disparo normal).");
        }

        try {
            chosenTool.click();
        } catch (Exception e) {
            executeJavaScript("arguments[0].click();", chosenTool);
        }
        sleep(800);
    }

    /**
     * Usa a ferramenta selecionada numa célula central do tabuleiro adversário.
     */
    public void useToolOnCell() {
        ElementsCollection visibleCells = attackCells.filter(visible);
        visibleCells.first().shouldBe(visible, Duration.ofSeconds(15));

        cellsHtmlBefore = snapshotCellsHtml();

        SelenideElement target = visibleCells.get(Math.min(44, visibleCells.size() - 1));
        target.scrollIntoCenter();
        try {
            target.click();
        } catch (Exception e) {
            executeJavaScript("arguments[0].click();", target);
        }
        sleep(800);
    }

    /**
     * Conta as células do tabuleiro adversário cujo estado mudou depois de usar a ferramenta.
     *
     * @return número de células atingidas/reveladas.
     */
    public int countRevealedCells() {
        long end = System.currentTimeMillis() + 8000;
        while (System.currentTimeMillis() < end) {
            if (countChangedCells() > 1) {
                break;
            }
            sleep(300);
        }
        return countChangedCells();
    }

    private List<String> snapshotCellsHtml() {
        List<String> snapshot = executeJavaScript(
                "return Array.from(document.querySelectorAll(arguments[0]))" +
                        ".filter(el => el.offsetParent !== null)" +
                        ".map(el => el.outerHTML);",
                CELLS_CSS
        );
        return snapshot != null ? snapshot : new ArrayList<>();
    }

    private int countChangedCells() {
        List<String> currentHtmlList = snapshotCellsHtml();
        int changed = 0;
        for (int i = 0; i < currentHtmlList.size() && i < cellsHtmlBefore.size(); i++) {
            String before = cellsHtmlBefore.get(i);
            String after = currentHtmlList.get(i);
            if (before != null && !before.equals(after)) {
                changed++;
            }
        }
        return changed;
    }
}