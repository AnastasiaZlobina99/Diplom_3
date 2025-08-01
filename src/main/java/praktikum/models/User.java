package praktikum.models;

import org.apache.commons.lang3.RandomStringUtils;

public class User {

    private String email;
    private String password;
    private String name;

    private static final int DEFAULT_LENGTH = 10;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }


    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public static User generateRandomUser() {
        String email = RandomStringUtils.randomAlphabetic(DEFAULT_LENGTH).toLowerCase() + "@yandex.ru";
        String password = RandomStringUtils.randomAlphanumeric(DEFAULT_LENGTH);
        String name = RandomStringUtils.randomAlphabetic(DEFAULT_LENGTH);
        return new User(email, password, name);
    }
}
