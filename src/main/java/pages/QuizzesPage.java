package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.games.Results;

import java.time.Duration;

public class QuizzesPage {
    private static final String BASE_URL = "http://localhost:3000/quiz/all";
    private static final By ADD_QUIZ_BUTTON = By.xpath("//button[text()='Add Quiz']");
    private static final By COPY_BUTTON = By.xpath("//button[text()='Copy']");
    private static final By PLAY_BUTTON = By.xpath("//button[text()='Play']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public QuizzesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected String getUrl() {
        return BASE_URL;
    }

    protected static By quizButton(String title, String buttonText) {
        return By.xpath("//span[text()='" + title + "']/following-sibling::button[text()='" + buttonText + "']");
    }

    public void createLobby(String title){
        wait.until(ExpectedConditions.elementToBeClickable(quizButton(title, "Play"))).click();

        By createLobbyBtn = By.xpath("//button[normalize-space()='Create game lobby']");
        wait.until(ExpectedConditions.elementToBeClickable(createLobbyBtn)).click();
    }

    public Results startGame(){
        By playerCounter = By.xpath("//div[contains(text(), 'players')]");

        String initialValue = wait.until(ExpectedConditions.visibilityOfElementLocated(playerCounter)).getText();
        wait.until(driver1 -> !driver1.findElement(playerCounter).getText().equals(initialValue));

        By startBtn = By.xpath("//button[nomralize-space()='Start'");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(startBtn)).click();
            return new Results(driver);
        }
        catch (TimeoutException e) {
            throw new IllegalStateException("Not on start page");
        }
    }

    public void open() {
        driver.get(getUrl());
    }
}