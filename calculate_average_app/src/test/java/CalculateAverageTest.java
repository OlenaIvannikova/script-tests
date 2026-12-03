import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.YearMonth;

public class CalculateAverageTest {

    @Test
    public void calculatesAverageCorrectlyForTwoUsersWithOneTransactionEach() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withGeneratedRecord()
                .withGeneratedRecord()
                .when()
                .executeScript()
                .then()
                .containsGeneratedRecord(0)
                .containsGeneratedRecord(1);
    }

    @Test
    public void calculatesAverageCorrectlyForOneUserWithOneTransaction() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withGeneratedRecord()
                .when()
                .executeScript()
                .then()
                .containsGeneratedRecord(0);
    }

    @Test
    public void calculatesAverageCorrectlyForOneUserWithMultipleTransactionsInOneMonth() {
        TestScenario scenario = new TestScenario();
        scenario.given()
                .generateRecords(0)
                .withGeneratedRecords(YearMonth.now(), 3)
                .when()
                .executeScript()
                .then()
                .containsGeneratedAverage(scenario.generatedUser, "ALL");
    }

    @Test
    public void calculatesAverageCorrectlyForOneUserWithOneTransactionInDifferentMonths() {
        TestScenario scenario = new TestScenario();
        scenario.given()
                .generateRecords(0)
                .withGeneratedRecordsInDifferentMonths(3)
                .when()
                .executeScript()
                .then()
                .containsGeneratedAverage(scenario.generatedUser, "ALL");
    }

    @Test
    public void calculatesAverageWithInvalidDateThrowsInvalidDataError() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withGeneratedRecordAndDate("invalid-date")
                .when()
                .executeScript()
                .then()
                .containsError("❌ Обнаружена неверная дата. Завершаем.");
    }

    @Test
    public void calculatesAverageWithMissingDateThrowsInvalidDataError() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withGeneratedRecordAndDate("")
                .when()
                .executeScript()
                .then()
                .containsError("❌ Обнаружена неверная дата. Завершаем.");
    }

    // Тест находит баг в скрипте
    @Test
    public void calculatesAverageWithMissingUserThrowsInvalidUserError() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withGeneratedRecordAndRandomDate("")
                .when()
                .executeScript()
                .then()
                .containsError("❌ Пользователь не указан");
    }

    // Тест находит баг в скрипте
    @Test
    public void сalculatesAverageWithInvalidCsvDelimiterThrowsInvalidDataError() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withInvalidDelimiter()
                .when()
                .executeScript()
                .then()
                .containsError("❌ Invalid data");
    }

    // Тест находит баг в скрипте
    @Test
    public void сalculatesAverageWithNegativeAmountThrowsInvalidDataError() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withGeneratedRecordAndAmount(BigDecimal.valueOf(-300))
                .when()
                .executeScript()
                .then()
                .containsError("❌ Invalid data: amount cannot be negative");
    }

    // Тест находит баг в скрипте
    @Test
    public void сalculatesAverageWithEmptyAmountThrowsInvalidDataError() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .withGeneratedRecordAndEmptyAmount()
                .when()
                .executeScript()
                .then()
                .containsError("❌ Invalid data: amount cannot be empty");
    }

    // Тест находит баг в скрипте
    @Test
    public void calculatesAverageWithEmptyCsvFileThrowsInvalidDataError() {
        new TestScenario()
                .given()
                .generateRecords(0)
                .when()
                .executeScript()
                .then()
                .containsError("❌ Invalid data: transactions.csv cannot be empty");
    }

    @Test
    public void calculatesAverageWithNonExistingInputFileThrowsFileNotFoundError() {
        String nonExistingFile = "file.txt";
        String expectedError = "Файл не найден: "
                + Path.of(nonExistingFile).toAbsolutePath().normalize();

        new TestScenario()
                .given()
                .generateRecords(1)
                .when()
                .executeScript(Path.of(nonExistingFile))
                .then()
                .containsError(expectedError);
    }

    @Test
    public void generatesAveragesCsvWithCorrectHeader() {
        new TestScenario()
                .given()
                .generateRecords(1)
                .when()
                .executeScript()
                .then()
                .hasCorrectHeader();
    }
}