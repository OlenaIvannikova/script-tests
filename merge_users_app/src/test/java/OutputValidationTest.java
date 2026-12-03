import org.junit.jupiter.api.Test;

public class OutputValidationTest {

    @Test
    public void shouldCreateOutputFileWithCorrectHeader() {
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
                .hasCorrectHeader();
    }

    @Test
    public void shouldCreateOutputFileWithHeaderOnlyWhenNoUsersMatch() {
        new TestScenario()
                .given()
                .generateUsersTxtFile(0)
                .withGeneratedUsers(1)
                .generateUsersCsvFile(0)
                .withGeneratedEmailAndJsonRecordForUnlistedUser()
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsOnlyHeader();
    }
}