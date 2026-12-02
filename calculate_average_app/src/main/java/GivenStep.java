import data.TransactionRecord;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

public class GivenStep {
    private final TestScenario scenario;

    GivenStep(TestScenario scenario) {
        this.scenario = scenario;
    }

    public GivenStep generateRecords(int num) {
        scenario.dataGenerator.generateRecords(num);
        return this;
    }

    public GivenStep withRecord(TransactionRecord record) {
        scenario.dataGenerator.withRecord(record.getUser(), record.getDate(), record.getCategory(), record.getAmount());
        return this;
    }

    // генерирует полностью случайную запись
    public GivenStep withGeneratedRecord() {
        TransactionRecord record = scenario.dataGenerator.generateTransactionRecord();
        scenario.generatedRecords.add(record);
        return withRecord(record);
    }

    // генерирует запись для конкретного пользователя и месяца
    public GivenStep withGeneratedRecord(String user, YearMonth month) {
        TransactionRecord record = scenario.dataGenerator.generateTransactionRecord(user, month);
        scenario.generatedRecords.add(record);
        return withRecord(record);
    }

    // генерирует несколько записей одного пользователя в одном случайном месяце
    public GivenStep withGeneratedRecords(String user, YearMonth month, int count) {
        for (int i = 0; i < count; i++) {
            withGeneratedRecord(user, month);
        }
        return this;
    }

    // генерирует записи одного пользователя в разных месяцах
    public GivenStep withGeneratedRecordsInDifferentMonths(String user, int count) {
        List<YearMonth> months = scenario.dataGenerator.generateRandomMonths(count);

        for (YearMonth month : months) {
            withGeneratedRecord(user, month);
        }

        return this;
    }

    public GivenStep withGeneratedRecordsInDifferentMonths(int count) {
        scenario.generatedUser = scenario.dataGenerator.generateRandomUser();

        return withGeneratedRecordsInDifferentMonths(scenario.generatedUser, count);
    }

    // генерирует случайного пользователя и заданную дату
    public GivenStep withGeneratedRecordAndDate(String date) {
        TransactionRecord record =
                scenario.dataGenerator.generateTransactionRecord(
                        scenario.dataGenerator.generateRandomUser(),
                        date
                );
        return withRecord(record);
    }

    // генерирует заданного пользователя и случайную корректную дату
    public GivenStep withGeneratedRecordAndRandomDate(String user) {
        TransactionRecord record =
                scenario.dataGenerator.generateTransactionRecord(
                        user,
                        scenario.dataGenerator.generateRandomDate().toString()
                );

        return withRecord(record);
    }

    public GivenStep withGeneratedRecords(YearMonth month, int count) {
        scenario.generatedUser = scenario.dataGenerator.generateRandomUser();

        return withGeneratedRecords(scenario.generatedUser, month, count);
    }

    public GivenStep withGeneratedRecordAndAmount(BigDecimal amount) {
        TransactionRecord generatedRecord = scenario.dataGenerator.generateTransactionRecord();

        TransactionRecord record = new TransactionRecord(
                generatedRecord.getUser(),
                generatedRecord.getDate(),
                generatedRecord.getCategory(),
                amount
        );

        return withRecord(record);
    }

    public GivenStep withGeneratedRecordAndEmptyAmount() {
        return withGeneratedRecordAndRawAmount("");
    }

    public GivenStep withGeneratedRecordAndRawAmount(String amount) {
        TransactionRecord record = scenario.dataGenerator.generateTransactionRecord();
        scenario.generatedRecords.add(record);
        scenario.dataGenerator.withRecord(
                record.getUser(),
                record.getDate(),
                record.getCategory(),
                amount
        );

        return this;
    }

    public GivenStep withInvalidDelimiter() {
        scenario.dataGenerator.withInvalidDelimiter();
        return this;
    }

    public WhenStep when() {
        System.out.println("Executing actions..");
        return new WhenStep(scenario);
    }
}
