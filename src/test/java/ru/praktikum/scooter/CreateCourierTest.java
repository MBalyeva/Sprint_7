package ru.praktikum.scooter;

import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.Test;

public class CreateCourierTest extends CourierFixture {
    @Test public void createsCourier() { Checks.created(create(courier)); }
    @Test public void rejectsExactDuplicate() { Checks.created(create(courier)); Checks.error(create(courier), 409, Checks.DUPLICATE); }
    @Test public void rejectsExistingLogin() {
        Checks.created(create(courier)); Map<String,Object> other = new LinkedHashMap<>(courier);
        other.put("password", Data.DIFFERENT_PASSWORD); other.put("firstName", Data.OTHER_FIRST_NAME);
        Checks.error(create(other), 409, Checks.DUPLICATE);
    }
    @Test public void rejectsMissingLogin() { missing("login"); }
    @Test public void rejectsMissingPassword() { missing("password"); }
    @Test public void createsCourierWithoutFirstName() {
        Map<String,Object> data = new LinkedHashMap<>(courier); data.remove("firstName");
        Checks.created(create(data));
    }
    private void missing(String field) { Map<String,Object> data = new LinkedHashMap<>(courier); data.remove(field); Checks.error(create(data), 400, Checks.CREATE_REQUIRED); }
}
