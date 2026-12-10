package ru.praktikum.scooter;

import io.restassured.response.Response;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

@RunWith(Parameterized.class)
public class CreateOrderTest {
    @Parameterized.Parameters(name = "Цвет: {0}") public static Collection<Object[]> cases() { return Arrays.asList(new Object[][] {
            {"BLACK", Collections.singletonList("BLACK")}, {"GREY", Collections.singletonList("GREY")},
            {"BLACK и GREY", Arrays.asList("BLACK", "GREY")}, {"поле отсутствует", null}, {"пустой список", Collections.emptyList()}
    }); }
    private final List<String> colors;
    private final Api api = new Api();
    public CreateOrderTest(String name, List<String> colors) { this.colors = colors; }
    @Test public void createsOrder() {
        Map<String,Object> order = Data.order();
        if (colors != null) order.put("color", colors);
        Response response = api.createOrder(order);
        Checks.orderCreated(response);
    }
}
