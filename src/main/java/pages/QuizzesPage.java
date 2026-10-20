package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QuizzesPage {
    private static final String BASE_URL = "http://localhost:3000/quiz/all";
    private static final By ADD_QUIZ_BUTTON = By.xpath("//button[text()='Add Quiz']");
    private static final By COPY_BUTTON = By.xpath("//button[text()='Copy']");
    private static final By PLAY_BUTTON = By.xpath("//button[text()='Play']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public QuizzesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected String getUrl() {
        return BASE_URL;
    }

    protected static By quizButton(String title, String buttonText) {
        return By.xpath("//span[text()='" + title + "']/following-sibling::button[text()='" + buttonText + "']");
    }

    public void open() {
        driver.get(getUrl());
    }
}