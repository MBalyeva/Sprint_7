package ru.praktikum.scooter;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.notNullValue;

public class LoginCourierTest {

    private static final Api api = new Api();
    private static Courier courier;

    @BeforeAll
    public static void registerCourier() {
        courier = Data.courier();
        Checks.created(api.create(courier));
    }

    @AfterAll
    public static void deleteCourier() {
        Response login = api.login(Data.credentials(courier));
        Integer id = login.jsonPath().getInt("id");
        if (id != null && id > 0) {
            api.delete(id);
        }
    }

    @Test
    @DisplayName("Курьер может войти")
    public void login() {
        api.login(Data.credentials(courier))
                .then()
                .statusCode(SC_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Логин без логина отклоняется")
    public void rejectsMissingLogin() {
        Checks.error(
                api.login(new Credentials(null, Data.PASSWORD)),
                SC_BAD_REQUEST,
                "Недостаточно данных для входа"
        );
    }

    @Test
    @DisplayName("Логин без пароля отклоняется")
    public void rejectsMissingPassword() {
        Checks.error(
                api.login(new Credentials(courier.getLogin(), "")),
                SC_BAD_REQUEST,
                "Недостаточно данных для входа"
        );
    }

    @Test
    @DisplayName("Логин с несуществующим логином отклоняется")
    public void rejectsWrongLogin() {
        Checks.error(
                api.login(new Credentials("nonexistent_" + System.currentTimeMillis(), Data.PASSWORD)),
                SC_NOT_FOUND,
                "Учетная запись не найдена"
        );
    }

    @Test
    @DisplayName("Логин с неверным паролем отклоняется")
    public void rejectsWrongPassword() {
        Checks.error(
                api.login(new Credentials(courier.getLogin(), Data.WRONG_PASSWORD)),
                SC_NOT_FOUND,
                "Учетная запись не найдена"
        );
    }
}
