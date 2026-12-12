package StepDefinition;

import Pages.HomePage;
import Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

/**
 * Step definitions for Features/login().feature - wording matches the
 * LoginFeature.txt exactly.
 * (The Background step is shared with the Reset feature.)
 */
public class LoginSD {

    // Page objects are created inside each step because the shared browser
    // is only opened by the @Before hook.
    private HomePage home()   { return new HomePage(Hooks.driver); }
    private LoginPage login() { return new LoginPage(Hooks.driver); }

    @Given("user navigate to login page")
    public void user_navigate_to_login_page() {
        login().openLoginPage();
    }

    @When("user enter {string} and {string}")
    public void user_enter_email_and_password(String email, String password) {
        login().enterCredentials(email, password);
    }

    @And("User click on login button")
    public void user_click_on_login_button() {
        login().clickLoginButton();
    }

    @Then("User could login successfully and navigate to home page")
    public void user_could_login_successfully() {
        SoftAssert soft = new SoftAssert();

        // First assertion: the "Log out" link appears only for a logged-in user.
        System.out.println("First Assertion");
        soft.assertTrue(home().isLoggedIn(), "Log out link is not visible - login did not succeed");

        // Second assertion: the "My account" link appears with the user's session.
        System.out.println("Second Assertion");
        soft.assertTrue(home().isVisible(home().myAccountLink()), "My account link is not visible");

        // Third assertion: the browser left the login page (home page after login).
        System.out.println("Third Assertion");
        soft.assertFalse(login().currentUrl().contains("/login"),
                "Still on the login page after login");

        soft.assertAll();
    }

    @Then("User couldn't login successfully")
    public void user_could_not_login_successfully() {
        SoftAssert soft = new SoftAssert();
        String errorText = login().errorMessage();

        // First assertion: the error summary is displayed.
        System.out.println("First Assertion");
        soft.assertTrue(errorText.contains("Login was unsuccessful"),
                "Unexpected error text: " + errorText);

        // Second assertion: nopCommerce explains that no account matches.
        System.out.println("Second Assertion");
        soft.assertTrue(errorText.contains("No customer account found"),
                "Expected 'No customer account found' in: " + errorText);

        // Third assertion: the user is NOT logged in (Log in link still visible).
        System.out.println("Third Assertion");
        soft.assertTrue(home().isVisible(home().loginLink()), "Log in link missing - user state is wrong");
        soft.assertFalse(home().isLoggedIn(), "User appears logged in with invalid data");

        soft.assertAll();
    }
}
