import org.junit.jupiter.api.Test;

public class InputValidationTest {

    @Test
    public void shouldCreateOutputWithHeaderOnlyWhenUsersFileIsEmpty() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .generateUsersCsvFile(0)
                .withGeneratedEmailAndJsonRecordForUnlistedUser()
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsOnlyHeader();
    }

    // Тест находит баг в скрипте: exitCode должен быть 1
    @Test
    public void shouldRejectCsvFileWithInvalidDelimiter() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedInvalidCsvDelimiter(1)
                .withGeneratedUsersJson(1)
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("⚠ Пропущен пользователь");
    }

    // Тест находит баг в скрипте: exitCode должен быть 1
    @Test
    public void shouldRejectCsvRecordWithMissingEmail() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecord(1, "")
                .withGeneratedUsersJson(1)
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("⚠ Пропущен пользователь");
    }

    // Тест находит баг в скрипте: exitCode должен быть 1
    @Test
    public void shouldRejectCsvRecordWithMissingLogin() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecordAndMissingLogin()
                .withGeneratedUsersJson(1)
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("⚠ Пропущен пользователь");
    }

    // Тест находит баг в скрипте: exitCode должен быть 1
    @Test
    public void shouldRejectInvalidJsonFormat() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecord(1)
                .withInvalidUsersJson()
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("⚠ Пропущен пользователь");
    }
}