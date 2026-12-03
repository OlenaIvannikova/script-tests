import java.time.LocalDate;
import java.util.Arrays;

public class GivenStep {

    private final TestScenario scenario;

    GivenStep(TestScenario scenario) {
        this.scenario = scenario;
    }

    // создание users.txt
    public GivenStep generateUsersFile(int num) {
        scenario.dataGenerator.createUsersFile(num);
        return this;
    }

    public GivenStep withUsers(String... usernames) {
        scenario.dataGenerator.withUsers(usernames);
        return this;
    }

    public GivenStep withGeneratedUsers(int count) {
        String[] users = new String[count];

        for (int i = 0; i < count; i++) {
            users[i] = scenario.dataGenerator.generateRandomUser();
            scenario.generatedUsers.add(users[i]);
        }

        return withUsers(users);
    }

    // создание logins.csv
    public GivenStep generateLoginsFile(int num) {
        scenario.dataGenerator.createLoginsFile(num);
        return this;
    }

    public GivenStep withLoginRecord(String login, LocalDate lastLogin) {
        scenario.dataGenerator.withLoginRecord(login, lastLogin);
        return this;
    }

    public GivenStep withLoginRecord(String login, String lastLogin) {
        scenario.dataGenerator.withLoginRecord(login, lastLogin);
        return this;
    }

    // Свежая дата для сгенерированного пользователя из users.txt
    public GivenStep withGeneratedLoginRecord(int userNumber) {
        return withGeneratedLoginRecord(
                userNumber,
                scenario.dataGenerator.generateRecentLoginDate()
        );
    }

    // Свежая дата для случайного пользователя, не обязательно из users.txt
    public GivenStep withGeneratedLoginRecord() {
        String user = scenario.dataGenerator.generateRandomUser();
        LocalDate loginDate = scenario.dataGenerator.generateRecentLoginDate();
        return withLoginRecord(user, loginDate);
    }

    // Отсутствующий логин
    public GivenStep withGeneratedLoginRecordAndMissingUser() {
        LocalDate loginDate = scenario.dataGenerator.generateRecentLoginDate();
        return withLoginRecord("", loginDate);
    }

    // Дата старше 30 дней
    public GivenStep withGeneratedOldLoginRecord(int userNumber) {
        return withGeneratedLoginRecord(
                userNumber,
                scenario.dataGenerator.generateOldLoginDate()
        );
    }

    // Дата ровно 30 дней назад
    public GivenStep withGeneratedLoginRecordExactly30DaysAgo(int userNumber) {
        return withGeneratedLoginRecord(
                userNumber,
                scenario.dataGenerator.generateLoginDateExactly30DaysAgo()
        );
    }

    // Некорректная дата
    public GivenStep withGeneratedLoginRecordAndInvalidDate() {
        String user = scenario.dataGenerator.generateRandomUser();
        return withLoginRecord(user, "invalid-date");
    }

    // Отсутствующая дата
    public GivenStep withGeneratedLoginRecordAndMissingDate() {
        String user = scenario.dataGenerator.generateRandomUser();
        return withLoginRecord(user, "");
    }

    public GivenStep withInvalidCsvDelimiter(int userNumber) {
        String user = getGeneratedUser(userNumber);
        LocalDate loginDate = scenario.dataGenerator.generateRecentLoginDate();
        scenario.dataGenerator.withInvalidDelimiter(user, loginDate);
        return this;
    }

    private GivenStep withGeneratedLoginRecord(int userNumber, LocalDate loginDate) {
        String user = getGeneratedUser(userNumber);
        return withLoginRecord(user, loginDate);
    }

    // Получение пользователя по его порядковому номеру (нумерация с 1)
    private String getGeneratedUser(int userNumber) {
        return scenario.generatedUsers.get(userNumber - 1);
    }

    // создание banned.json
    public GivenStep withBannedUsers(String... usernames) {
        scenario.dataGenerator.createBannedFile(usernames);
        return this;
    }

    public GivenStep withGeneratedBannedUsers(int... userNumbers) {
        String[] users = Arrays.stream(userNumbers)
                .mapToObj(number -> getGeneratedUser(number))
                .toArray(String[]::new);

        return withBannedUsers(users);
    }

    public GivenStep withInvalidBannedJson() {
        scenario.dataGenerator.createInvalidBannedFile();
        return this;
    }

    public WhenStep when() {
        System.out.println("Executing actions..");
        return new WhenStep(scenario);
    }
}