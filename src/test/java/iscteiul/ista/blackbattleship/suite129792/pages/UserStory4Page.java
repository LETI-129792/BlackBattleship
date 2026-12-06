package iscteiul.ista.blackbattleship.suite129792.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object (com Page Factory em Selenide) para a US-04:
 * consulta das regras e guias do jogo Battleship Online.
 */
public class UserStory4Page {

    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//span[contains(.,'Game guides')]")
    private SelenideElement gameGuidesLink;

    /**
     * Clica na opção "Game guides" e muda o foco para o novo separador aberto.
     */
    public void openGameGuidesAndSwitchWindow() {
        gameGuidesLink.shouldBe(visible).click();
        switchTo().window(1);
    }

    /**
     * Verifica que o novo separador carregou uma página de guias no domínio papergames.io
     * diferente da página principal do jogo.
     */
    public void verifyGameGuidesPageOpened() {
        webdriver().shouldHave(urlContaining("papergames.io"));
        webdriver().shouldNotHave(url(URL));
    }
}