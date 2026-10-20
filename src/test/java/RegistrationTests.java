import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.RegisterPage;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.NavigationBar;

import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTests extends BaseTest {
    private RegisterPage registerPage;

    @BeforeEach
    void openRegistrationPage() {
        registerPage = new RegisterPage(driver);
        registerPage.open();
    }

    private static String uniqueUsername() {
        return "testuser" + UUID.randomUUID().toString().substring(0, 8);
    }

    @Test
    void tc006_registerWithValidData() {
        String username = uniqueUsername();
        String email = username + "@example.com";
        String password = "Test123!";

        registerPage.register(username, email, password);

        LoginPage loginPage = new LoginPage(driver);
        assertTrue(loginPage.isLoaded(),
                "The login page should open after registration.");

        loginPage.loginAs(username, password);

        NavigationBar navigationBar = new NavigationBar(driver);
        assertTrue(navigationBar.isLogoutVisible(),
                "The newly registered user should be able to log in.");
    }

    static Stream<Arguments> invalidRegistrationData() {
        return Stream.of(
                Arguments.of(
                        "TC-007: numeric username",
                        Long.toUnsignedString(UUID.randomUUID().getMostSignificantBits()),
                        "Test123!"
                ),
                Arguments.of(
                        "TC-008: one-character password",
                        uniqueUsername(),
                        "1"
                ),
                Arguments.of(
                        "TC-009a: empty username",
                        "",
                        "Test123!"
                ),
                Arguments.of(
                        "TC-009b: empty password",
                        uniqueUsername(),
                        ""
                )
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("invalidRegistrationData")
    void invalidRegistrationShowsError(String caseName, String username, String password) {
        String email = "test" + UUID.randomUUID() + "@example.com";

        registerPage.register(username, email, password);

        assertTrue(registerPage.isLoaded(),
                caseName + ": the user should remain on the registration page.");
        assertTrue(registerPage.hasValidationError(),
                caseName + ": a validation error should be displayed.");
    }
}
