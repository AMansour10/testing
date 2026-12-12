package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Header elements shared by every page of the store. */
public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Locators
    public By loginLink()        { return By.cssSelector("a.ico-login"); }
    public By logoutLink()       { return By.cssSelector("a.ico-logout"); }
    public By registerLink()     { return By.cssSelector("a.ico-register"); }
    public By myAccountLink()    { return By.cssSelector("a.ico-account"); }
    public By cartLink()         { return By.cssSelector("a.ico-cart"); }
    public By cartQty()          { return By.cssSelector("span.cart-qty"); }

    // Elements (one method per element, returning WebElement)
    public WebElement loginLinkElement()     { return find(loginLink()); }
    public WebElement logoutLinkElement()    { return find(logoutLink()); }
    public WebElement myAccountLinkElement() { return find(myAccountLink()); }
    public WebElement cartQtyElement()       { return find(cartQty()); }

    // Actions
    public void goToLogin() {
        open("");
        click(loginLink());
    }

    public void goToRegister() {
        open("");
        click(registerLink());
    }

    public boolean isLoggedIn() {
        return isVisible(logoutLink());
    }

    public void logout() {
        if (isLoggedIn()) {
            click(logoutLink());
        }
    }

    public String cartQuantityText() {
        return textOf(cartQty());
    }
}
