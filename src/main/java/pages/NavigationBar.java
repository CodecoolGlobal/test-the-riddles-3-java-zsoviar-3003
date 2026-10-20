package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class NavigationBar {
    private static final By HOME_LINK =
            By.xpath("//nav//a[normalize-space()='Reptile Riddles']");
    private static final By GAMES_LINK =
            By.xpath("//nav//a[.//span[normalize-space()='Games']]");
    private static final By QUIZZES_LINK = By.cssSelector("nav a[href='/quiz/all']");
    private static final By MY_QUIZZES_LINK = By.cssSelector("nav a[href='/quiz/my']");
    private static final By ACCOUNT_LINK =
            By.xpath("//nav//a[.//span[normalize-space()='Account']]");
    private static final By LOGOUT_BUTTON =
            By.xpath("//nav//button[.//span[normalize-space()='Logout']]");
    private static final By LOGIN_BUTTON =
            By.xpath("//nav//button[.//span[normalize-space()='Login']]");
    private static final By SIGN_UP_BUTTON =
            By.xpath("//nav//button[.//span[normalize-space()='Sign up']]");

    private final WebDriverWait wait;

    public NavigationBar(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLogoutVisible() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(LOGOUT_BUTTON)
            ).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(LOGOUT_BUTTON));
    }

    public boolean isLoginVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON)).isDisplayed();
    }
}