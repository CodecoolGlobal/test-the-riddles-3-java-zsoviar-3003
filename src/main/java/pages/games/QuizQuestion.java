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
    private final WebDriver driver;

    public QuizQuestion(WebDriver driver){
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        this.driver = driver;

        PageFactory.initElements(driver, this);
        wait.until(ExpectedConditions.elementToBeClickable(answerBtn));
    }

    @FindBy(tagName = "button")
    private WebElement answerBtn;

    public void clickAnswer(){ answerBtn.click(); }

    public void clickAnswer(String content){
        String xpath = "//button[normalize-space()='"+ content +"']";
        driver.findElement(By.xpath(xpath)).click();
    }
}
