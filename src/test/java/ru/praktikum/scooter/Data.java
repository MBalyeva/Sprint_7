package ru.praktikum.scooter;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

public class Data {
    static final String PASSWORD = "TestPassword123", FIRST_NAME = "Test";
    static final String DIFFERENT_PASSWORD = "DifferentPassword123", OTHER_FIRST_NAME = "Other";
    static final String WRONG_PASSWORD = "WrongPassword123", WRONG_LOGIN_SUFFIX = "x";
    public static Map<String, Object> courier() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("login", "test_" + UUID.randomUUID().toString().replace("-", ""));
        data.put("password", PASSWORD); data.put("firstName", FIRST_NAME); return data;
    }
    public static Map<String, Object> credentials(Map<String, Object> courier) {
        Map<String, Object> data = new LinkedHashMap<>(); data.put("login", courier.get("login")); data.put("password", courier.get("password")); return data;
    }
    public static Map<String, Object> order() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("firstName", "Test"); data.put("lastName", "Test"); data.put("address", "Test street 1");
        data.put("metroStation", 4); data.put("phone", "+78003553535"); data.put("rentTime", 1);
        data.put("deliveryDate", LocalDate.now().plusDays(7).toString()); data.put("comment", "API test"); return data;
    }
}
