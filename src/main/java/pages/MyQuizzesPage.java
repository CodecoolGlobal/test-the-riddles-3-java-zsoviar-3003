package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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
}
