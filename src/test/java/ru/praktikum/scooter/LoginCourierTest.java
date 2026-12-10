package ru.praktikum.scooter;

import io.qameta.allure.Step;
import java.util.Map;
import org.junit.Test;

public class LoginCourierTest extends CourierFixture {
    @Step("Создать курьера для проверки входа") public void registerCourier() { Checks.created(create(courier)); }
    @Test public void logsIn() { registerCourier(); Checks.loggedIn(api.login(Data.credentials(courier))); }
    @Test public void rejectsMissingLogin() { missing("login"); }
    @Test public void rejectsMissingPassword() {
        Map<String,Object> data = Data.credentials(courier); data.remove("password");
        Checks.statusCode(api.login(data), 504);
    }
    @Test public void rejectsWrongLogin() {
        registerCourier();
        Map<String,Object> data = Data.credentials(courier);
        data.put("login", courier.get("login") + Data.WRONG_LOGIN_SUFFIX);
        Checks.error(api.login(data), 404, Checks.NOT_FOUND);
    }
    @Test public void rejectsWrongPassword() {
        registerCourier();
        Map<String,Object> data = Data.credentials(courier);
        data.put("password", Data.WRONG_PASSWORD);
        Checks.error(api.login(data), 404, Checks.NOT_FOUND);
    }
    @Test public void rejectsUnknownUser() { Checks.error(api.login(Data.credentials(Data.courier())), 404, Checks.NOT_FOUND); }
    private void missing(String field) { Map<String,Object> data = Data.credentials(courier); data.remove(field); Checks.error(api.login(data), 400, Checks.LOGIN_REQUIRED); }
}
