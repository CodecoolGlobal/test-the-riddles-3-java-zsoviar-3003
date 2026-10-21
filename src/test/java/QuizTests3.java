import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.QuizzesPage;
import pages.editors.QuizForm;

import java.time.Duration;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuizTests3 extends BaseTest{
    Properties props = ConfigLoader.loadProperties();
    private LoginPage loginPage;
    private QuizzesPage quizzesPage;
    private QuizForm quizForm;


    @BeforeEach
    void setUpLogin() {
        loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.loginAs(props.getProperty("username"), props.getProperty("password"));
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
        quizzesPage = new QuizzesPage(driver);
        quizzesPage.open();
    }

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
    void addQuizWithEmptyTitle(){
        int before = quizzesPage.getQuizCount();

        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName("");
        quizForm.saveQuiz();

        quizzesPage.open();
        assertEquals(before, quizzesPage.getQuizCount(), "Üres címmel nem jöhet létre quiz");
    }


}
