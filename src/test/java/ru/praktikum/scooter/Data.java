package ru.praktikum.scooter;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class Data {
    public static final String PASSWORD = "TestPassword123";
    public static final String FIRST_NAME = "Test";
    public static final String DIFFERENT_PASSWORD = "DifferentPassword123";
    public static final String OTHER_FIRST_NAME = "Other";
    public static final String WRONG_PASSWORD = "WrongPassword123";

    public static Courier courier() {
        String login = "test_" + UUID.randomUUID().toString().replace("-", "");
        return new Courier(login, PASSWORD, FIRST_NAME);
    }

    public static Credentials credentials(Courier courier) {
        return new Credentials(courier.getLogin(), courier.getPassword());
    }

    public static Order order(List<String> colors) {
        return new Order("Test", "Test", "Test street 1", 4,
                "+78003553535", 1, LocalDate.now().plusDays(7).toString(), "API test", colors);
    }

    public static Order order() {
        return order(null);
    }
}
