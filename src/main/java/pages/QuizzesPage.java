package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.editors.QuizForm;
import pages.games.Results;

import java.time.Duration;

public class QuizzesPage {
    private static final String BASE_URL = "http://localhost:3000/quiz/all";
    private static final By ADD_QUIZ_BUTTON = By.xpath("//button[text()='Add Quiz']");
    private static final By COPY_BUTTON = By.xpath("//button[text()='Copy']");
    private static final By PLAY_BUTTON = By.xpath("//button[text()='Play']");
    private static final By QUIZ_TITLE = By.id("name");
    //private static final By ADD_QUIZ_QUIESTION = By.xpath("//button[text()='Add Question']");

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

        By startButton = By.xpath("//button[normalize-space()='Start']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(startButton));
    }

    public Results startGame(){
//        By playerCounter = By.xpath("//div[contains(., 'players')]");
//
//        String initialValue = wait.until(ExpectedConditions.visibilityOfElementLocated(playerCounter)).getText();
//        wait.until(driver1 -> !driver1.findElement(playerCounter).getText().equals(initialValue));
        By startBtn = By.xpath("//button[normalize-space()='Start']");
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

    protected void clickQuizButton(String title, String buttonText) {
        wait.until(ExpectedConditions.elementToBeClickable(quizButton(title, buttonText))).click();
    }

    public QuizForm clickAddQuiz() {
        By addBtn = By.xpath("//button[normalize-space()='Add Quiz']");
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
        return new QuizForm(driver);
    }

    public void addQuizTitle(String title){
        wait.until(ExpectedConditions.visibilityOfElementLocated(QUIZ_TITLE)).sendKeys(title);
    }

    public void clickCopy(String title) {
        clickQuizButton(title, "Copy");
    }

    public void clickPlay(String title) {
        clickQuizButton(title, "Play");
    }

    public boolean hasQuiz(String title) {
        By titleSpan = By.xpath("//span[normalize-space()='" + title + "']");
        return !driver.findElements(titleSpan).isEmpty();
    }

    private static final By NO_QUIZZES_MSG = By.xpath("//*[normalize-space()='No quizzes found.']");

    public String getNoQuizzesMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(NO_QUIZZES_MSG)).getText();
    }

    public boolean isAddQuizButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ADD_QUIZ_BUTTON)).isDisplayed();
    }

    public int getQuizCount(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADD_QUIZ_BUTTON));
        return driver.findElements(PLAY_BUTTON).size();
    }

    public boolean waitForQuiz(String title) {
        By titleSpan = By.xpath("//span[normalize-space()='" + title + "']");
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(titleSpan)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }


}
