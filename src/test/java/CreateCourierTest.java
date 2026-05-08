
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import data.CourierData;
import model.Courier;
import model.CourierCredentials;
import steps.CourierSteps;

import static org.hamcrest.Matchers.equalTo;

public class CreateCourierTest {

    private final CourierSteps courierSteps = new CourierSteps();
    private Courier courier;

    @Before
    public void setUp() {
        courier = CourierData.getRandomCourier();
    }

    @Test
    @DisplayName("Создание курьера — успешный запрос")
    @Description("Проверяем, что курьер создаётся и возвращается код 201 и ok: true")
    public void createCourierSuccess() {
        courierSteps.createCourier(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    @Description("При попытке создать курьера с уже существующим логином возвращается 409")
    public void createDuplicateCourierReturns409() {
        courierSteps.createCourier(courier);

        courierSteps.createCourier(courier)
                .then()
                .statusCode(409)
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Test
    @DisplayName("Создание курьера без логина — ошибка 400")
    @Description("Если не передать логин, ответ должен быть 400")
    public void createCourierWithoutLoginReturns400() {
        Courier noLogin = CourierData.getCourierWithoutLogin();

        courierSteps.createCourier(noLogin)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Создание курьера без пароля — ошибка 400")
    @Description("Если не передать пароль, ответ должен быть 400")
    public void createCourierWithoutPasswordReturns400() {
        Courier noPassword = CourierData.getCourierWithoutPassword();

        courierSteps.createCourier(noPassword)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Создание курьера без firstName — успешно")
    @Description("firstName не обязателен, курьер должен создаться с кодом 201")
    public void createCourierWithoutFirstNameSuccess() {
        courier = CourierData.getCourierWithoutFirstName();

        courierSteps.createCourier(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @After
    public void tearDown() {
        try {
            CourierCredentials credentials = CourierData.getCredentials(courier);
            int id = courierSteps.getCourierId(credentials);
            courierSteps.deleteCourier(id);
        } catch (Exception e) {}
    }
}
