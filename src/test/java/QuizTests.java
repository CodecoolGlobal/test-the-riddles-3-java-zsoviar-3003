import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.MyQuizzesPage;
import pages.QuizzesPage;
import pages.editors.QuizEditor;
import pages.editors.QuizForm;

import java.time.Duration;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

public class QuizTests extends BaseTest{
    Properties props = ConfigLoader.loadProperties();
    private LoginPage loginPage;
    private QuizzesPage quizzesPage;
    private QuizForm quizForm;
    private WebDriverWait wait;


    @BeforeEach
    void setUpLogin() {
        loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.loginAs(props.getProperty("username"), props.getProperty("password"));
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
        quizzesPage = new QuizzesPage(driver);
        quizzesPage.open();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // page osztályba
        // webdrivvert ne hozzak itt létre.

    }

/*    public void createQuiz(String quizTitle, String quiestionQitle, String answer1, String answer2, String timeLimit){
        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName(quizTitle);
        quizForm.clickAddQuestion();
        quizForm.setQuestionTitle(quiestionQitle);
        quizForm.setAnswer(1, answer1);
        quizForm.setAnswer(2, answer2);
        quizForm.setTimeLimit(timeLimit);
        quizForm.clickAddOption();

    }*/

    @Test
    void addQuizTest() {
        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName("ÁLLATVILÁG");
        quizForm.clickAddQuestion();
        quizForm.setQuestionTitle("MI AZ ELEFÁNTOK LEGNAGYOBB ELLENSÉGE?");
        quizForm.setAnswer(1, "Legyek");
        quizForm.setAnswer(2, "Oroszlánok");
        quizForm.setTimeLimit("20");
        quizForm.clickAddOption();
        quizForm.setAnswer(3, "Madarak");
        quizForm.setCorrectOption(2);
        quizForm.saveQuestion();
        quizForm.saveQuiz();

        assertTrue(quizForm.quizExists("ÁLLATVILÁG"));
    }

    @Test
    void noQuizzesFoundTest() {
        quizzesPage.open();

        assertEquals("No quizzes found.", quizzesPage.getNoQuizzesMessage());
        assertTrue(quizzesPage.isAddQuizButtonDisplayed());
    }

    @Test
    void addQuizWithEmptyTitle() {
        MyQuizzesPage myQuizzesPage = new MyQuizzesPage(driver);

        myQuizzesPage.open();
        int before = myQuizzesPage.getQuizCount();

        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName("");
        quizForm.saveQuiz();

        myQuizzesPage.open();
        assertEquals(before, myQuizzesPage.getQuizCount(),
                "Üres címmel nem jöhet létre kvíz");
    }


    @Test
    void otherUsersQuizIsVisibleTest() {
        String title = "OTHER-" + System.currentTimeMillis();

        WebDriver otherDriver = new ChromeDriver();
        try {
            // 1. a másik user létrehoz egy quizt
            LoginPage otherLogin = new LoginPage(otherDriver);
            otherLogin.open();
            otherLogin.loginAs(props.getProperty("username2"), props.getProperty("password2"));
            new WebDriverWait(otherDriver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
            //pagebe kell a wait
            QuizzesPage otherQuizzes = new QuizzesPage(otherDriver);
            otherQuizzes.open();
            QuizForm form = otherQuizzes.clickAddQuiz();
            form.setQuizName(title);
            form.clickAddQuestion();
            form.setQuestionTitle("Teszt kérdés?");
            form.setAnswer(1, "Igen");
            form.setAnswer(2, "Nem");
            form.setTimeLimit("20");
            form.setCorrectOption(1);
            form.saveQuestion();
            form.saveQuiz();

            // előfeltétel: a quiz tényleg létrejött a másik usernél
            otherQuizzes.open();
            assertTrue(otherQuizzes.waitForQuiz(title), "A másik usernél sem jött létre a quiz");

            // 2. a fő user listáján látszania kell
            quizzesPage.open();
            assertTrue(quizzesPage.waitForQuiz(title), "Más user quizze nem jelenik meg a listán");
        } finally {
            otherDriver.quit();
        }
    }

    @Test
    void setQuestionTimeLimitTest() {
        String title = "TIME-" + System.currentTimeMillis();


        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName(title);


        quizForm.clickAddQuestion();
        quizForm.setQuestionTitle("Teszt kérdés?");
        quizForm.setAnswer(1, "Igen");
        quizForm.setAnswer(2, "Nem");
        quizForm.setCorrectOption(1);


        quizForm.setTimeLimit("20");
        quizForm.saveQuestion();


        quizForm.saveQuiz();


        MyQuizzesPage myQuizzesPage = new MyQuizzesPage(driver);
        myQuizzesPage.open();


        QuizEditor editor = myQuizzesPage.clickEdit(title);


        editor.selectQuestion(1);


        assertEquals("20", editor.getTimeLimit(),
                "Az időkorlát nem mentődött el megfelelően.");
    }



    @Test
    void editQuizTest() {

        String originalTitle = "EDIT-" + System.currentTimeMillis();
        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName(originalTitle);
        quizForm.saveQuiz();


        MyQuizzesPage myQuizzesPage = new MyQuizzesPage(driver);
        myQuizzesPage.open();


        QuizEditor editor = myQuizzesPage.clickEdit(originalTitle);


        String modifiedTitle = originalTitle + "-MODIFIED";
        editor.setQuizName(modifiedTitle);


        editor.saveQuiz();


        myQuizzesPage.open();

        assertTrue(myQuizzesPage.waitForQuiz(modifiedTitle),
                "A módosított quizcím nem jelent meg.");

        assertFalse(myQuizzesPage.hasQuiz(originalTitle),
                "A régi quizcím továbbra is megjelenik.");
    }


    @Test
    void deleteQuiz(){
        MyQuizzesPage myQuizzesPage = new MyQuizzesPage(driver);
        QuizForm quizForm = quizzesPage.clickAddQuiz();
        String title = "ÁLLATVILÁG" + System.currentTimeMillis();
        quizForm.setQuizName(title);
        quizForm.clickAddQuestion();
        quizForm.setQuestionTitle("MI AZ ELEFÁNTOK LEGNAGYOBB ELLENSÉGE?");
        quizForm.setAnswer(1, "Legyek");
        quizForm.setAnswer(2, "Oroszlánok");
        quizForm.setTimeLimit("20");
        quizForm.clickAddOption();
        quizForm.setAnswer(3, "Madarak");
        quizForm.setCorrectOption(2);
        quizForm.saveQuestion();
        quizForm.saveQuiz();
        System.out.println("URL: " + driver.getCurrentUrl());

        myQuizzesPage.open();
        myQuizzesPage.clickQuizButton(title, "Delete");

        assertTrue(
                wait.until(ExpectedConditions.invisibilityOfElementLocated(
                        By.xpath("//span[text()='" + title + "']")
                )),
                "A kvíz megtalálható, nem törlődött"
        );

        //WAITET A PAGEBE.


    }

    //CREATEQUIZ METHOD.




}
