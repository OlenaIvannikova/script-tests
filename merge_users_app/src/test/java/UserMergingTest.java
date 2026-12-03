import data.LoginNameMap;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class UserMergingTest {

    @Test
    public void shouldIncludeUserWhenCompleteDataExistsInAllFiles() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecord(1)
                .withGeneratedUsersJsonAndUnmatchedUser(1)
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsRecordCount(1)
                .containsGeneratedUser(1);
    }

    @Test
    public void shouldIncludeAllUsersWhenCompleteDataExistsInAllFiles() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(3)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecords(1, 2, 3)
                .withGeneratedUsersJson(1, 2, 3)
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsRecordCount(3)
                .containsGeneratedUsers(1, 2, 3);
    }

    @Test
    public void shouldSkipUserWhenLoginIsMissingInJsonFile() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecord(1)
                .withGeneratedUnmatchedUsersJson(1)
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsRecordCount(0)
                .doesNotContainGeneratedUser(1);
    }

    @Test
    public void shouldSkipUserWhenLoginIsMissingInCsvFile() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecordForUnmatchedUser()
                .withGeneratedUsersJson(1)
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsRecordCount(0)
                .doesNotContainGeneratedUser(1);
    }

    @Test
    public void shouldSkipUserWhenLoginExistsOnlyInUsersFile() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withUsersJson(new LoginNameMap("", ""))
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsRecordCount(0)
                .doesNotContainGeneratedUser(1);
    }

    @Test
    public void shouldSkipUserWhenLoginExistsOnlyInCsvAndJsonFiles() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .generateUsersCsvFile(0)
                .withGeneratedEmailAndJsonRecordForUnlistedUser()
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsRecordCount(0);
    }

    // Тест находит баг в скрипте
    @Test
    public void shouldIncludeUserOnlyOnceWhenLoginIsDuplicated() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .withGeneratedUser(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailRecord(1)
                .withGeneratedUsersJson(1)
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsGeneratedUserExactlyOnce(1);
    }
}