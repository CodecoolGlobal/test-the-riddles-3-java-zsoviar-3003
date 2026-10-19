import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTests {

    private static final Properties props = new Properties();
    private WebDriver driver;

    @BeforeAll
    static void loadConfig() throws IOException {
        try (InputStream in = LoginTests.class.getClassLoader().getResourceAsStream("config.properties")){
            props.load(in);
        }
    }

    @BeforeEach
    public void startChrome(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:3000/login");
    }

    @AfterEach
    public void off(){
        driver.quit();
    }

    @Test
    public void loginWithValidCredentials(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys(props.getProperty("username"));
        driver.findElement(By.id("password")).sendKeys(props.getProperty("password"));
        driver.findElement(By.xpath("//button[text()='LOGIN']")).click();

        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Logout']"))).isDisplayed());
    }

    static Stream<Arguments> invalidCredentials(){
        return props.stringPropertyNames().stream()
                .filter(key -> key.startsWith("invalid."))
                .sorted()
                .map(key->{
                    String[] parts = props.getProperty(key).split(",", -1);
                    return Arguments.of(parts[0].trim(), parts[1].trim());
                });
    }

    @ParameterizedTest
    @MethodSource("invalidCredentials")
    public void loginWithInvalidCredentials(String username, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[text()='LOGIN']")).click();

        assertTrue(driver.findElements(By.xpath("//span[text()='Logout']")).isEmpty());
        assertTrue(driver.getCurrentUrl().contains("/login"));

    }





















/*    @ParameterizedTest
    @CsvSource({
            "validusername, invalidpw",
            "jakucs10, valospw",
            "'',''",
            "jakucs2, notvalidpw",
            "1, validpw"
    })
    public void loginWithInvalidCredentials(String username, String password){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[text()='LOGIN']")).click();

        assertTrue(driver.findElements(By.xpath("//span[text()='Logout']")).isEmpty());
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }*/
}
