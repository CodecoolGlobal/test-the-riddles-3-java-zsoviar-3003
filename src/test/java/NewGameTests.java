import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.QuizzesPage;
import pages.games.Games;
import pages.games.QuizQuestion;
import pages.games.Results;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

public class NewGameTests extends BaseTest{
    private WebDriver hostDriver;
    private Results resultsPage;
    private QuizQuestion questionPage;
    private String quizTitle;

    private static Properties props;
    @BeforeAll
    static void setProperties(){
        props = ConfigLoader.loadProperties();
    }

    @BeforeEach
    void createHost(){
        hostDriver = createDriver();
        LoginPage hostLogin = new LoginPage(hostDriver);
        hostLogin.open();
        hostLogin.loginAs(props.getProperty("uname2"), props.getProperty("pass2"));

        QuizzesPage quizzesPage = new QuizzesPage(hostDriver);
        quizzesPage.open();
        quizTitle = quizzesPage.clickAddQuiz().createTestQuiz();

        quizzesPage.createLobby(quizTitle);

        LoginPage playerLogin = new LoginPage(driver);
        playerLogin.open();
        playerLogin.loginAs(props.getProperty("uname1"), props.getProperty("pass1"));

        questionPage = new Games(driver).open().joinGame(quizTitle);
        resultsPage = quizzesPage.startGame();
    }

    @Test
    void Uh(){
       System.out.println("Done");
    }
}
