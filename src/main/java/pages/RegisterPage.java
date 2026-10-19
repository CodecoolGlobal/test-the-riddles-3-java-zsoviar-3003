package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class RegisterPage {
    private static final By USERNAME_FIELD = By.id("user-name");
    private static final By EMAIL_FIELD = By.id("email");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By SIGN_UP_BUTTON = By.xpath("//button[text()='SIGN UP']");
    private static final By LOG_IN_BUTTON = By.xpath("//button[text()='Log in']");

    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_FIELD))
                .sendKeys(username);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD))
                .sendKeys(email);
    }

    public void enterPassword(String password){
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD))
                .sendKeys(password);
    }

    public void clickSignUp() {
        wait.until(ExpectedConditions.elementToBeClickable(SIGN_UP_BUTTON))
                .click();
    }

    public void clickLogIn() {
        wait.until(ExpectedConditions.elementToBeClickable(LOG_IN_BUTTON))
                .click();
    }

    public boolean isLoaded() {
        try {
            return wait.until(ExpectedConditions.and(
                    ExpectedConditions.urlContains("/register"),
                    ExpectedConditions.visibilityOfElementLocated(SIGN_UP_BUTTON)
            ));
        } catch (TimeoutException e) {
            return false;
        }
    }
}