package StepDefinition;

import Pages.HomePage;
import Pages.RegisterPage;
import Utils.Config;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

/**
 * Step definitions for Features/register().feature - wording matches the
 * Register.txt exactly.
 */
public class RegisterSD {

    private HomePage home()         { return new HomePage(Hooks.driver); }
    private RegisterPage register() { return new RegisterPage(Hooks.driver); }

    @Given("User go to register page")
    public void user_go_to_register_page() {
        register().openRegisterPage();
    }

    @When("User select the type of gender")
    public void user_select_the_type_of_gender() {
        register().selectGenderMale();
    }

    @And("User enter the first and last name")
    public void user_enter_the_first_and_last_name() {
        register().enterFirstAndLastName(Config.REGISTER_FIRST_NAME, Config.REGISTER_LAST_NAME);
    }

    @And("User enter the date of birth")
    public void user_enter_the_date_of_birth() {
        register().enterDateOfBirth(
                Config.REGISTER_DOB_DAY, Config.REGISTER_DOB_MONTH, Config.REGISTER_DOB_YEAR);
    }

    @And("User enter the email")
    public void user_enter_the_email() {
        // His own Gmail with a +tag so it is unique every run and
        // registration never collides with an existing account.
        String uniqueEmail = "bodymansour50+" + (System.currentTimeMillis() / 1000) + "@gmail.com";
        register().enterEmail(uniqueEmail);
    }

    @And("User enter and confirm the password")
    public void user_enter_and_confirm_the_password() {
        register().enterAndConfirmPassword(Config.REGISTER_PASSWORD);
    }

    @And("User click on register button")
    public void user_click_on_register_button() {
        register().clickRegisterButton();
    }

    @Then("success message is displayed")
    public void success_message_is_displayed() {
        SoftAssert soft = new SoftAssert();

        // First assertion: the exact success message of nopCommerce is displayed.
        System.out.println("First Assertion");
        soft.assertEquals(register().resultText(), "Your registration completed",
                "Unexpected result message");

        // Second assertion: a newly registered user is logged in automatically.
        System.out.println("Second Assertion");
        soft.assertTrue(home().isLoggedIn(), "User is not logged in after registration");

        // Third assertion: the Continue button of the success page is available.
        System.out.println("Third Assertion");
        soft.assertTrue(register().isVisible(register().continueButton()),
                "Continue button is missing");

        soft.assertAll();
    }
}
