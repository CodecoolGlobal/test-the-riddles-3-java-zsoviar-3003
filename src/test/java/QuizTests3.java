import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.QuizzesPage;
import pages.editors.QuizForm;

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
        loginPage.enterUsername(props.getProperty("username"));
        loginPage.enterPassword(props.getProperty("password"));
        loginPage.clickLogin();
        quizzesPage = new QuizzesPage(driver);
        quizzesPage.open();
    }

    @Test
    void addQuizTest(){
        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizzesPage.clickAddQuiz();
        quizzesPage.addQuizTitle("ÁLLATVILÁG");
        quizForm.clickAddQuestion();
        quizForm.selectQuestion("MI AZ ELEFÁNTOK LEGNAGYOBB ELLENSÉGE?");
        quizForm.setAnswer(1, "Legyek");
        quizForm.setAnswer(2, "Oroszlánok");
        quizForm.setTimeLimit("20");
        quizForm.clickAddOption();
        quizForm.setAnswer(3, "Madarak");
        quizForm.saveQuestion();
        quizForm.saveQuiz();

        assertTrue(quizForm.quizExists("ÁLLATVILÁG"));

    }
}
