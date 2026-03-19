package praktikum.model;

import java.util.Random;

public class User {
    private String email;
    private String password;
    private String name;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    // Тот самый метод-генератор
    public static User getRandomUser() {
        String randomSuffix = String.valueOf(new Random().nextInt(9999));
        return new User(
                "test_user_" + randomSuffix + "@yandex.ru",
                "pass" + randomSuffix,
                "User" + randomSuffix
        );
    }

    // Геттеры и сеттеры (обязательно оставь их для RestAssured)
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}