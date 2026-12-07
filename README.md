# Test the Riddles — UI Test Automation

Java and Selenium browser tests for a locally hosted multiplayer quiz application. The suite covers registration, authentication, quiz management, and host/player gameplay with JUnit 5. The application under test is maintained separately; this repository contains the test suite and its manual test case workbook.

> **Execution status:** This README describes the committed `main` branch at `7de95d3`. There is no verified current full-suite result. The manual workbook contains historical observations, not a result of running the present code.

## Test coverage

| Area | Source | Checks represented in code |
| --- | --- | --- |
| Registration | `RegistrationTests` | Valid sign-up and login; four invalid input variations |
| Authentication | `LoginLogoutTests` | Valid and invalid login, logout, access to My Quizzes after logout |
| Quiz management | `QuizTests` | Creation, empty title, visibility across accounts, question time limit, edit and delete |
| Multiplayer game | `GameTests` | Two-browser host/player setup, answer scoring, question progression and time-limit message |

The tests include positive and negative credential cases, parameterized invalid inputs, protected-page access after logout, saved quiz edits, cross-account quiz visibility, and two-browser scoring. They assert selected user-visible outcomes; they are not a complete specification of every application feature.

## Test design

- **Page Objects:** browser interactions and locators live under `src/main/java/pages/`, including `editors/` and `games/`; assertions live in the JUnit tests under `src/test/java/`.
- **Browser lifecycle:** `BaseTest` starts a ChromeDriver session for each JUnit test and closes all sessions it creates afterward. `GameTests` uses separate host and player sessions.
- **Synchronization and data:** many interactions use explicit waits; test accounts come from a local properties file. Registration and quiz tests create persistent application data, so repeatability depends on the application's starting state.

The [`test cases.xlsx`](test%20cases.xlsx) workbook records 27 manual case rows: 13 marked PASS, 12 FAIL and two without a status. It also lists three brief bug records. These are historical observations without a recorded execution date or application version; they are not a current JUnit result. Several case IDs are reused, so [the source review](docs/review-notes.md) explains the limits of mapping them to automation.

## Run locally

- JDK 21, Maven and Google Chrome; Selenium must be able to start a compatible ChromeDriver.
- The quiz application running at `http://localhost:3000` with its required services and test accounts ready. Its setup instructions are not included here.
- `src/test/resources/config.properties` with `uname1`, `pass1`, `uname2` and `pass2` for two distinct accounts; registration tests create additional accounts. The configuration file is ignored by Git. Supply your own test credentials; do not commit real passwords.

From the repository root, the intended command is **not verified for this review**:

```powershell
mvn test
```

JUnit 5 tests use the dependencies in `pom.xml`. Tests create or alter quiz data and require the locally running application. Game tests require two browser sessions. A failed setup step must not be interpreted as a verified failure of the behavior it was meant to test.

## Results and limitations

The current pass rate and application version are unknown. No tracked GitHub Actions workflow, Selenium Grid configuration, failure screenshot handler or current execution report is present. The suite uses local Chrome and does not establish cross-browser, accessibility, performance or security coverage. Known source-level risks and suggested follow-up are recorded in the [source review](docs/review-notes.md).

## Team contribution

This is a team repository. Commits authored by Zsófia Verbényi-Timár cover the login and registration page objects and tests, navigation and browser setup, and later wait-related changes in quiz and game tests. Quiz and game functionality also has contributions from other team members. Commit authorship does not establish exclusive ownership of the final version of a file; see the [source review](docs/review-notes.md) for the traceable scope.
