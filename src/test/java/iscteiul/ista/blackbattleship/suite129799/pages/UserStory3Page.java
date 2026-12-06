package iscteiul.ista.blackbattleship.suite129799.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class (Selenide + Page Factory) para o cenário UserStoryTest3.
 * Encapsula os elementos e ações para criar torneio ou jogar com um amigo.
 */
public class UserStory3Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//*[self::a or self::button][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create tournament')]")
    private SelenideElement createTournamentLink;

    @FindBy(xpath = "//*[self::a or self::button][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'play with a friend')]")
    private SelenideElement playWithFriendLink;

    @FindBy(css = "mat-dialog-container, .modal-content")
    private SelenideElement modalDialog;

    /**
     * Abre a página principal do Battleship Online.
     *
     * @return instância atual de UserStory3Page
     */
    public UserStory3Page openPage() {
        open(BASE_URL);
        sleep(1000);
        return this;
    }

    /**
     * Clica na opção "Create tournament".
     */
    public void clickCreateTournament() {
        safeClick(createTournamentLink);
        sleep(1200);
    }

    /**
     * Regressa à página inicial do jogo.
     */
    public void returnToHome() {
        open(BASE_URL);
        sleep(1000);
    }

    /**
     * Clica na opção "Play with a friend".
     */
    public void clickPlayWithFriend() {
        safeClick(playWithFriendLink);
        sleep(1200);
    }

    /**
     * Verifica se a interface respondeu com abertura de modal ou mudança de URL.
     *
     * @return true se a ação produziu resposta visível
     */
    public boolean isActionResponseVisible() {
        boolean urlChanged = !url().equals(BASE_URL);
        boolean dialogOpen = modalDialog.exists() && modalDialog.isDisplayed();
        return urlChanged || dialogOpen;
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