package pages.editors;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

public class QuizForm {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public QuizForm(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        PageFactory.initElements(driver, this);
        wait.until(ExpectedConditions.visibilityOf(quizNameFld));
    }

    @FindBy(id = "name")
    protected WebElement quizNameFld;

    @FindBy(xpath = "//label[normalize-space()='Question']/following-sibling::input")
    protected WebElement questionTitleFld;

    @FindBy(xpath = "//label[normalize-space()='Time limit (seconds)']/following-sibling::input")
    protected WebElement timeLimitFld;

    public void setQuizName(String name){
        clearAndType(quizNameFld, name);
    }

    public void clickAddQuestion(){
        By addBtn = By.xpath("//button[normalize-space()='Add Question']");
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();

        try {
            new WebDriverWait(driver, Duration.ofMillis(400)).until(ExpectedConditions.alertIsPresent()).dismiss();
        } catch (TimeoutException ignored) {}

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Question']/following-sibling::input")
        ));
    }

    public void saveQuiz(){
        String xpath = "//button[normalize-space()='Save quiz']";
        driver.findElement(By.xpath(xpath)).click();
        //előző:
        //wait.until(ExpectedConditions.alertIsPresent()).accept();

        //alert nem mindig jelenik meg
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.alertIsPresent())
                    .accept();
        } catch (TimeoutException ignored) {
            // Az alert nem jelent meg.
        }
    }

    public void deleteQuiz(){
        String xpath = "//button[normalize-space()='Delete quiz']";
        driver.findElement(By.xpath(xpath)).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void selectQuestion(String title){
        String xpath = "//button[contains(normalize-space(), '"+ title +"')]";
        driver.findElement(By.xpath(xpath)).click();
        wait.until(ExpectedConditions.visibilityOf(questionTitleFld));
    }

    public void selectQuestion(int number){
        String xpath = "//button[contains(normalize-space(), '"+ number +".')]";
        driver.findElement(By.xpath(xpath)).click();
        wait.until(ExpectedConditions.visibilityOf(questionTitleFld));
    }

    public String createTestQuiz(){
        String quizName = "Test quiz " + new Random().nextInt(10000);
        setQuizName(quizName);

        clickAddQuestion();
        setQuestionTitle("Test question");
        setAnswer(1, "Correct");
        setAnswer(2, "Incorrect");
        setCorrectOption(1);
        saveQuestion();

        clickAddQuestion();
        setQuestionTitle("Test question 2");
        setAnswer(3, "Incorrect");
        setAnswer(4, "Correct");
        setCorrectOption(4);
        saveQuestion();

        saveQuiz();
        return quizName;
    }

    public void setQuestionTitle(String title) {
        clearAndType(questionTitleFld, title);
    }

    public void setAnswer(int number, String content){
        String id = "answer-" + number;
        WebElement answerFld = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
        clearAndType(answerFld, content);
    }

    public void setTimeLimit(String seconds){
        clearAndType(timeLimitFld, seconds);
    }

    public void clickAddOption() {
        By addOptionBtn = By.xpath("//button[normalize-space()='+ Add option']");
        wait.until(ExpectedConditions.elementToBeClickable(addOptionBtn)).click();
    }

    public void setCorrectOption(int number){
        String xpath = "//input[@id='answer-"+ number +"']/ancestor::div//input[@type='checkbox']";
        driver.findElement(By.xpath(xpath)).click();
    }

    public void saveQuestion(){
        By saveBtn = By.xpath("//button[normalize-space()='Save']");
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        wait.until(ExpectedConditions.invisibilityOf(questionTitleFld));
    }

    public boolean quizExists(String quizName){
        By title = By.xpath("//span[normalize-space()='" + quizName + "']");
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='"+quizName+"']"))).isDisplayed();
        } catch (TimeoutException e){
            return false;
        }
    }

    public boolean isOpen() {
        return quizNameFld.isDisplayed();
    }

    private void clearAndType(WebElement element, String text){
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        element.sendKeys(text);
    }
}
