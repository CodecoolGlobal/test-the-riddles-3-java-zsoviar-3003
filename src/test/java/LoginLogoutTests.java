import org.junit.jupiter.api.BeforeEach;
import pages.LoginPage;
import pages.NavigationBar;
import org.junit.jupiter.api.Test;
import java.util.Properties;
import pages.MyQuizzesPage;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

public class LoginLogoutTests extends BaseTest {
    private LoginPage loginPage;
    private NavigationBar navigationBar;

    @BeforeEach
    void openLoginPage() {
        driver.get("http://localhost:3000/login");
        loginPage = new LoginPage(driver);
        navigationBar = new NavigationBar(driver);
    }

    private void loginAsTestUser() {
        Properties credentials = ConfigLoader.loadProperties();

        loginPage.loginAs(
                credentials.getProperty("uname1"),
                credentials.getProperty("pass1")
        );
    }

    @Test
    void tc001_loginWithValidCredentials() {
        loginAsTestUser();
        assertTrue(navigationBar.isLogoutVisible());
    }

    @Test
    void tc010_logoutFromAccount() {
        loginAsTestUser();
        assertTrue(navigationBar.isLogoutVisible(),
                "Login must succeed before logout can be tested.");

        navigationBar.logout();

        assertTrue(loginPage.isLoaded());
        assertTrue(navigationBar.isLoginVisible());
    }

    @Test
    void tc011_loggedOutUserCannotAccessMyQuizzes() {
        loginAsTestUser();
        assertTrue(navigationBar.isLogoutVisible());

        MyQuizzesPage myQuizzesPage = new MyQuizzesPage(driver);
        myQuizzesPage.open();

        navigationBar.logout();
        assertTrue(navigationBar.isLoginVisible());

        myQuizzesPage.open();

        assertTrue(loginPage.isLoaded(),
                "After logout, opening My Quizzes should redirect to the login page.");
    }

    static Stream<Arguments> invalidCredentials() {
        Properties credentials = ConfigLoader.loadProperties();

        return Stream.of(
                Arguments.of(
                        "TC-002: unknown username",
                        "nonexistent_" + UUID.randomUUID(),
                        credentials.getProperty("pass1")
                ),
                Arguments.of(
                        "TC-003: empty fields",
                        "",
                        ""
                ),
                Arguments.of(
                        "TC-004: incorrect password",
                        credentials.getProperty("uname1"),
                        "incorrect_" + UUID.randomUUID()
                )
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("invalidCredentials")
    void invalidLoginIsRejected(String caseName, String username, String password) {
        loginPage.loginAs(username, password);

        assertFalse(navigationBar.isLogoutVisible(),
                caseName + ": the user must not be logged in.");
        assertTrue(loginPage.isLoaded(),
                caseName + ": the user should remain on the login page.");
    }


}