package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    public By genderMale()     { return By.id("gender-male"); }
    public By genderFemale()   { return By.id("gender-female"); }
    public By firstNameField() { return By.id("FirstName"); }
    public By lastNameField()  { return By.id("LastName"); }
    public By dobDay()         { return By.name("DateOfBirthDay"); }
    public By dobMonth()       { return By.name("DateOfBirthMonth"); }
    public By dobYear()        { return By.name("DateOfBirthYear"); }
    public By emailField()     { return By.id("Email"); }
    public By companyField()   { return By.id("Company"); }
    public By passwordField()  { return By.id("Password"); }
    public By confirmPasswordField() { return By.id("ConfirmPassword"); }
    public By registerButton() { return By.id("register-button"); }
    public By resultMessage()  { return By.cssSelector(".result"); }
    public By continueButton() { return By.cssSelector("a.register-continue-button"); }

    // Elements
    public WebElement genderMaleElement() { return find(genderMale()); }
    public WebElement firstNameElement()  { return find(firstNameField()); }
    public WebElement lastNameElement()   { return find(lastNameField()); }
    public WebElement emailElement()      { return find(emailField()); }
    public WebElement registerButtonElement() { return find(registerButton()); }
    public WebElement resultElement()     { return find(resultMessage()); }
    public WebElement continueButtonElement() { return find(continueButton()); }

    // Actions
    public void openRegisterPage() {
        open("/register");
    }

    public void selectGenderMale() {
        click(genderMale());
    }

    public void enterFirstAndLastName(String firstName, String lastName) {
        typeText(firstNameField(), firstName);
        typeText(lastNameField(), lastName);
    }

    public void enterDateOfBirth(String day, String month, String year) {
        // The public demo may have date-of-birth fields disabled; fill them
        // only when they exist.
        if (!isVisible(dobDay(), 3)) {
            return;
        }
        new Select(findPresent(dobDay())).selectByValue(day);
        new Select(findPresent(dobMonth())).selectByValue(month);
        new Select(findPresent(dobYear())).selectByValue(year);
    }

    public void enterEmail(String email) {
        typeText(emailField(), email);
    }

    public void enterAndConfirmPassword(String password) {
        typeText(passwordField(), password);
        typeText(confirmPasswordField(), password);
    }

    public void clickRegisterButton() {
        click(registerButton());
    }

    public String resultText() {
        return textOf(resultMessage());
    }
}
