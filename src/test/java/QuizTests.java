import org.junit.jupiter.api.AfterEach;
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
import pages.RegisterPage;
import pages.editors.QuizEditor;
import pages.editors.QuizForm;

import java.time.Duration;
import java.util.Properties;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class QuizTests extends BaseTest{
    //ConfigLoader does not exist in the portfolio project.
    //Properties props = ConfigLoader.loadProperties();
    private LoginPage loginPage;
    private QuizzesPage quizzesPage;
    private QuizForm quizForm;
    private WebDriverWait wait;
    private String createdQuizTitle;

    @BeforeEach
    void setUpLogin() {
        String username = "test" + UUID.randomUUID().toString().substring(0, 8);
        String email = username + "@example.com";
        String password = "Test123!";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(username, email, password);

        loginPage = new LoginPage(driver);
        assertTrue(loginPage.isLoaded(), "Registration failed");

        loginPage.loginAndWait(username, password);

        quizzesPage = new QuizzesPage(driver);
        quizzesPage.open();
    }

    @AfterEach
    void cleanUpQuiz() {
        if (createdQuizTitle == null) {
            return;
        }

        MyQuizzesPage page = new MyQuizzesPage(driver);
        page.open();

        if (page.hasQuiz(createdQuizTitle)) {
            page.clickQuizButton(createdQuizTitle, "Delete");
        }

        createdQuizTitle = null;
    }

    @Test
    void addQuizTest() {
        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName("Universe");
        quizForm.createQuestion("What is the largest planet in our solar system?", "Saturn", "Jupiter", 2);
        quizForm.setTimeLimit("20");
        quizForm.clickAddOption();
        quizForm.setAnswer(3, "Venus");
        quizForm.saveQuestion();
        quizForm.saveQuiz();

        assertTrue(quizForm.quizExists("Universe"));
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
                "A quiz cannot be created with an empty title");
    }


    @Test
    void otherUsersQuizIsVisibleTest() {
        String title = "OTHER-" + System.currentTimeMillis();

        createSecondDriver();

        String username2 = "test" + UUID.randomUUID().toString().substring(0, 8);
        String email2 = username2 + "@example.com";
        String password2 = "Test123!";

        RegisterPage registerPage = new RegisterPage(otherDriver);
        registerPage.open();
        registerPage.register(username2, email2, password2);

        LoginPage otherLogin = new LoginPage(otherDriver);
        assertTrue(otherLogin.isLoaded(), "Registration failed");
        otherLogin.loginAndWait(username2, password2);

        QuizzesPage otherQuizzes = new QuizzesPage(otherDriver);
        otherQuizzes.open();

        QuizForm form = otherQuizzes.clickAddQuiz();
        form.setQuizName(title);
        form.createQuestion("Test question?", "Yes", "No", 1);
        form.setTimeLimit("20");
        form.saveQuestion();
        form.saveQuiz();

        otherQuizzes.open();
        assertTrue(otherQuizzes.waitForQuiz(title),
                "The quiz wasn’t created for the other user either");

        quizzesPage.open();
        assertTrue(quizzesPage.waitForQuiz(title),
                "Another user’s quiz doesn’t appear in the list");
    }

    @Test
    void setQuestionTimeLimitTest() {
        createdQuizTitle = "TIME-" + System.currentTimeMillis();
        String title = createdQuizTitle;


        QuizForm quizForm = quizzesPage.clickAddQuiz();
        quizForm.setQuizName(title);


        quizForm.clickAddQuestion();
        quizForm.createQuestion("Which planet is known as the Red Planet?" + System.currentTimeMillis(), "Mars", "Venus", 1);


        quizForm.setTimeLimit("20");
        quizForm.saveQuestion();


        quizForm.saveQuiz();


        MyQuizzesPage myQuizzesPage = new MyQuizzesPage(driver);
        myQuizzesPage.open();


        QuizEditor editor = myQuizzesPage.clickEdit(title);


        editor.selectQuestion(1);


        assertEquals("20", editor.getTimeLimit(),
                "The time limit wasn’t saved correctly");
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
                "The updated quiz title didn’t appear");

        assertFalse(myQuizzesPage.hasQuiz(originalTitle),
                "The old quiz title is still displayed");
    }


    @Test
    void deleteQuiz(){
        MyQuizzesPage myQuizzesPage = new MyQuizzesPage(driver);
        QuizForm quizForm = quizzesPage.clickAddQuiz();
        String title = "Universe" + System.currentTimeMillis();
        quizForm.setQuizName(title);
        quizForm.clickAddQuestion();
        quizForm.createQuestion("Which planet has the most prominent rings?", "Saturn", "Mercury", 1);
        quizForm.setTimeLimit("20");
        quizForm.clickAddOption();
        quizForm.setAnswer(3, "Venus");
        quizForm.setCorrectOption(2);
        quizForm.saveQuestion();
        quizForm.saveQuiz();
        System.out.println("URL: " + driver.getCurrentUrl());

        myQuizzesPage.open();
        myQuizzesPage.clickQuizButton(title, "Delete");

        assertTrue(myQuizzesPage.isQuizDeleted(title), "A kvíz megtalálható, nem törlődött");

    }




}
