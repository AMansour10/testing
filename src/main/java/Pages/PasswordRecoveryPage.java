package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PasswordRecoveryPage extends BasePage {

    public PasswordRecoveryPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    public By emailField()    { return By.id("Email"); }
    public By recoverButton() { return By.cssSelector("button.password-recovery-button"); }
    public By resultMessage() { return By.cssSelector(".result"); }

    // Elements
    public WebElement emailElement()    { return find(emailField()); }
    public WebElement recoverButtonElement() { return find(recoverButton()); }
    public WebElement resultElement()   { return find(resultMessage()); }

    // Actions
    public void enterEmail(String email) {
        typeText(emailField(), email);
    }

    public void clickRecoverButton() {
        click(recoverButton());
    }

    public String resultText() {
        return textOf(resultMessage());
    }
}
