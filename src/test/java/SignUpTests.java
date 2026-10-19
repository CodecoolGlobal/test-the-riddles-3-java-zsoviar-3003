import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class SignUpTests {
    WebDriver driver = new ChromeDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

    @BeforeEach
    public void getPage() {
        driver.get("http://localhost:3000/register");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
    }
    @AfterEach
    public void cleanUp(){
        driver.quit();
    }

    private void signUp(String userName, String email, String password){
        driver.findElement(By.id("user-name")).sendKeys(userName);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.xpath("//button[text()='SIGN UP']")).click();
    }

    @Test
    public void signUpWithValidCredentialsTest(){
        signUp("test", "test@mail.com", "test12");
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    @Test
    public void signUpWithInvalidEmailTest(){
        signUp("test", "invalid", "test12");

        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.urlContains("/login"));
        });
    }

    @Test
    public void signUpWithoutUserNameTest(){
        signUp("", "test@mail.com", "test12");

        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.urlContains("/login"));
        });
    }

    @Test
    public void signUpWithoutEmailTest(){
        signUp("test", "", "test12");

        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.urlContains("/login"));
        });
    }

    @Test
    public void signUpWithoutPasswordTest(){
        signUp("test", "test@mail.com", "");

        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.urlContains("/login"));
        });
    }
}
