import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.QuizzesPage;

import java.util.Properties;

public class QuizTests3 extends BaseTest{
    Properties props = ConfigLoader.loadProperties();
    private LoginPage loginPage;
    private QuizzesPage quizzesPage;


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
        
    }
}
