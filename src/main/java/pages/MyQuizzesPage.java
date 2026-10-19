package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyQuizzesPage {
    private static final String BASE_URL = "http://localhost:3000/quiz/my";
    private static final By ADD_QUIZ_BUTTON = By.xpath("//button[text()='Add Quiz']");
    private static final By EDIT_BUTTONS = By.xpath("//button[text()='Edit']");
    private final WebDriver driver;
    private WebDriverWait wait;

    public MyQuizzesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private static By quizButton(String title, String buttonText){
        return By.xpath("//span[text()='" + title + "']/following-sibling::button[text()='" + buttonText + "']");
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public QuizFormPage clickAddQuiz() {
        wait.until(ExpectedConditions.elementToBeClickable(ADD_QUIZ_BUTTON)).click();
        return new QuizFormPage(driver);
    }

    public QuizFormPage clickEdit(String title) {
        wait.until(ExpectedConditions.elementToBeClickable(quizButton(title, "Edit"))).click();
        return new QuizFormPage(driver);
    }

    public void deleteQuiz(String title) {
        wait.until(ExpectedConditions.elementToBeClickable(quizButton(title, "Delete"))).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }


}
