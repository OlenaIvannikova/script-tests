import org.junit.jupiter.api.Test;

public class CheckActiveUsersTest {

    @Test
    public void bannedUserIsExcludedFromActiveUsers() {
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
                .doesNotContainGeneratedUser(1)
                .containsGeneratedUser(2);
    }

    @Test
    public void userIsincludedInActiveUsersWhenUserIsNotBanned() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withGeneratedLoginRecord(1)
                .withBannedUsers("banned_user")
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsGeneratedUser(1);
    }

    @Test
    public void userIsExcludedFromActiveUsersWithLastLoginOlderThan30Days() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withGeneratedOldLoginRecord(1)
                .withBannedUsers()
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .doesNotContainGeneratedUser(1);
    }

    @Test
    public void userIsincludedInActiveUsersWhenLastLoginIsWithin30Days() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withGeneratedLoginRecord(1)
                .withBannedUsers()
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsGeneratedUser(1);
    }

    @Test
    public void userIsincludedInActiveUsersWhenLastLoginIsExactly30DaysAgo() {
        new TestScenario()
                .given()
                .generateUsersFile(0)
                .withGeneratedUsers(1)
                .generateLoginsFile(0)
                .withGeneratedLoginRecordExactly30DaysAgo(1)
                .withBannedUsers()
                .when()
                .executeScript()
                .then()
                .exitCode(0)
                .containsGeneratedUser(1);
    }
}