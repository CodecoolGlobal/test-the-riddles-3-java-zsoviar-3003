import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BaseTest {
    protected WebDriver driver;
    private final List<WebDriver> drivers = new ArrayList<>();
    protected WebDriver otherDriver;

    protected WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
        ));

        WebDriver newDriver = new ChromeDriver(options);
        newDriver.manage().window().maximize();
        drivers.add(newDriver);
        return newDriver;
    }

    @BeforeEach
    void setUpBrowser() {
        driver = createDriver();
    }

    @AfterEach
    void closeBrowsers() {
        for (WebDriver browser : drivers) {
            browser.quit();
        }
        drivers.clear();
    }

    protected void createSecondDriver() {
        otherDriver = createDriver();
    }
}