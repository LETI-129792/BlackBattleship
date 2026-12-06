package iscteiul.ista.blackbattleship.suite129799.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (Selenide + Page Factory) para o cenário UserStoryTest7.
 * Encapsula a entrada numa partida contra o robot e a validação do tabuleiro e do botão Abort game.
 */
public class UserStory7Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "app-guest-registration-dialog input[formcontrolname='username'], mat-dialog-container input.input-xl")
    private SelenideElement guestDialogInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit'], mat-dialog-container button[type='submit']")
    private SelenideElement guestDialogSubmit;

    @FindBy(css = ".opponent")
    private SelenideElement opponentBoard;

    @FindBy(xpath = "//button[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'abort game')]")
    private SelenideElement abortGameButton;

    /**
     * Abre a página principal do Battleship Online.
     *
     * @return instância atual de UserStory7Page
     */
    public UserStory7Page openPage() {
        open(BASE_URL);
        sleep(1000);
        return this;
    }

    /**
     * Inicia partida contra o robot e preenche o nickname caso a janela de convidado apareça.
     */
    public void clickPlayVsRobot() {
        safeClick(playVsRobotButton);
        sleep(1200);

        if (guestDialogInput.exists()) {
            guestDialogInput.shouldBe(visible);
            String nickname = "Player129799";
            try {
                guestDialogInput.setValue(nickname);
            } catch (Throwable e) {
                executeJavaScript(
                        "arguments[0].focus();" +
                                "arguments[0].value = arguments[1];" +
                                "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                                "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                        guestDialogInput, nickname
                );
            }
            sleep(500);
            if (guestDialogSubmit.exists()) {
                safeClick(guestDialogSubmit);
            } else {
                guestDialogInput.pressEnter();
            }
            sleep(1200);
        }
    }

    /**
     * Verifica se o tabuleiro do adversário (Robot) está visível.
     *
     * @return true se o tabuleiro estiver visível
     */
    public boolean isOpponentBoardVisible() {
        opponentBoard.shouldBe(visible);
        sleep(800);
        return opponentBoard.isDisplayed();
    }

    /**
     * Verifica se o botão "Abort game" está visível.
     *
     * @return true se o botão estiver visível
     */
    public boolean isAbortGameButtonVisible() {
        abortGameButton.shouldBe(visible);
        sleep(800);
        return abortGameButton.isDisplayed();
    }

    /**
     * Efetua clique seguro, recorrendo a JavaScript caso um banner intercetar a interação.
     *
     * @param element elemento Selenide a clicar
     */
    private void safeClick(SelenideElement element) {
        element.shouldBe(visible).scrollIntoView("{block: 'center'}");
        try {
            element.click();
        } catch (Throwable e) {
            executeJavaScript("arguments[0].click();", element);
        }
    }
}