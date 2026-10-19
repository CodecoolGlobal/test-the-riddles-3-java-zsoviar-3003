package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QuizzesPage {
    private static final String BASE_URL = "http://localhost:3000/quiz/all";
    private static final By COPY_BUTTON = By.xpath("//button[text()='Copy']");
    private static final By PLAY_BUTTON = By.xpath("//button[text()='Play']");
    private static final By ADD_QUIZ_BUTTON = By.xpath("//button[text()='Add Quiz']");
    private WebDriver driver;
    private WebDriverWait wait;

    public QuizzesPage (WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(){
        driver.get(BASE_URL);
    }

    public QuizFormPage addQuiz(){
        wait.until(ExpectedConditions.elementToBeClickable(ADD_QUIZ_BUTTON)).click();
        return new QuizFormPage(driver);
    }

}