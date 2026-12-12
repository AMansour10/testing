package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    public By emailField()       { return By.id("Email"); }
    public By passwordField()    { return By.id("Password"); }
    public By loginButton()      { return By.cssSelector("button.login-button"); }
    public By forgotPasswordLink() { return By.linkText("Forgot password?"); }
    public By errorBox()         { return By.cssSelector(".message-error.validation-summary-errors"); }

    // Elements
    public WebElement emailElement()    { return find(emailField()); }
    public WebElement passwordElement() { return find(passwordField()); }
    public WebElement loginButtonElement() { return find(loginButton()); }
    public WebElement errorBoxElement() { return find(errorBox()); }

    // Actions
    public void openLoginPage() {
        open("/login");
    }

    public void enterEmail(String email) {
        typeText(emailField(), email);
    }

    public void enterPassword(String password) {
        typeText(passwordField(), password);
    }

    public void enterCredentials(String email, String password) {
        enterEmail(email);
        enterPassword(password);
    }

    public void clickLoginButton() {
        click(loginButton());
    }

    public void clickForgotPassword() {
        click(forgotPasswordLink());
    }

    public String errorMessage() {
        return textOf(errorBox());
    }
}
