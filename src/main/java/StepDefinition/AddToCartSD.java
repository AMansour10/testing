package StepDefinition;

import Pages.BuildYourOwnComputerPage;
import Pages.CartPage;
import Pages.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

/**
 * Step definitions for Features/add_to_cart().feature - wording matches the
 * AddToShoppingCart.txt. The product used is 'Build your own
 * computer', the demo product that has features (attributes) to choose.
 */
public class AddToCartSD {

    private HomePage home() { return new HomePage(Hooks.driver); }
    private BuildYourOwnComputerPage product() { return new BuildYourOwnComputerPage(Hooks.driver); }
    private CartPage cart() { return new CartPage(Hooks.driver); }

    private String expectedPrice;

    @When("user click on the add to cart button")
    public void user_click_on_the_add_to_cart_button() {
        product().openProductPage();
        product().clickAddToCart();
        // The required features are not chosen yet, so nopCommerce refuses
        // and asks for them - the next step chooses them.
    }

    @And("choose the specified features of the product")
    public void choose_the_specified_features_of_the_product() {
        product().chooseFeatures();
        // Keep the chosen configuration's price for the final assertions.
        expectedPrice = product().displayedPrice();
    }

    @And("confirm adding to shopping cart")
    public void confirm_adding_to_shopping_cart() {
        product().clickAddToCart();
    }

    @Then("The product added successfully to shopping cart")
    public void the_product_added_successfully_to_shopping_cart() {
        SoftAssert soft = new SoftAssert();

        // First assertion: the green success bar notification is displayed.
        System.out.println("First Assertion");
        String notification = product().successNotificationText();
        soft.assertTrue(notification.contains("The product has been added to your"),
                "Unexpected notification: " + notification);
        soft.assertTrue(notification.contains("shopping cart"),
                "Notification does not mention the shopping cart: " + notification);

        // Second assertion: the header cart counter becomes (1).
        System.out.println("Second Assertion");
        soft.assertEquals(home().cartQuantityText(), "(1)",
                "Cart quantity is not (1)");

        // Third assertion: the product is really inside the shopping cart page.
        System.out.println("Third Assertion");
        cart().openCartPage();
        soft.assertTrue(cart().productNameTexts().contains("Build your own computer"),
                "Cart contains: " + cart().productNameTexts());

        // Fourth assertion: quantity in the cart is 1.
        System.out.println("Fourth Assertion");
        soft.assertEquals(cart().firstProductQuantity(), "1",
                "Cart quantity is not 1");

        // Fifth assertion: the cart subtotal equals the price shown on the product page.
        System.out.println("Fifth Assertion");
        String expected = expectedPrice.replace("$", "").replace(",", "").trim();
        String actual = cart().subtotal().replace("$", "").replace(",", "").trim();
        soft.assertEquals(actual, expected,
                "Subtotal " + actual + " != product price " + expected);

        soft.assertAll();
    }
}
