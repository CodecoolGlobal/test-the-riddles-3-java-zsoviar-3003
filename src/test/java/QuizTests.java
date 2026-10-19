import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.annotation.RegEx;
import java.time.Duration;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;


public class QuizTests {
    private static WebDriver driver;
    private static WebDriverWait wait;
    private static Properties props;

    private final String myQuizzes = "http://localhost:3000/quiz/my";
    private final String allQuizzes = "http://localhost:3000/quiz/all";

    @BeforeAll
    public static void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        props = ConfigLoader.loadProperties();
        LoginHelper.logIn(props.getProperty("uname1"), props.getProperty("pass1"), driver, wait);

        driver.get("http://localhost:3000/quiz/my");
    }

    @AfterAll
    public static void exit(){
        driver.quit();
    }

    @AfterEach
    public void reset() {
        driver.get(myQuizzes);
    }

    //Answers sometimes get flipped.
    //TODO find out if app bug or test bug
    @Test
    public void createQuizTest() {
        String title = "Test quiz";
        String answer1 = "Answer1";
        String answer2 = "Answer2";
        String answer3 = "Answer3";
        String questionTitle = "Test question";

        createQuizWithAllFields(title, questionTitle, myQuizzes);

        WebElement editBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='" + title + "']/following-sibling::button[text()='Edit']")));
        editBtn.click();

        WebElement questionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[text()='" + questionTitle + "']")));

        questionElement.click();

        WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        WebElement answer1Element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(), '1.')]/following-sibling::input")));
        WebElement answer2Element = driver.findElement(
                By.xpath("//label[contains(text(), '2.')]/following-sibling::input"));
        WebElement answer3Element = driver.findElement(
                By.xpath("//label[contains(text(), '3.')]/following-sibling::input"));

        assertAll(
                () -> assertEquals(title, titleElement.getAttribute("value")),
                () -> assertEquals(answer1, answer1Element.getAttribute("value")),
                () -> assertEquals(answer2, answer2Element.getAttribute("value")),
                () -> assertEquals(answer3, answer3Element.getAttribute("value"))
        );
    }

    @Test
    public void editQuizTest(){
        String newTitle = "Edited title";
        String newQuestionTitle = "Edited question";
        String newAnswer = "Edited answer1";

        WebElement editBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Test quiz']/following-sibling::button[text()='Edit']")));
        editBtn.click();

        WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        titleElement.clear();
        titleElement.sendKeys(newTitle);

        WebElement questionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[text()='Test question']")));
        questionElement.click();

        WebElement questionTitleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(), 'Question')]/following-sibling::input")
        ));
        questionTitleElement.clear();
        questionTitleElement.sendKeys(newQuestionTitle);

        WebElement answer1Element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(), '1.')]/following-sibling::input")));
        answer1Element.clear();
        answer1Element.sendKeys(newAnswer);

        driver.findElement(By.xpath("//button[text()='Save']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[text()='Save quiz']"))).click();
        Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
        alert2.accept();

        driver.get(myQuizzes);

        editBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='" + newTitle + "']/following-sibling::button[text()='Edit']")));
        editBtn.click();

        questionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(., '"+ newQuestionTitle +"')]")));
        questionElement.click();

        titleElement = driver.findElement(By.id("name"));

        answer1Element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(), '1.')]/following-sibling::input")));

        questionTitleElement = driver.findElement(By.xpath(
                "//label[contains(text(), 'Question')]/following-sibling::input"));

        assertEquals(newTitle, titleElement.getAttribute("value"));
        assertEquals(newQuestionTitle, questionTitleElement.getAttribute("value"));
        assertEquals(newAnswer, answer1Element.getAttribute("value"));

        cleanUp(newTitle);
    }

    @Test
    public void otherUsersQuizzesVisibleTest(){
        String title = "Other account quiz";
        String answer1 = "Answer1";
        String answer2 = "Answer2";
        String questionTitle = "Test question";

        createQuizWithAllFields(title, questionTitle, allQuizzes);

        WebDriver driver2 = new ChromeDriver();
        WebDriverWait wait2 = new WebDriverWait(driver2, Duration.ofSeconds(3));

        LoginHelper.logIn(props.getProperty("uname2"), props.getProperty("pass2"), driver2, wait2);
        driver2.get("http://localhost:3000/quiz/all");

        WebElement quiz = wait2.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='"+ title +"']")));

        assertEquals(title, quiz.getText());

        cleanUp(title);
        driver2.quit();
    }

    @Test
    public void quizWithEmptyNameTest(){
        WebElement addQuizBtn = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//button[text()='Add Quiz']")));
        addQuizBtn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        driver.findElement(By.xpath("//button[text()='Save quiz']")).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/quizform")));
        });
    }

    @Test
    public void quizWithNoQuestionsTest(){
        WebElement addQuizBtn = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//button[text()='Add Quiz']")));
        addQuizBtn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")))
                .sendKeys("Quiz with no questions");
        driver.findElement(By.xpath("//button[text()='Save quiz']")).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/quizform")));
        });

        cleanUp("Quiz with no questions");
    }

    private void cleanUp(String title) {
        driver.get(myQuizzes);
        WebElement deleteBtn = wait.until((ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='" + title + "']/following-sibling::button[text()='Delete']"))));
        deleteBtn.click();
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    private void createQuizWithAllFields(String title, String questionTitle, String path){
        driver.get(path);

        WebElement addQuizBtn = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//button[text()='Add Quiz']")));

        addQuizBtn.click();

        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        name.sendKeys(title);

        driver.findElement(By.xpath("//button[text()='Add Question']")).click();

        WebElement questionTitleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("-1question")));
        questionTitleElement.sendKeys(questionTitle);

        driver.findElement(By.xpath("//button[text()='+ Add option']")).click();

        driver.findElement(By.id("answer-1")).sendKeys("Answer1");
        driver.findElement(By.id("answer-2")).sendKeys("Answer2");
        driver.findElement(By.id("answer-3")).sendKeys("Answer3");

        driver.findElement(By.id("checkbox-1")).click();

        driver.findElement(By.xpath("//button[text()='Save']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[text()='Save quiz']"))).click();
        Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
        alert2.accept();

        driver.get(myQuizzes);
    }
}
