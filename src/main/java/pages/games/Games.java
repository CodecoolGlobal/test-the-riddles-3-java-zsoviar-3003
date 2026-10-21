package pages.games;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Games {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public Games(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    }

    public Games open(){
        driver.get("http://localhost:3000/gamelist");
        return this;
    }

    public QuizQuestion joinGame(String name){
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//span[text()='" + name + "']/following-sibling::button[text()='Join']"
        ))).click();

        wait.until(ExpectedConditions.urlContains("/game/quiz/"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Join']"))).click();

        return new QuizQuestion(driver);
    }

    public boolean isGameVisible(String name){
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), name));
        } catch (TimeoutException e) { return false; }
    }


}
