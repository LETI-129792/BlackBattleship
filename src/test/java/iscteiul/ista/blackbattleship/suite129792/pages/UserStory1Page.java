package iscteiul.ista.blackbattleship.suite129792.pages;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object (com Page Factory em Selenide) para a US-01:
 * definição de nickname na página inicial do Battleship Online.
 */
public class UserStory1Page {

    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement optionButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    /**
     * Abre a opção ou janela de definição de nickname.
     */
    public void openNicknameDialog() {
        optionButton.shouldBe(visible).click();
    }

    /**
     * Escreve o nickname indicado no campo de identificação do jogador.
     *
     * @param nickname nome a introduzir no campo
     */
    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /**
     * Verifica que o campo de nickname contém o valor esperado.
     *
     * @param expectedNickname nickname esperado no campo
     */
    public void verifyNicknameValue(String expectedNickname) {
        nicknameInput.shouldHave(value(expectedNickname));
    }

    /**
     * Clica no botão Continue para confirmar o nickname.
     */
    public void confirmNickname() {
        continueButton.shouldBe(visible).click();
    }

    /**
     * Verifica que o diálogo de nickname fechou (o campo desapareceu).
     */
    public void verifyDialogClosed() {
        nicknameInput.should(disappear);
    }
}