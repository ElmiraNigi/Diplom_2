package client;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import model.User;
import static io.restassured.RestAssured.given;

public class UserClient {

    // Добавил слеш в конце после /auth/
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    @Step("Создание пользователя")
    public ValidatableResponse create(User user) {
        return given()
                .relaxedHTTPSValidation()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(BASE_URL + "/api/auth/register")
                .then();
    }

    @Step("Логин пользователя")
    public ValidatableResponse login(User user) {
        return given()
                .relaxedHTTPSValidation()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(BASE_URL + "/api/auth/login")
                .then();
    }

    @Step("Изменение данных пользователя")
    public ValidatableResponse update(User user, String accessToken) {
        var spec = given()
                .relaxedHTTPSValidation()
                .contentType(ContentType.JSON);
        if (accessToken != null) {
            spec.header("Authorization", accessToken);
        }
        return spec.body(user)
                .when()
                .patch(BASE_URL + "/api/auth/user")
                .then();
    }

    @Step("Удаление пользователя")
    public ValidatableResponse delete(String accessToken) {
        return given()
                .relaxedHTTPSValidation()
                .header("Authorization", accessToken)
                .when()
                .delete(BASE_URL + "/api/auth/user")
                .then();
    }
}