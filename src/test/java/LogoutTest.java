import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LogoutTest {
    private static WebDriver driver;

    @BeforeEach
    public void open(){
        driver = new ChromeDriver();
        driver.get("http://localhost:3000/login");
    }

    @AfterAll
    public static void close(){
        driver.quit();
    }


    @Test
    public void logoutFromValidUserAccount(){
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("jakucs");
        driverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys("Ripazha4");
        driver.findElement(By.xpath("//button[text()='LOGIN']")).click();

        driverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Logout']"))).click();

        assertTrue(driverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='LOGIN']"))).isDisplayed());
        assertTrue(driver.getCurrentUrl().contains("http://localhost:3000/login"));
    }
}
