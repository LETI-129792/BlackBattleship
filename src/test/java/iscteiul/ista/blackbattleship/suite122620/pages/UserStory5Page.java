package iscteiul.ista.blackbattleship.suite122620.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object Selenide da US-05: efetuar um disparo simples no tabuleiro adversário.
 */
public class UserStory5Page {

    @FindBy(xpath = "//button[contains(@class,'fc-cta-consent') or normalize-space(.)='Consent']")
    private SelenideElement consentButton;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    @FindBy(xpath = "//button[starts-with(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'ready')]")
    private SelenideElement readyButton;

    @FindBy(xpath = "//*[not(self::script or self::style)][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'attack your opponent')][not(*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'attack your opponent')])]")
    private SelenideElement attackTitle;

    @FindBy(css = ".opponent .cell, .opponent td, .opponent [class*='cell'], .opponent [class*='square']")
    private ElementsCollection attackCells;

    private String cellHtmlBeforeShot;

    /**
     * Aceita a janela de consentimento de cookies, caso apareça.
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
     * Confirma a colocação de navios (botão Ready) se aparecer e aguarda pelo tabuleiro de ataque.
     */
    public void waitForAttackBoard() {
        if (readyButton.is(visible, Duration.ofSeconds(3))) {
            readyButton.click();
        }
        attackTitle.shouldBe(visible, Duration.ofSeconds(25));
    }

    /**
     * Guarda o HTML da primeira célula adversária e dispara sobre ela.
     */
    public void attackFirstCell() {
        SelenideElement cell = attackCells.filter(visible).first().shouldBe(visible, Duration.ofSeconds(15));
        cell.scrollIntoCenter();
        cellHtmlBeforeShot = cell.getAttribute("outerHTML");
        try {
            cell.click();
        } catch (Exception e) {
            executeJavaScript("arguments[0].click();", cell);
        }
        sleep(800);
    }

    /**
     * Verifica se o estado HTML da primeira célula mudou após o disparo.
     *
     * @return true se a célula ficou marcada (acerto ou falha).
     */
    public boolean isFirstCellMarked() {
        long end = System.currentTimeMillis() + 8000;
        while (System.currentTimeMillis() < end) {
            SelenideElement cell = attackCells.filter(visible).first();
            if (cell.exists() && cellHtmlBeforeShot != null
                    && !cellHtmlBeforeShot.equals(cell.getAttribute("outerHTML"))) {
                return true;
            }
            sleep(300);
        }
        return false;
    }
}