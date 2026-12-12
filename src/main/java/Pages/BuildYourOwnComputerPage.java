package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * The 'Build your own computer' product - the classic nopCommerce demo
 * product that has required attributes (features) to choose before adding.
 */
public class BuildYourOwnComputerPage extends BasePage {

    public BuildYourOwnComputerPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    public By productName()    { return By.cssSelector(".product-name h1"); }
    public By processorDropdown() { return By.id("product_attribute_1"); }
    public By ramDropdown()    { return By.id("product_attribute_2"); }
    public By hdd320Radio()    { return By.id("product_attribute_3_6"); }
    public By osVistaHomeRadio() { return By.id("product_attribute_4_8"); }
    public By softwareOfficeCheckbox() { return By.id("product_attribute_5_10"); }
    public By priceLabel()     { return By.cssSelector(".product-price span"); }
    public By addToCartButton() { return By.id("add-to-cart-button-1"); }
    public By barNotification() { return By.cssSelector("#bar-notification .success"); }
    public By barNotificationClose() { return By.cssSelector("#bar-notification .close"); }

    // Elements
    public WebElement productNameElement() { return find(productName()); }
    public WebElement priceElement()       { return find(priceLabel()); }
    public WebElement addToCartButtonElement() { return find(addToCartButton()); }
    public WebElement barNotificationElement() { return find(barNotification()); }

    // Actions
    public void openProductPage() {
        open("/build-your-own-computer");
    }

    public String productNameText() {
        return textOf(productName());
    }

    public void clickAddToCart() {
        click(addToCartButton());
    }

    /**
     * Select the first dropdown option whose label contains the text
     * (ignoring spaces/case) - demo labels carry price suffixes that
     * change, e.g. '4GB [+$20.00]', so exact-text matching breaks.
     */
    private void selectContaining(By locator, String text) {
        Select select = new Select(find(locator));
        String wanted = text.replace(" ", "").toLowerCase();
        for (WebElement option : select.getOptions()) {
            if (option.getText().replace(" ", "").toLowerCase().contains(wanted)) {
                select.selectByVisibleText(option.getText());
                return;
            }
        }
        throw new AssertionError("No option containing '" + text + "'");
    }

    /** Choose the specified features (attributes) of the product. */
    public void chooseFeatures() {
        selectContaining(processorDropdown(), "2.2 GHz");
        selectContaining(ramDropdown(), "4GB");
        click(hdd320Radio());
        click(osVistaHomeRadio());
        click(softwareOfficeCheckbox());
    }

    public String displayedPrice() {
        // The price recalculates via ajax after each attribute change and
        // can lag behind the overlay; poll until the value stops moving.
        waitAjaxOverlay();
        String previous = null;
        for (int i = 0; i < 20; i++) {
            String current = textOf(priceLabel());
            if (current.equals(previous)) {
                return current;
            }
            previous = current;
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return previous;
    }

    public String successNotificationText() {
        return textOf(barNotification());
    }

    public void closeNotification() {
        if (isVisible(barNotificationClose(), 3)) {
            click(barNotificationClose());
        }
    }
}
