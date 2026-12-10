package ru.praktikum.scooter;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.notNullValue;

public class Checks {
    static final String CREATE_REQUIRED = "Недостаточно данных для создания учетной записи";
    static final String LOGIN_REQUIRED = "Недостаточно данных для входа";
    static final String DUPLICATE = "Этот логин уже используется";
    static final String NOT_FOUND = "Учетная запись не найдена";

    @Step("Проверить код {status} и сообщение об ошибке")
    public static void error(Response response, int status, String messagePart) {
        response.then().statusCode(status).body("message", containsString(messagePart));
    }

    @Step("Проверить код ответа {status}")
    public static void statusCode(Response response, int status) {
        response.then().statusCode(status);
    }

    @Step("Проверить успешное создание курьера")
    public static void created(Response response) {
        response.then().statusCode(201).body("ok", equalTo(true));
    }

    @Step("Проверить успешный вход и id")
    public static void loggedIn(Response response) {
        response.then().statusCode(200).body("id", instanceOf(Number.class)).body("id", greaterThan(0));
    }

    @Step("Проверить успешное создание заказа и номер")
    public static void orderCreated(Response response) {
        response.then().statusCode(201).body("track", instanceOf(Number.class)).body("track", greaterThan(0));
    }

    @Step("Проверить список заказов")
    public static void orders(Response response) {
        response.then().statusCode(200).body("orders", instanceOf(java.util.List.class));
    }

    @Step("Проверить успешное удаление")
    public static void deleted(Response response) {
        response.then().statusCode(200).body("ok", equalTo(true));
    }
}
