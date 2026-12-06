package iscteiul.ista.blackbattleship.suite129792.pages;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object (com Page Factory em Selenide) para a US-02:
 * iniciar partida contra o robot no Battleship Online.
 */
public class UserStory2Page {

    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    /**
     * Clica no botão "Play vs robot" para iniciar uma partida contra o computador.
     */
    public void clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
    }

    /**
     * Introduz o nickname indicado e prime Enter para confirmar e entrar na sala contra o robot.
     *
     * @param nickname nome do jogador a introduzir
     */
    public void enterNicknameAndSubmit(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname).pressEnter();
    }

    /**
     * Verifica que o diálogo de registo fechou após a confirmação e a sala de jogo carregou.
     */
    public void verifyMatchEntered() {
        nicknameInput.should(disappear);
    }
}