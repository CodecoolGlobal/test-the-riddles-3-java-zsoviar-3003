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

public class Results {
    private final WebDriverWait wait;

    public Results(WebDriver driver){
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[normalize-space()='Results']")
    private WebElement resultsBtn;

    @FindBy(xpath = "//button[normalize-space()='Next']")
    private WebElement nextBtn;

    public Results clickResults(){
        wait.until(ExpectedConditions.elementToBeClickable(resultsBtn)).click();
        return this;
    }

    public Results nextQuestion(){
        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
        return this;
    }

    public int getScore(String playerName){
        String xpath = String.format(
                "//div[contains(@class, 'grid-cols-12') and .//div[normalize-space()='%s']]//div[last()]",
                playerName
        );
        WebElement scoreElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        return Integer.parseInt(scoreElement.getText());
    }

    public boolean isGameOver(){
        try {
            return wait.until(ExpectedConditions.urlContains("/result"));
        } catch (TimeoutException e) { return false; }
    }
}
