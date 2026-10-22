package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.editors.QuizEditor;

import java.time.Duration;

public class MyQuizzesPage extends QuizzesPage {
    private static final String BASE_URL = "http://localhost:3000/quiz/my";

    public MyQuizzesPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected String getUrl() {
        return BASE_URL;
    }

    public QuizEditor clickEdit(String title) {
        clickQuizButton(title, "Edit");
        return new QuizEditor(driver);
    }

    public void clickQuizButton(String title, String buttonText) {
        wait.until(ExpectedConditions.elementToBeClickable(quizButton(title, buttonText))).click();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.alertIsPresent())
                    .accept();
        } catch (TimeoutException ignored) {

        }
    }

    public boolean isQuizDeleted(String title) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//span[text()='" + title + "']")));
    }

    // lehet kelleni fog, ha nem, TÖRLÉS:
    public boolean quizExist(String title) {
        return !driver.findElements(
                By.xpath("//span[text()='" + title + "']")
        ).isEmpty();
    }
}