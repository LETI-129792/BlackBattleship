package iscteiul.ista.blackbattleship.suite122620.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object referente à User Story 8: escrever e enviar uma mensagem
 * no chat durante a partida e confirmar a sua exibição.
 */
public class UserStory8Page {

    @FindBy(xpath = "//button[contains(@class,'fc-cta-consent') or normalize-space(.)='Consent']")
    private SelenideElement consentButton;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "button[class*='chat'], [aria-label*='chat' i]")
    private SelenideElement chatToggle;

    /**
     * Inicia uma partida contra o computador introduzindo o nickname e pressionando Enter.
     *
     * @param nickname Nome do jogador a utilizar.
     */
    public void startGameAgainstRobot(String nickname) {
        if (consentButton.is(visible, Duration.ofSeconds(3))) {
            consentButton.click();
        }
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
     * Escreve uma mensagem na caixa de texto visível do chat e envia pressionando Enter.
     *
     * @param message Texto da mensagem a enviar.
     */
    public void sendChatMessage(String message) {
        SelenideElement chatBox = $$("textarea[formcontrolname='message'], [class*='chat'] textarea, [class*='chat'] input")
                .filter(visible)
                .filter(enabled)
                .first();

        if (!chatBox.exists() && chatToggle.is(visible)) {
            try {
                chatToggle.click();
            } catch (Exception ignored) {
            }
            sleep(800);
        }

        chatBox = $$("textarea[formcontrolname='message'], [class*='chat'] textarea, [class*='chat'] input")
                .filter(visible)
                .filter(enabled)
                .first()
                .shouldBe(visible, Duration.ofSeconds(30));

        try {
            chatBox.click();
        } catch (Exception e) {
            executeJavaScript("arguments[0].focus();", chatBox);
        }
        chatBox.sendKeys(message, Keys.ENTER);
    }

    /**
     * Confirma que a mensagem enviada apareceu visível no chat da sala.
     *
     * @param expectedMessage Texto esperado no histórico do chat.
     */
    public void verifyMessageInChat(String expectedMessage) {
        $x("//*[contains(text(),'" + expectedMessage + "')]").shouldBe(visible, Duration.ofSeconds(10));
    }
}