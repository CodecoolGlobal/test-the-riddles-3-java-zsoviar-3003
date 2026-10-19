package pages.games;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Games {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public Games(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[text()='Join']")
    private WebElement joinBtn;

    public QuizQuestion joinGame(String name){
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//span[normalize-space()='" + name + "']/following-sibling::button[text()='Join']"
        ))).click();
        wait.until(ExpectedConditions.elementToBeClickable(joinBtn)).click();

        return new QuizQuestion(driver);
    }

    public boolean isGameVisible(String name){
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), name));
        } catch (TimeoutException e) { return false; }
    }
}
