package ru.praktikum.scooter;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class Checks {

    @Step("Проверить успешное создание курьера")
    public static void created(Response response) {
        response.then().statusCode(SC_CREATED).body("ok", equalTo(true));
    }

    @Step("Проверить, что логин уже занят")
    public static void conflict(Response response) {
        response.then().statusCode(SC_CONFLICT);
    }

    @Step("Проверить ошибку запроса")
    public static void badRequest(Response response) {
        response.then().statusCode(SC_BAD_REQUEST);
    }

    @Step("Проверить успешный вход курьера")
    public static void loggedIn(Response response) {
        response.then().statusCode(SC_OK).body("id", notNullValue());
    }

    @Step("Проверить код ответа {expected}")
    public static void statusCode(Response response, int expected) {
        response.then().statusCode(expected);
    }

    @Step("Проверить ошибку: код {expectedCode}, сообщение \"{expectedMessage}\"")
    public static void error(Response response, int expectedCode, String expectedMessage) {
        response.then()
                .statusCode(expectedCode)
                .body("message", equalTo(expectedMessage));
    }

    @Step("Проверить, что список заказов возвращается")
    public static void orders(Response response) {
        response.then().statusCode(SC_OK).body("orders", notNullValue());
    }

    @Step("Проверить успешное создание заказа")
    public static void orderCreated(Response response) {
        response.then().statusCode(SC_CREATED).body("track", notNullValue());
    }
}
