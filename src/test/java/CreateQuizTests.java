import org.junit.jupiter.api.BeforeEach;
import pages.MyQuizzesPage;
import pages.QuizzesPage;

public class CreateQuizTests extends BaseTest{
    protected QuizzesPage quizzesPage;
    protected MyQuizzesPage myQuizzesPage;

    @BeforeEach
    void start(){
        myQuizzesPage = new MyQuizzesPage(driver);
        quizzesPage = new QuizzesPage(driver);
    }
}