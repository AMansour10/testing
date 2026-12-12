package StepDefinition;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.RegisterPage;
import Utils.Config;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Browser setup/teardown.
 *
 * One Chrome browser is shared by the whole run: relaunching between
 * scenarios kept failing on the persistent profile lock, and a single
 * visible browser is steadier for the live demo. The persistent profile
 * (.chrome-profile) keeps the Cloudflare clearance cookie between runs.
 */
public class Hooks {

    public static WebDriver driver;
    private static boolean accountEnsured = false;

    @Before
    public void setUp(Scenario scenario) {
        if (driver == null) {
            driver = createChromeDriver();
            // Start clean (empty cart, logged out) but keep the Cloudflare
            // clearance cookie earned in this profile.
            new HomePage(driver).open("");
            List<String> toDelete = new ArrayList<>();
            for (Cookie cookie : driver.manage().getCookies()) {
                if (!cookie.getName().equals("cf_clearance")) {
                    toDelete.add(cookie.getName());
                }
            }
            for (String name : toDelete) {
                driver.manage().deleteCookieNamed(name);
            }
            driver.navigate().refresh();
        }
        // Only prepare the test account right before a scenario that needs
        // it, so the run visibly starts with the Register scenario itself.
        String name = scenario.getName().toLowerCase();
        if (name.contains("login with valid") || name.contains("reset password successfully")) {
            ensureAccount();
        }
    }

    private WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        // Profile lives in the user's home folder, NOT inside the project,
        // so replacing the project folder never loses the Cloudflare
        // clearance cookie.
        Path profileDir = Paths.get(System.getProperty("user.home"),
                ".nopcommerce-chrome-profile");
        try {
            Files.createDirectories(profileDir);
        } catch (Exception ignored) {
        }
        options.addArguments("--user-data-dir=" + profileDir.toAbsolutePath());
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches",
                java.util.Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        WebDriver drv = new ChromeDriver(options);
        drv.manage().window().maximize();
        return drv;
    }

    /**
     * The Login/Reset features use the test account from the feature
     * files. The public demo database is reset periodically, so if a reset
     * wiped the account, re-register it once before the scenarios run.
     */
    private void ensureAccount() {
        if (accountEnsured) {
            return;
        }
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        login.openLoginPage();
        login.enterCredentials(Config.ACCOUNT_EMAIL, Config.ACCOUNT_PASSWORD);
        login.clickLoginButton();
        if (home.isLoggedIn()) {
            home.logout();
            accountEnsured = true;
            return; // account already exists - nothing to do
        }
        RegisterPage register = new RegisterPage(driver);
        register.openRegisterPage();
        register.selectGenderMale();
        register.enterFirstAndLastName("Abdelrahman", "Mansour");
        register.enterDateOfBirth("1", "1", "1995");
        register.enterEmail(Config.ACCOUNT_EMAIL);
        register.enterAndConfirmPassword(Config.ACCOUNT_PASSWORD);
        register.clickRegisterButton();
        if (!register.resultText().contains("Your registration completed")) {
            throw new AssertionError("Could not prepare the demo account used by the feature files");
        }
        home.logout();
        accountEnsured = true;
    }

    /** Small pause after every step so the demo is easy to follow. */
    @AfterStep
    public void pauseBetweenSteps() throws InterruptedException {
        Thread.sleep(1200);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (driver == null) {
            return;
        }
        if (scenario.isFailed()) {
            try {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                Path target = Paths.get("screenshots", scenario.getName().replaceAll("[^a-zA-Z0-9]+", "_") + ".png");
                Files.createDirectories(target.getParent());
                Files.copy(screenshot.toPath(), target,
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception ignored) {
            }
        }
        // Scenarios share the browser, so leave it logged out for the next one.
        try {
            new HomePage(driver).logout();
        } catch (Exception ignored) {
        }
    }

    @AfterAll
    public static void tearDownAll() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
