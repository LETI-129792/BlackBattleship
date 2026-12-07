package iscteiul.ista.blackbattleship.suite122620.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object referente à User Story 10: iniciar partida contra o robot, desistir,
 * regressar ao menu inicial e iniciar uma nova partida.
 */
public class UserStory10Page {

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(css = ".opponent")
    private SelenideElement opponentBoard;

    @FindBy(xpath = "//button[contains(.,'Abort game') or contains(.,'Resign')]")
    private SelenideElement abortOrResignButton;

    @FindBy(css = ".btn-danger")
    private SelenideElement confirmDangerButton;

    /**
     * Inicia a primeira partida contra o robot introduzindo o nickname e pressionando Enter.
     *
     * @param nickname Nome do jogador a utilizar.
     */
    public void startFirstGameAgainstRobot(String nickname) {
        playVsRobotButton.shouldBe(visible, Duration.ofSeconds(15)).click();
        nicknameInput.shouldBe(visible, Duration.ofSeconds(15)).setValue(nickname).pressEnter();
    }

    /**
     * Aguarda que o tabuleiro do adversário esteja visível na sala de jogo.
     */
    public void waitForOpponentBoard() {
        opponentBoard.shouldBe(visible, Duration.ofSeconds(30));
    }

    /**
     * Desiste da partida atual clicando em Abort game / Resign e confirmando no modal.
     */
    public void abortCurrentGame() {
        abortOrResignButton.shouldBe(visible, Duration.ofSeconds(30)).click();
        confirmDangerButton.shouldBe(visible).click();
    }

    /**
     * Aguarda o regresso ao menu principal e clica novamente em Play vs robot.
     */
    public void startNewGameFromMenu() {
        playVsRobotButton.shouldBe(visible, Duration.ofSeconds(20)).click();
    }
}