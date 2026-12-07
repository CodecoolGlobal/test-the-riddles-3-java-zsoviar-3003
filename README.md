# Test the Riddles — UI Test Automation

Java and Selenium browser tests for a locally hosted multiplayer quiz application. The suite covers registration, authentication, quiz management, and host/player gameplay with JUnit 5. The application under test is maintained separately; this repository contains the test suite and its manual test case workbook.

> **Execution status (7 December 2026):** The current working tree still stops at test compilation because local untracked Cucumber files require dependencies absent from the committed `pom.xml`. The committed `main` was therefore run in a separate clean checkout (`test-the-riddles-main-test`) against the locally running application: 22 tests ran, 13 passed, 5 failed, and 4 ended in errors. This is a local snapshot, not a passing build. The manual workbook contains older observations, not this run.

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
- **Missing fixture lifecycle:** `@BeforeEach` opens a browser and `@AfterEach` closes it; neither creates nor removes users or quizzes. A future test setup should create two isolated accounts before the relevant tests (for example with `@BeforeAll` or a dedicated fixture), then remove only the records created by the run after it (for example with `@AfterAll`). Quiz and game data need the same ownership and cleanup rules. Setup must confirm successful registration and teardown must run even after a failing test. A suite-wide fixture is preferable if test classes share accounts; `@BeforeAll` on each class alone would duplicate setup.

The [`test cases.xlsx`](test%20cases.xlsx) workbook records 27 manual case rows: 13 marked PASS, 12 FAIL and two without a status. It also lists three brief bug records. These are historical observations without a recorded execution date or application version; they are not a current JUnit result. Several case IDs are reused, so [the source review](docs/review-notes.md) explains the limits of mapping them to automation.

## Run locally

- JDK 21, Maven and Google Chrome; Selenium must be able to start a compatible ChromeDriver.
- The quiz application running at `http://localhost:3000` with its required services and test accounts ready.
- `src/test/resources/config.properties` with `uname1`, `pass1`, `uname2` and `pass2` for two distinct accounts; registration tests create additional accounts. The configuration file is ignored by Git. Supply your own test credentials; do not commit real passwords.

### Get the application under test

From a **parent directory** where you want the application project to live, run:

```powershell
cd 'D:\CodeCool\codecool\Advanced'
git clone https://github.com/CodecoolGlobal/reptile-riddles-2-general-tzsofi91.git
```

Git creates an independent `reptile-riddles-2-general-tzsofi91` subdirectory there. The application is a separate repository from this Selenium test suite. Access to the Codecool repository may require your GitHub account to have permission.

Install and start Docker Desktop. The application repository has a `docker-compose.yml` and a `.env` file with database and service settings. From the application directory, run the command documented in its own README:

```powershell
cd 'D:\CodeCool\codecool\Advanced\reptile-riddles-2-general-tzsofi91'
docker compose up --build
```

After reinstalling Docker Desktop on the Windows setup used for this review, `docker compose` is available (Compose v5.8.1). An earlier Docker installation did not recognize this command. Wait for Docker Desktop to finish starting before running the command above.

The Compose file publishes the frontend on port 3000, the backend on ports 8080 and 9000, and the database on port 5000. Keep this terminal running while you open `http://localhost:3000` and run the Selenium suite from a **second** terminal in the test repository. If the ports are already in use, it may not start. This README uses `reptile-riddles-2-general-tzsofi91` as the application repository for the test setup and results below.

### Prepare test accounts

Before running the tests, register **two distinct users** in the application at `http://localhost:3000/register`. The local run recorded below used:

| Config key | First test account | Config key | Second test account |
| --- | --- | --- | --- |
| `uname1` | `test` | `uname2` | `test1` |
| `pass1` | `test` | `pass2` | `test1` |
| Registration e-mail | `test@test.com` | Registration e-mail | `test1@test.com` |

Set `uname1`, `pass1`, `uname2`, and `pass2` in the ignored `src/test/resources/config.properties` to match the accounts actually created. These are disposable local test credentials, not required production credentials. Each account needs its own unused e-mail address. Check that the browser's `/api/user/register` request returns **201 Created** and that both accounts can log in before starting the suite: the current registration page navigates to `/login` even if registration fails. Existing accounts must have matching passwords; restarting containers or rebuilding images alone does not reset the database.

### Run the tests

From the repository root, the intended command is:

```powershell
mvn test
```

JUnit 5 tests use the dependencies in `pom.xml`. Tests create or alter quiz data and require the locally running application. Game tests require two browser sessions. A failed setup step must not be interpreted as a verified failure of the behavior it was meant to test.

If the working tree contains untracked Cucumber classes, `mvn test` currently fails at `testCompile` because the committed Maven configuration has no Cucumber or JUnit Platform Suite dependency. Run the committed `main` in a separate clean checkout or remove those local files from the build through your own workspace management; do not treat the compilation failure as a test failure.

## Results and limitations

On 7 December 2026, a clean checkout of committed `main` ran against the locally hosted `reptile-riddles-2-general-tzsofi91` application with the two accounts above. Maven reported **22 run, 5 failures, 4 errors, 0 skipped** (13 passed; `BUILD FAILURE`). `LoginLogoutTests` passed all 6 tests. The remaining results were: `GameTests` 1 failure and 2 errors; `QuizTests` 2 errors; `RegistrationTests` 4 failures. The failures include registration validation messages not appearing as expected, quiz navigation/empty-state timeouts, an unavailable game answer button, and a score assertion of 1 versus an actual 996. These are observations from this run; each needs review against the intended application behavior before changing test assertions or product code.

The test environment still needs automated account creation, verification and cleanup, plus isolation of quiz data so repeated runs start from a known state. The current working tree's untracked Cucumber files also need their dependencies configured before this checkout can run the JUnit suite. No tracked GitHub Actions workflow, Selenium Grid configuration or failure screenshot handler is present. The suite uses local Chrome and does not establish cross-browser, accessibility, performance or security coverage. Known source-level risks and suggested follow-up are recorded in the [source review](docs/review-notes.md).

## Team contribution

This is a team repository. The following areas are supported by the Git commit history:

| Contributor | Traceable contributions |
| --- | --- |
| Zsófia Verbényi-Timár | Login and registration page objects and tests, navigation, shared browser setup, and later wait-related edits in quiz and game tests. |
| Jakucs Viktor | Quiz listing and editing page interactions, quiz creation and editing tests, and related test refinements. |
| Boldis Áron (also committed as `nnonamer` with the same email address) | Game page objects and tests for scoring, game progression and time limits; contributions to shared quiz-form interactions. |

These are areas identifiable from commits, not claims of exclusive ownership of the final files. See the [source review](docs/review-notes.md) for evidence boundaries.
