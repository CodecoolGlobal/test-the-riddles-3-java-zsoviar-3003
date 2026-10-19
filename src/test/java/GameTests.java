import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
<<<<<<< HEAD
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
=======
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
>>>>>>> f21158d2debd2954dbd457e0f67ce184e66019df
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
<<<<<<< HEAD

public class GameTests {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void start(){
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("http://localhost:3000/quiz/my");
    }

    @AfterAll
    public static void off(){
        driver.quit();
    }

    public void createQuiz(String title, String quiestion, String answer1, String answer2){
        WebElement addQuizBtn = wait.until(ExpectedConditions.visibilityOfElementLocated
=======
import java.util.Properties;
import java.util.Random;

public class GameTests {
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
>>>>>>> f21158d2debd2954dbd457e0f67ce184e66019df
                (By.xpath("//button[text()='Add Quiz']")));

        addQuizBtn.click();

<<<<<<< HEAD
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys(title);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Add Question']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("-1question"))).sendKeys(quiestion);
        driver.findElement(By.id("answer-1")).sendKeys(answer1);
        driver.findElement(By.id("answer-2")).sendKeys(answer2);
        driver.findElement(By.id("checkbox-1")).click();
        driver.findElement(By.xpath("//button[text()='Save']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("ALERT 1: " + alert.getText());alert.accept();
        WebElement saveQuiz = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Save quiz']")));
        System.out.println("enabled: " + saveQuiz.isEnabled());
        saveQuiz.click();
        Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("ALERT 2: " + alert2.getText());
        alert2.accept();
    }

    //Test case 20
    @Test
    public void countGameScoresTest(){
        String quizName = "Game works?" + System.currentTimeMillis();
        String question = "Game works?" + System.currentTimeMillis();
        String answear1 = "Yes";
        String answear2 = "No";
        driver.get("http://localhost:3000/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("jakucs");
        driver.findElement(By.id("password")).sendKeys("Ripazha4");
        driver.findElement(By.xpath("//button[text()='LOGIN']")).click();
        driver.get("http://localhost:3000/quiz/my");
        createQuiz(quizName, question, answear1, answear2);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='My Quizzes']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='" + quizName + "']/following-sibling::button[text()='Play']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Create game lobby']"))).click();
        driver.get("http://localhost:3000/gamelist");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='" + quizName + "']/following-sibling::button[text()='Join']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//buttton[text()='Create game lobby']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//buttton[text()='Join']"))).click();
    }
=======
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


>>>>>>> f21158d2debd2954dbd457e0f67ce184e66019df
}
