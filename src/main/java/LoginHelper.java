import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginHelper {
    public static void logIn(String uname, String pass, WebDriver driver, WebDriverWait wait){
        driver.get("http://localhost:3000/login");

        WebElement unameFld = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        unameFld.sendKeys(uname);
        driver.findElement(By.id("password")).sendKeys(pass);

        driver.findElement(By.xpath("//button[text()='LOGIN']")).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }
}
