package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Runs all feature files in src/main/Features.
 * You can also run a single feature from IntelliJ by clicking the green
 * run icon next to the Scenario in the .feature file.
 */
@CucumberOptions(
        // Scenarios run in this order: Register, Login, Add to Cart, Reset Password.
        features = {
                "src/main/Features/01_register.feature",
                "src/main/Features/02_login.feature",
                "src/main/Features/03_add_to_cart.feature",
                "src/main/Features/04_reset_password.feature"
        },
        glue = {"StepDefinition"},
        plugin = {"pretty", "html:target/cucumber-reports.html"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
