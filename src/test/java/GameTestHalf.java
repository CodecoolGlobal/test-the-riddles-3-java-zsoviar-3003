import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Properties;
import java.util.Random;

public class GameTestHalf {
    private static WebDriver qmDriver;
    private static WebDriverWait qmWait;

    private static WebDriver playerDriver;
    private static WebDriverWait playerWait;

    private static int quizId;

    @BeforeAll
    public static void setUp(){
        qmDriver = new ChromeDriver();
        qmWait = new WebDriverWait(qmDriver, Duration.ofSeconds(2));

        playerDriver = new ChromeDriver();
        playerWait = new WebDriverWait(playerDriver, Duration.ofSeconds(2));

        Properties props = ConfigLoader.loadProperties();
        LoginHelper.logIn(props.getProperty("uname1"), props.getProperty("pass1"), qmDriver, qmWait);
        LoginHelper.logIn(props.getProperty("uname2"), props.getProperty("pass2"), playerDriver, playerWait);

        //Quiz creation
        qmDriver.get("http://localhost:3000/quiz/all");

        Random r = new Random();
        quizId = r.nextInt(10000);

        WebElement addQuizBtn = qmWait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//button[text()='Add Quiz']")));

        addQuizBtn.click();

        WebElement name = qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        name.sendKeys("Test quiz " + quizId);

        WebElement addQuestionBtn = qmDriver.findElement(By.xpath("//button[text()='Add Question']"));
        addQuestionBtn.click();

        WebElement questionTitleElement = qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("-1question")));
        questionTitleElement.sendKeys("Test question 1");

        qmDriver.findElement(By.id("answer-1")).sendKeys("Answer 1");
        qmDriver.findElement(By.id("answer-2")).sendKeys("Answer 2");
        qmDriver.findElement(By.id("checkbox-1")).click();

        qmDriver.findElement(By.xpath("//button[text()='Save']")).click();
        qmWait.until(ExpectedConditions.alertIsPresent()).accept();

        //Alert sometimes shows up sometimes doesn't
        try {
            qmWait.until(ExpectedConditions.alertIsPresent()).accept();
        } catch (TimeoutException ignored){}

        addQuestionBtn.click();
        questionTitleElement = qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("-1question")));

        questionTitleElement.sendKeys("Test question 2");

        qmDriver.findElement(By.id("answer-3")).sendKeys("Answer 3");
        qmDriver.findElement(By.id("answer-4")).sendKeys("Answer 4");
        qmDriver.findElement(By.id("checkbox-3")).click();

        qmDriver.findElement(By.xpath("//button[text()='Save']")).click();
        qmWait.until(ExpectedConditions.alertIsPresent()).accept();

        qmWait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[text()='Save quiz']"))).click();
        qmWait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    @AfterAll
    public static void cleanUp(){
        qmDriver.get("http://localhost:3000/quiz/my");
        WebElement deleteBtn = qmWait.until((ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Test quiz " + quizId + "']/following-sibling::button[text()='Delete']"))));
        deleteBtn.click();
        Alert alert = qmDriver.switchTo().alert();
        alert.accept();

        qmDriver.quit();
        playerDriver.quit();
    }

    @Test
    public void gameTest(){
        startQuiz();

        playerDriver.findElement(By.xpath("//button[p[text()='Answer 1']]")).click();
        qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//button[text()='Results']"))).click();
        qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//button[text()='Next']"))).click();

        playerWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//button[p[text()='Answer 3']]"))).click();
        qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//button[text()='Results']"))).click();
        qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//button[text()='Next']"))).click();

        qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//div[text()='Congratulations!']"
        )));
        playerWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//div[text()='Congratulations!']"
        )));
    }

    private void startQuiz(){
        qmDriver.get("http://localhost:3000/quiz/all");

        qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//span[text()='Test quiz " + quizId + "']/following-sibling::button[text()='Play']"
        ))).click();
        qmWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//button[text()='Create game lobby']"
        ))).click();

        playerDriver.get("http://localhost:3000/gamelist");
        playerWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//span[text()='Test quiz " + quizId + "']/following-sibling::button[text()='Join']"
        ))).click();
        playerWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//button[text()='Join']"
        ))).click();

        qmDriver.findElement(By.xpath("//button[text()='Start']")).click();
    }
}
