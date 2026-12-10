package ru.praktikum.scooter;

import io.restassured.response.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.After;

public abstract class CourierFixture {
    protected final Api api = new Api();
    protected final Map<String, Object> courier = Data.courier();
    private final List<Map<String, Object>> createdCredentials = new ArrayList<>();

    protected Response create(Map<String, Object> body) {
        Response response = api.createCourier(body);
        if (response.statusCode() == 201 && body.get("login") != null && body.get("password") != null) {
            Map<String, Object> credentials = Data.credentials(body);
            if (!createdCredentials.contains(credentials)) {
                createdCredentials.add(credentials);
            }
        }
        return response;
    }

    @After
    public void cleanupCourier() {
        for (Map<String, Object> credentials : createdCredentials) {
            Response login = api.login(credentials);
            if (login.statusCode() == 200) {
                // ИСПРАВЛЕНИЕ: безопасное получение Long из ответа
                Object idObject = login.path("id");
                if (idObject instanceof Number) {
                    Long id = ((Number) idObject).longValue();
                    api.deleteCourier(id);
                }
            }
        }
    }
}
