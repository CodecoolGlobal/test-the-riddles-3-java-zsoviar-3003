package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.TimeoutException;

public class LoginPage {
    private static final By USERNAME_FIELD = By.id("user-name");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BUTTON = By.xpath("//button[text()='LOGIN']");
    private static final String URL = "http://localhost:3000/login";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(URL);
    }

    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();

        try {
            new WebDriverWait(driver, Duration.ofMillis(400)).until(
                    ExpectedConditions.not(ExpectedConditions.urlContains("/login"))
            );
        } catch (TimeoutException ignored) {}
    }

    public void loginAndWait(String username, String password) {
        loginAs(username, password);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_FIELD))
                .sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD))
                .sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON))
                .click();
    }

    public boolean isLoaded() {
        try {
            return wait.until(ExpectedConditions.and(
                    ExpectedConditions.urlContains("/login"),
                    ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON)
            ));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
