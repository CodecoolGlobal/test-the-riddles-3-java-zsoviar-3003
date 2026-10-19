package pages.games;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QuizQuestion {
    private final WebDriverWait wait;

    public QuizQuestion(WebDriver driver){
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        PageFactory.initElements(driver, this);
    }

    @FindBy(tagName = "button")
    private WebElement answerBtn;

    public void clickAnswer(){
        wait.until(ExpectedConditions.elementToBeClickable(answerBtn)).click();
    }

    public void clickAnswer(String content){
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//button[normalize-space()='"+ content +"']"
        ))).click();
    }
}
