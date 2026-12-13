package ru.praktikum.scooter;

import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class CreateOrderTest {

    private final Api api = new Api();

    public static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("BLACK", Collections.singletonList("BLACK")),
                Arguments.of("GREY", Collections.singletonList("GREY")),
                Arguments.of("BLACK и GREY", Arrays.asList("BLACK", "GREY")),
                Arguments.of("поле отсутствует", null),
                Arguments.of("пустой список", Collections.emptyList())
        );
    }

    @ParameterizedTest(name = "Цвет: {0}")
    @MethodSource("cases")
    @DisplayName("Заказ можно создать")
    public void createsOrder(String name, List<String> colors) {
        Response response = api.createOrder(Data.order(colors));
        Checks.orderCreated(response);
    }
}
