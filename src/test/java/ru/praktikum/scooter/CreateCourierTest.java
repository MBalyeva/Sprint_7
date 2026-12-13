package ru.praktikum.scooter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_CONFLICT;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.Matchers.is;

public class CreateCourierTest extends CourierFixture {

    @Test
    @DisplayName("Курьера можно создать")
    public void courierCanBeCreated() {
        Courier courier = Data.courier();
        registerForCleanup(courier);
        api.create(courier)
                .then()
                .statusCode(SC_CREATED)
                .body("ok", is(true));
    }

    @Test
    @DisplayName("Нельзя создать дубликат курьера")
    public void rejectsDuplicate() {
        Courier courier = Data.courier();
        registerForCleanup(courier);
        api.create(courier);
        api.create(courier)
                .then()
                .statusCode(SC_CONFLICT);
    }

    @Test
    @DisplayName("Нельзя создать курьера без логина")
    public void rejectsMissingLogin() {
        api.create(new Courier(null, Data.PASSWORD, Data.FIRST_NAME))
                .then()
                .statusCode(SC_BAD_REQUEST);
    }

    @Test
    @DisplayName("Нельзя создать курьера без пароля")
    public void rejectsMissingPassword() {
        api.create(new Courier(Data.courier().getLogin(), null, Data.FIRST_NAME))
                .then()
                .statusCode(SC_BAD_REQUEST);
    }

    @Test
    @DisplayName("Курьер без имени создаётся успешно")
    public void courierWithoutFirstNameCanBeCreated() {
        Courier courier = new Courier(Data.courier().getLogin(), Data.PASSWORD, null);
        registerForCleanup(courier);
        api.create(courier)
                .then()
                .statusCode(SC_CREATED)
                .body("ok", is(true));
    }
}
