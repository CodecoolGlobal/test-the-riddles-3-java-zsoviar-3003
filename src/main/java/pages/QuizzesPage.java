package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.editors.QuizEditor;
import pages.editors.QuizForm;

import java.time.Duration;

import static pages.MyQuizzesPage.quizButton;

public abstract class QuizzesPage {
    private static final By ADD_QUIZ_BUTTON = By.xpath("//button[text()='Add Quiz']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected QuizzesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected abstract String getUrl();

    protected static By quizButton(String title, String buttonText) {
        return By.xpath("//span[text()='" + title + "']/following-sibling::button[text()='" + buttonText + "']");
    }

    public void open() {
        driver.get(getUrl());
    }

    public QuizForm clickAddQuiz() {
        wait.until(ExpectedConditions.elementToBeClickable(ADD_QUIZ_BUTTON)).click();
        return new QuizForm(driver);
    }

    public QuizEditor clickEdit(String title) {
        wait.until(ExpectedConditions.elementToBeClickable(quizButton(title, "Edit"))).click();
        return new QuizEditor(driver);
    }
}