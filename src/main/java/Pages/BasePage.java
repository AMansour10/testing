package Pages;

import Utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base page: shared browser helpers built on explicit waits.
 * Every page class extends it and receives the driver by constructor
 * injection (Page Object Model, no @FindBy).
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.DEFAULT_TIMEOUT));
    }

    public void open(String path) {
        driver.get(Config.BASE_URL + path);
        waitOutCloudflare();
    }

    /**
     * demo.nopcommerce.com is behind Cloudflare. If its security check
     * appears, wait for it to clear before touching the page - solve the
     * checkbox by hand the first time; the persistent browser profile keeps
     * the clearance cookie, so later runs pass straight through.
     */
    protected void waitOutCloudflare() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(90)).until(d -> {
                if (d.getTitle() != null && d.getTitle().contains("Just a moment")) {
                    return false;
                }
                try {
                    String body = d.findElement(By.tagName("body")).getText();
                    return !body.contains("Performing security verification")
                            && !body.contains("Verifying you are human");
                } catch (Exception e) {
                    return false;
                }
            });
        } catch (TimeoutException ignored) {
            // The scenario's own waits will report the real failure.
        }
    }

    /** Wait until the element is visible, then return it. */
    public WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Wait until the element exists in the DOM (visibility not needed). */
    public WebElement findPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * nopCommerce shows a full-page ajax loading overlay after attribute
     * changes; clicks during it are intercepted. Wait for it to vanish.
     */
    protected void waitAjaxOverlay() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            By.cssSelector(".ajax-loading-block-window")));
        } catch (TimeoutException ignored) {
        }
    }

    public void click(By locator) {
        waitAjaxOverlay();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void typeText(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    public boolean isVisible(By locator) {
        return isVisible(locator, 5);
    }

    public boolean isVisible(By locator, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String textOf(By locator) {
        return find(locator).getText().trim();
    }

    /** Wait until the given text appears anywhere in the page body. */
    public boolean pageContainsText(String text) {
        return pageContainsText(text, Config.DEFAULT_TIMEOUT);
    }

    public boolean pageContainsText(String text, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds)).until(
                    d -> d.findElement(By.tagName("body")).getText().contains(text));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
