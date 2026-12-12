package StepDefinition;

import Pages.LoginPage;
import Pages.PasswordRecoveryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

/**
 * Step definitions for Features/reset_password.feature - wording matches
 * the Reset.txt exactly.
 * (The shared Background step 'user navigate to login page' is in LoginSD.)
 */
public class ResetPasswordSD {

    private LoginPage login() { return new LoginPage(Hooks.driver); }
    private PasswordRecoveryPage recovery() { return new PasswordRecoveryPage(Hooks.driver); }

    @When("user click on forgetPassword")
    public void user_click_on_forget_password() {
        login().clickForgotPassword();
    }

    @Then("user navigate to forgetPage and enter his email {string}")
    public void user_navigate_to_forget_page_and_enter_his_email(String email) {
        // Assertion: clicking "Forgot password?" really opened the recovery page.
        System.out.println("First Assertion");
        SoftAssert soft = new SoftAssert();
        soft.assertTrue(recovery().currentUrl().contains("/passwordrecovery"),
                "Not on the password recovery page: " + recovery().currentUrl());
        soft.assertAll();

        recovery().enterEmail(email);
    }

    @And("user click on Recovery Button")
    public void user_click_on_recovery_button() {
        recovery().clickRecoverButton();
    }

    @And("password will be reset")
    public void password_will_be_reset() {
        SoftAssert soft = new SoftAssert();

        // Assertion: nopCommerce confirms that the reset email was sent.
        System.out.println("Second Assertion");
        soft.assertTrue(recovery().pageContainsText(
                        "Email with instructions has been sent to you."),
                "The reset confirmation message was not displayed");

        soft.assertAll();
    }

    @And("password will not be reset")
    public void password_will_not_be_reset() {
        SoftAssert soft = new SoftAssert();

        // First assertion: nopCommerce reports that the email does not exist.
        System.out.println("Second Assertion");
        soft.assertTrue(recovery().pageContainsText("Email not found."),
                "The 'Email not found.' message was not displayed");

        // Second assertion: no success confirmation was shown for this email.
        System.out.println("Third Assertion");
        soft.assertFalse(recovery().pageContainsText(
                        "Email with instructions has been sent to you.", 2),
                "A success message was shown for an unregistered email");

        soft.assertAll();
    }
}
