# nopCommerce BDD Tests (Java)

Automated tests for https://demo.nopcommerce.com built with **Java + Selenium WebDriver + TestNG + Cucumber (BDD)**, following the structure taught in the section:

- **Page Object Model** in `src/main/java/Pages` — one class per page, driver passed by constructor injection, one method per element returning `WebElement`, no `@FindBy`.
- **Feature files** in `src/main/Features` — Login, Register, Add to Shopping Cart, and Forget/Reset Password (bonus, complete and working).
- **Step definitions** in `src/main/java/StepDefinition` — `LoginSD`, `RegisterSD`, `AddToCartSD`, `ResetPasswordSD`, plus `Hooks` for browser setup/teardown.
- **Assertions** — every scenario ends with multiple `SoftAssert` checks (printed as First / Second / Third Assertion) and `assertAll()`.

## Requirements

- JDK 11+
- Maven
- Google Chrome

## How to run

From IntelliJ IDEA: open the project, let Maven download the dependencies, then either

- click the green run icon next to a Scenario in any `.feature` file, or
- run `Runner.TestRunner` to execute all 6 scenarios.

From the terminal:

```
mvn test
```

Reports are generated in `test-output/` (TestNG) and `target/cucumber-reports.html` (Cucumber). Screenshots of failed scenarios are saved in `screenshots/`.

## Notes

- One Chrome browser is shared by the whole run, using a persistent profile (`.firefox-profile`) so the Cloudflare security check on the demo site only has to be solved by hand once — click the checkbox if it appears on the first run, and close all other Chrome windows before running.
- The Login/Reset scenarios use the test account (`bodymansour50@gmail.com`). The public demo database is reset periodically, so `Hooks` re-registers that account automatically if a reset wiped it.
- The Register scenario generates a fresh, unique email on every run.
