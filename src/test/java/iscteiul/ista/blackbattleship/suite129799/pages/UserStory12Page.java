package iscteiul.ista.blackbattleship.suite129799.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class (Selenide + Page Factory) para o cenário UserStoryTest12.
 * Encapsula o acesso à secção Shop do Battleship Online.
 */
public class UserStory12Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//a[contains(@href, '/en/shop') or contains(normalize-space(.), 'Shop')]")
    private SelenideElement shopLink;

    /**
     * Abre a página principal do Battleship Online.
     *
     * @return instância atual de UserStory12Page
     */
    public UserStory12Page openPage() {
        open(BASE_URL);
        sleep(1000);
        return this;
    }

    /**
     * Clica na opção "Shop" do menu de navegação.
     */
    public void clickShop() {
        shopLink.shouldBe(visible).scrollIntoView("{block: 'center'}");
        try {
            shopLink.click();
        } catch (Throwable e) {
            executeJavaScript("arguments[0].click();", shopLink);
        }
        sleep(1200);
    }

    /**
     * Obtém o URL atual no browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return url();
    }
}