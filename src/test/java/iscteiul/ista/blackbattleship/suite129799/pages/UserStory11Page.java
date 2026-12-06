package iscteiul.ista.blackbattleship.suite129799.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class (Selenide + Page Factory) para o cenário UserStoryTest11.
 * Encapsula a navegação pelas secções Friends, RANKA e History.
 */
public class UserStory11Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//a[contains(@href, '/friends') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'friends')]")
    private SelenideElement friendsLink;

    @FindBy(xpath = "//a[contains(@href, '/ranka') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'ranka')]")
    private SelenideElement rankaLink;

    @FindBy(xpath = "//a[contains(@href, '/history') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'history')]")
    private SelenideElement historyLink;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "app-guest-registration-dialog input[formcontrolname='username'], mat-dialog-container input.input-xl")
    private SelenideElement guestDialogInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit'], mat-dialog-container button[type='submit']")
    private SelenideElement guestDialogSubmit;

    @FindBy(css = "mat-dialog-container, .modal-content")
    private SelenideElement modalDialog;

    /**
     * Abre a página principal e garante sessão de convidado se o menu social estiver oculto.
     *
     * @return instância atual de UserStory11Page
     */
    public UserStory11Page openPage() {
        open(BASE_URL);
        sleep(1200);
        ensureGuestSessionIfNeeded();
        return this;
    }

    /**
     * Regressa à página inicial do jogo.
     */
    public void returnToHome() {
        open(BASE_URL);
        sleep(1000);
    }

    /**
     * Acede à secção Friends.
     */
    public void clickFriends() {
        safeClick(friendsLink);
        sleep(1200);
    }

    /**
     * Acede à secção RANKA.
     */
    public void clickRanka() {
        safeClick(rankaLink);
        sleep(1200);
    }

    /**
     * Acede à secção History.
     */
    public void clickHistory() {
        safeClick(historyLink);
        sleep(1200);
    }

    /**
     * Verifica se a secção solicitada abriu (mudança de URL ou janela modal).
     *
     * @return true se a secção abriu com sucesso
     */
    public boolean isSectionOpened() {
        boolean urlChanged = !url().equals(BASE_URL);
        boolean dialogOpen = modalDialog.exists() && modalDialog.isDisplayed();
        return urlChanged || dialogOpen;
    }

    /**
     * Regista um nickname de convidado numa sessão limpa caso os links sociais não estejam presentes.
     */
    private void ensureGuestSessionIfNeeded() {
        if (!friendsLink.exists()) {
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
            open(BASE_URL);
            sleep(1200);
        }
    }

    /**
     * Efetua clique resiliente, recorrendo a JavaScript caso o menu esteja colapsado ou intercetado.
     *
     * @param element elemento Selenide a clicar
     */
    private void safeClick(SelenideElement element) {
        element.should(exist);
        try {
            element.scrollIntoView("{block: 'center'}").shouldBe(visible).click();
        } catch (Throwable e) {
            executeJavaScript("arguments[0].click();", element);
        }
    }
}