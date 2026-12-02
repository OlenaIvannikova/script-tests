import org.junit.jupiter.api.Test;

public class InputValidationTest {
    @Test
    public void returnsOnlyHeaderWhenUserListIsEmpty() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedLoginRecord()
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsOnlyHeader();
    }

    // Тест находит баг в скрипте
    @Test
    public void returnsInvalidDataErrorWhenCsvDelimiterIsIncorrect() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withInvalidCsvDelimiter(1)
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("Invalid data");
    }

    // Тест находит баг в скрипте
    @Test
    public void returnsInvalidDataErrorWhenLoginDateIsInvalidInCsvFile() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withGeneratedLoginRecordAndInvalidDate()
                .withBannedUsers()
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("Обнаружена неверная дата");
    }

    // Тест находит баг в скрипте
    @Test
    public void returnsInvalidDataErrorWhenLoginDateIsMissingFromCsvFile() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withGeneratedLoginRecordAndMissingDate()
                .withBannedUsers()
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("Обнаружена неверная дата");
    }

    // Тест находит баг в скрипте
    @Test
    public void returnsInvalidDataErrorWhenLoginIsMissingFromCsvFile() {
        new TestScenario()
                .given()
                .generateUsersFile(1)
                .generateLoginsFile(0)
                .withGeneratedLoginRecordAndMissingUser()
                .withBannedUsers()
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("Логин отсутствует");
    }

    // Тест находит баг в скрипте
    @Test
    public void returnsInvalidDataErrorWhenBannedJsonIsInvalid() {
        new TestScenario()
                .given()
                .generateUsersFile(1)
                .generateLoginsFile(0)
                .withInvalidBannedJson()
                .when()
                .executeScript()
                .then()
                .exitCode(1)
                .containsError("Обнаружена неверная JSON");
    }
}