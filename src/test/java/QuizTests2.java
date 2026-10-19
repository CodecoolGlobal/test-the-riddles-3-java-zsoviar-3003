import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuizTests2 {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("http://localhost:3000/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("jakucs");
        driver.findElement(By.id("password")).sendKeys("Ripazha4");
        driver.findElement(By.xpath("//button[text()='LOGIN']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Logout']")));

        driver.get("http://localhost:3000/quiz/my");
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // from 15
    //15ös
    @Test
    public void addQuiz_changesAreSaved(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Add Quiz']")));
        driver.findElement(By.xpath("//button[text()='Add Quiz']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("Hi how are you3?");
        driver.findElement(By.xpath("//button[text()='Save quiz']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Quizzes']"))).click();

        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='quiz']"))).isDisplayed());
    }

    //20as
    @Test
    public void startQuizTest(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Add Quiz']")));
        driver.findElement(By.xpath("//button[text()='Add Quiz']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("startquizfinally?");
        driver.findElement(By.xpath("//button[text()='Save quiz']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='My Quizzes']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='startquizfinally?']/following-sibling::button[text()='Play']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Create game lobby']"))).click();
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='startquizfinally?']"))).isDisplayed());
    }

    //19es
    @Test
    public void deleteQuizTestManual(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Add Quiz']")));
        driver.findElement(By.xpath("//button[text()='Add Quiz']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("thisisadeletablequizquestion?");
        driver.findElement(By.xpath("//button[text()='Save quiz']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='My Quizzes']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='thisisadeletablequizquestion?']/following-sibling::button[text()='Delete']"))).click();
        alert.accept();
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Delete']"))).isDisplayed());
    }

    public void createQuiz(String title, String quiestion, String answer1, String answer2){
        WebElement addQuizBtn = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//button[text()='Add Quiz']")));

        addQuizBtn.click();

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

    // 18 19

    @Test
    public void deleteQuizTest(){
        String quizName = "Try simple delete quiz" + System.currentTimeMillis();
        createQuiz(quizName, "Delete quiz will dissappear?", "Yes", "No");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='My Quizzes']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='" + quizName + "']/following-sibling::button[text()='Delete']"))).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//span[text()='" + quizName + "']"))));

    }

    @Test
    public void editQuizTest(){
        String quizName = "Try simple delete quiz" + System.currentTimeMillis();
        String question = "Are you OK?";
        String answear1 = "Yes";
        String answear2 = "No";

        String newQuizName = "Try simple delete quiz" + System.currentTimeMillis();
        String newQuestion = "Are you OK2?";
        String newAnswear1 = "Yes2";
        String newAnswear2 = "No2";
        createQuiz(quizName, question, answear1, answear2);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='My Quizzes']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='" + quizName + "']/following-sibling::button[text()='Edit']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys(newQuizName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='" + question + "']"))).click();
        WebElement questionField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@value='" + question + "']")));
        questionField.clear();
        questionField.sendKeys(newQuestion);

        WebElement answer1Field = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@value='" + answear1 + "']")));
        answer1Field.clear();
        answer1Field.sendKeys(newAnswear1);
        WebElement answer2Field = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@value='" + answear2 + "']")));
        answer2Field.clear();
        answer2Field.sendKeys(newAnswear2);
        driver.findElement(By.xpath("//button[text()='Save']")).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='" + newQuestion + "']"))).click();
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='" + newQuestion + "']"))).isDisplayed());
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='" + newAnswear1 + "']"))).isDisplayed());
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='" + newAnswear2 + "']"))).isDisplayed());


    }
}
