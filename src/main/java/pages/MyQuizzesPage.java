package pages;

import org.openqa.selenium.WebDriver;
import pages.editors.QuizEditor;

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
}