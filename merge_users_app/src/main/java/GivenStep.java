import data.LoginNameMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class GivenStep {
    private final TestScenario scenario;

    GivenStep(TestScenario scenario) {
        this.scenario = scenario;
    }

    // создание users.txt
    public GivenStep generateUsersTxtFile(int num) {
        scenario.dataGenerator.createUsersTxtFile(num);
        return this;
    }

    public GivenStep withUsers(String... usernames) {
        scenario.dataGenerator.withUsers(usernames);
        return this;
    }

    // два вхождения одного и того же сгенерированного пользователя
    public GivenStep withGeneratedUser(int userNumber) {
        scenario.dataGenerator.appendUser(getGeneratedUser(userNumber));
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

    // создание users.json: логин → имя
    public GivenStep withUsersJson(LoginNameMap... users) {
        scenario.dataGenerator.createUsersJsonFile(users);
        return this;
    }

    public GivenStep withGeneratedUsersJson(int... userNumbers) {
        LoginNameMap[] users = new LoginNameMap[userNumbers.length];

        for (int i = 0; i < userNumbers.length; i++) {
            String login = getGeneratedUser(userNumbers[i]);
            String name = scenario.dataGenerator.generateRandomName();

            users[i] = new LoginNameMap(login, name);
        }

        return withUsersJson(users);
    }

    // для пользователя, который присутствует только в JSON
    public GivenStep withGeneratedUsersJsonAndUnmatchedUser(int userNumber) {
        String login = getGeneratedUser(userNumber);
        String name = scenario.dataGenerator.generateRandomName();

        LoginNameMap matchedUser = new LoginNameMap(login, name);

        String unmatchedLogin = scenario.dataGenerator.generateRandomUser();
        String unmatchedName = scenario.dataGenerator.generateRandomName();

        LoginNameMap unmatchedUser = new LoginNameMap(unmatchedLogin, unmatchedName);

        return withUsersJson(matchedUser, unmatchedUser);
    }

    // для создания JSON с пользователем, который не совпадает с указанным сгенерированным пользователем
    public GivenStep withGeneratedUnmatchedUsersJson(int userNumber) {
        String unmatchedLogin = scenario.dataGenerator.generateRandomUser();
        String unmatchedName = scenario.dataGenerator.generateRandomName();

        return withUsersJson(new LoginNameMap(unmatchedLogin, unmatchedName)
        );
    }

    public GivenStep withInvalidUsersJson() {
        scenario.dataGenerator.createInvalidUsersJsonFile();
        return this;
    }

    // создание users.csv: логин, email
    public GivenStep generateUsersCsvFile(int num) {
        scenario.dataGenerator.createUsersCsvFile(num);
        return this;
    }

    public GivenStep withEmailRecord(String login, String email) {
        scenario.dataGenerator.withEmailRecord(login, email);
        return this;
    }

    public GivenStep withGeneratedEmailRecord(int userNumber) {
        String login = getGeneratedUser(userNumber);
        String email = scenario.dataGenerator.generateRandomEmail();
        return withEmailRecord(login, email);
    }

    public GivenStep withGeneratedEmailRecord(int userNumber, String email) {
        String login = getGeneratedUser(userNumber);
        return withEmailRecord(login, email);
    }

    public GivenStep withGeneratedEmailRecordAndMissingLogin() {
        String email = scenario.dataGenerator.generateRandomEmail();
        return withEmailRecord("", email);
    }

    // генерация email для нескольких пользователей
    public GivenStep withGeneratedEmailRecords(int... userNumbers) {
        Map<String, String> emailRecords = new LinkedHashMap<>();

        for (int userNumber : userNumbers) {
            String login = getGeneratedUser(userNumber);
            String email = scenario.dataGenerator.generateRandomEmail();

            emailRecords.put(login, email);
        }

        return withEmailRecords(emailRecords);
    }

    // записывает email другого пользователя в users.csv
    public GivenStep withGeneratedEmailRecordForUnmatchedUser() {
        String login;

        do {
            login = scenario.dataGenerator.generateRandomUser();
        } while (scenario.generatedUsers.contains(login));

        String email = scenario.dataGenerator.generateRandomEmail();

        return withEmailRecord(login, email);
    }

    public GivenStep withEmailRecords(Map<String, String> emailRecords) {
        scenario.dataGenerator.withEmailRecords(emailRecords);
        return this;
    }

    public GivenStep withGeneratedInvalidCsvDelimiter(int userNumber) {
        String login = getGeneratedUser(userNumber);
        String email = scenario.dataGenerator.generateRandomEmail();
        scenario.dataGenerator.withInvalidDelimiter(login, email);
        return this;
    }

    public GivenStep withGeneratedEmailAndJsonRecordForUnlistedUser() {
        String login = scenario.dataGenerator.generateRandomUser();
        String email = scenario.dataGenerator.generateRandomEmail();
        String name = scenario.dataGenerator.generateRandomName();

        withEmailRecord(login, email);
        return withUsersJson(new LoginNameMap(login, name));
    }

    public WhenStep when() {
        System.out.println("Executing actions..");
        return new WhenStep(scenario);
    }

    private String getGeneratedUser(int userNumber) {
        return scenario.generatedUsers.get(userNumber - 1);
    }
}