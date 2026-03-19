package client;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class OrderClient {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    @Step("Создание заказа")
    public ValidatableResponse createOrder(Map<String, Object> ingredients, String accessToken) {
        var spec = given()
                .relaxedHTTPSValidation()
                .contentType(ContentType.JSON);
        if (accessToken != null) {
            spec.header("Authorization", accessToken);
        }
        return spec.body(ingredients)
                .when()
                .post(BASE_URL + "/api/orders")
                .then();
    }

    @Step("Получение заказов пользователя")
    public ValidatableResponse getUserOrders(String accessToken) {
        var spec = given()
                .relaxedHTTPSValidation()
                .contentType(ContentType.JSON);
        if (accessToken != null) {
            spec.header("Authorization", accessToken);
        }
        return spec.when()
                .get(BASE_URL + "/api/orders")
                .then();
    }
}