package ru.praktikum.scooter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GetOrdersTest extends CourierFixture {

    private final Api api = new Api();

    @Test
    @DisplayName("Список заказов возвращается")
    public void returnsOrdersList() {
        Checks.orders(api.orders());
    }
}
