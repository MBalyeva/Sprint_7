package ru.praktikum.scooter;

import org.junit.Test;

public class GetOrdersTest {
    private final Api api = new Api();
    @Test public void returnsOrdersList() { Checks.orders(api.orders()); }
}
