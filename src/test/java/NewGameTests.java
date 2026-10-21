import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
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
    void setUp(){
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



    @ParameterizedTest
    @CsvSource({
            "Correct, 1",
            "Incorrect, 0"
    })
    void scoreTest(String answer, int expectedScore){
        questionPage.clickAnswer(answer);
        int score = resultsPage.clickResults().getScore(props.getProperty("uname1"));

        assertEquals(expectedScore, score,
                String.format("Got score %d instead of %d for answer %s",
                        score, expectedScore, answer
                )
        );
    }

    @Test
    void
}
