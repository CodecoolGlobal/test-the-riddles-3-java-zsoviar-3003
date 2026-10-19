import org.junit.jupiter.api.BeforeEach;
import pages.LoginPage;

public class NewLoginTests extends BaseTest {
    protected LoginPage loginPage;

    @BeforeEach
    void openLoginPage() {
        driver.get("http://localhost:3000/login");
        loginPage = new LoginPage(driver);
    }
}
