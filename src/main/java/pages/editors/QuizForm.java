package pages.editors;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.QuizzesPage;

import java.time.Duration;
import java.util.Random;
import java.util.UUID;

public class QuizForm {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public QuizForm(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));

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
        quizNameFld.clear();
        quizNameFld.sendKeys(name);
    }

    public void clickAddQuestion(){
        String xpath = "//button[normalize-space()='Add Question']";
        driver.findElement(By.xpath(xpath)).click();
        wait.until(ExpectedConditions.visibilityOf(questionTitleFld));
    }

    public void saveQuiz(){
        By saveQuizBtn = By.xpath("//button[normalize-space()='Save quiz']");
        wait.until(ExpectedConditions.elementToBeClickable(saveQuizBtn)).click();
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

    public String createQuiz(){
        String quizName = "Test quiz " + new Random().nextInt(10000);
        setQuizName(quizName);

        clickAddQuestion();
        setQuestionTitle("Test question");
        setAnswer(1, "Correct");
        setAnswer(2, "Incorrect");

        clickAddOption();
        setQuestionTitle("Test question 2");
        setAnswer(1, "Incorrect");
        setAnswer(2, "Correct");
        return quizName;
    }

    //Question form
    public void setQuestionTitle(String title) {
        questionTitleFld.clear();
        questionTitleFld.sendKeys(title);
    }

    //!! answer ids increment through questions
    public void setAnswer(int number, String content){
        String id = "answer-" + number;
        WebElement answerFld = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));

        answerFld.clear();
        answerFld.sendKeys(content);
    }

    public void setTimeLimit(String seconds){
        timeLimitFld.clear();
        timeLimitFld.sendKeys(seconds);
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
        String xpath = "//button[normalize-space()='Save']";
        driver.findElement(By.xpath(xpath)).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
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


}
