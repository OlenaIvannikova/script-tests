import org.junit.jupiter.api.Test;

public class OutputValidationTest {

    @Test
    public void createsActiveUsersFileWithCorrectHeader() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(2)
                .generateLoginsFile(0)
                .withGeneratedLoginRecord(1)
                .withGeneratedLoginRecord(2)
                .withGeneratedBannedUsers(1)
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .hasCorrectHeader();
    }

    @Test
    public void createsActiveUsersFileWithHeaderOnlyWhenNoUsersMeetCriteria() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withGeneratedBannedUsers(1)
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsOnlyHeader();
    }
}