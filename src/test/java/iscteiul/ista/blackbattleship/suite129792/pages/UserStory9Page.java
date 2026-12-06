package iscteiul.ista.blackbattleship.suite129792.pages;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object (com Page Factory em Selenide) para a US-09:
 * desistência da partida em curso no Battleship Online.
 */
public class UserStory9Page {

    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".fc-cta-consent, button[aria-label='Consent']")
    private SelenideElement cookieConsentButton;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//button[contains(.,'Abort game') or contains(.,'Resign')]")
    private SelenideElement abortOrResignButton;

    @FindBy(css = ".btn-danger")
    private SelenideElement confirmLeaveButton;

    /**
     * Fecha o pop-up de consentimento de cookies caso surja no ecrã.
     */
    public void dismissCookiesIfPresent() {
        try {
            cookieConsentButton.shouldBe(visible, Duration.ofSeconds(4)).click();
            cookieConsentButton.should(disappear);
        } catch (AssertionError ignored) {
            // O banner de cookies não apareceu nesta execução
        }
    }

    /**
     * Inicia uma partida contra o robot e confirma o nickname do jogador.
     *
     * @param nickname nome do jogador a introduzir
     */
    public void startMatchAgainstRobot(String nickname) {
        playVsRobotButton.shouldBe(visible).click();
        nicknameInput.shouldBe(visible).setValue(nickname).pressEnter();
    }

    /**
     * Clica no botão para abandonar ou desistir da partida e confirma a saída no diálogo.
     */
    public void resignMatch() {
        abortOrResignButton.should(exist).click(ClickOptions.usingJavaScript());
        confirmLeaveButton.shouldBe(visible).click();
    }

    /**
     * Verifica que o diálogo de confirmação de desistência fechou após confirmar.
     */
    public void verifyResignConfirmed() {
        confirmLeaveButton.should(disappear);
    }
}