package ru.praktikum.scooter;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class Api {
    static final String BASE = System.getProperty("scooter.baseUrl", "https://qa-scooter.praktikum-services.ru/api/v1");
    static final String COURIER = "/courier", LOGIN = "/courier/login", ORDERS = "/orders";
    private static final int TIMEOUT_MS = Integer.getInteger("scooter.timeoutMs", 60000);

    private io.restassured.specification.RequestSpecification request() {
        return request(true);
    }

    private io.restassured.specification.RequestSpecification request(boolean attachTraffic) {
        io.restassured.specification.RequestSpecification specification = given()
                .baseUri(BASE)
                .config(RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", TIMEOUT_MS)
                        .setParam("http.socket.timeout", TIMEOUT_MS)))
                .contentType(ContentType.JSON);
        return attachTraffic ? specification.filter(new AllureRestAssured()) : specification;
    }

    @Step("Создать курьера")
    public Response createCourier(Map<String, Object> body) {
        return request().body(body).post(COURIER);
    }

    @Step("Войти под учётной записью курьера")
    public Response login(Map<String, Object> body) {
        return request().body(body).post(LOGIN);
    }

    @Step("Удалить созданного курьера с id {id}")
    public Response deleteCourier(Long id) {
        if (id == null) {
            return null;
        }
        return request().delete(COURIER + "/" + id);
    }

    @Step("Создать заказ")
    public Response createOrder(Map<String, Object> body) {
        return request().body(body).post(ORDERS);
    }

    @Step("Получить первую страницу заказов")
    public Response orders() {
        return request(false).queryParam("limit", 1).queryParam("page", 0).get(ORDERS);
    }
}
