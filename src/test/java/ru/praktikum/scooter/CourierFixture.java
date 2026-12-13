package ru.praktikum.scooter;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;

public class CourierFixture {

    protected final Api api = new Api();
    private Courier courier;

    protected void registerForCleanup(Courier courier) {
        this.courier = courier;
    }

    @AfterEach
    public void deleteCourier() {
        if (courier == null) {
            return;
        }
        Response login = api.login(Data.credentials(courier));
        int id = login.jsonPath().getInt("id");
        if (id > 0) {
            api.delete(id);
        }
    }
}
