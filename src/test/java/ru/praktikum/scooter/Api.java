package ru.praktikum.scooter;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Api {
    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";
    private static final String COURIER = "/api/v1/courier";
    private static final String ORDERS = "/api/v1/orders";

    public Response create(Courier courier) {
        return post(COURIER, courier);
    }

    public Response login(Credentials credentials) {
        return post(COURIER + "/login", credentials);
    }

    public Response orders() {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .get(BASE_URL + ORDERS);
    }

    public Response delete(int id) {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .delete(BASE_URL + COURIER + "/" + id);
    }

    private Response post(String path, Object body) {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body)
                .post(BASE_URL + path);
    }
    public Response createOrder(Order order) {
        return post("/api/v1/orders", order);
    }

}
