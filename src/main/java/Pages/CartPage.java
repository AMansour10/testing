package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    public By productNames() { return By.cssSelector(".cart .product .product-name"); }
    public By qtyInputs()    { return By.cssSelector(".cart .qty-input"); }
    public By subtotalValue() { return By.cssSelector(".cart-total .order-subtotal .value-summary"); }

    // Elements
    public List<WebElement> productNameElements() {
        return driver.findElements(productNames());
    }

    public WebElement firstQtyElement() {
        return find(qtyInputs());
    }

    public WebElement subtotalElement() {
        return find(subtotalValue());
    }

    // Actions
    public void openCartPage() {
        open("/cart");
    }

    public List<String> productNameTexts() {
        List<String> names = new ArrayList<>();
        for (WebElement element : productNameElements()) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public String firstProductQuantity() {
        return firstQtyElement().getAttribute("value");
    }

    public String subtotal() {
        return textOf(subtotalValue());
    }
}
