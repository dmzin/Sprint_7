
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import data.CourierData;
import model.Courier;
import model.CourierCredentials;
import steps.CourierSteps;

import static data.Constants.NON_EXISTENT_ID;
import static org.hamcrest.Matchers.equalTo;

public class DeleteCourierTest {

    private final CourierSteps courierSteps = new CourierSteps();
    private Courier courier;
    private int courierId;
    private boolean deletedInTest = false;

    @Before
    public void setUp() {
        courier = CourierData.getRandomCourier();
        courierSteps.createCourier(courier);
        CourierCredentials credentials = CourierData.getCredentials(courier);
        courierId = courierSteps.getCourierId(credentials);
    }

    @Test
    @DisplayName("Успешное удаление курьера")
    @Description("Удаление существующего курьера возвращает 200 и ok: true")
    public void deleteCourierSuccess() {
        courierSteps.deleteCourier(courierId)
                .then()
                .statusCode(200)
                .body("ok", equalTo(true));

        deletedInTest = true;
    }

    @Test
    @DisplayName("Удаление курьера с несуществующим ID — ошибка 404")
    @Description("Если передать несуществующий id, возвращается 404")
    public void deleteCourierWithNonExistentIdReturns404() {
        courierSteps.deleteCourier(NON_EXISTENT_ID)
                .then()
                .statusCode(404)
                .body("message", equalTo("Курьера с таким id нет."));
    }

    @Test
    @DisplayName("Удаление курьера без ID — ошибка 404")
    @Description("Если не передать id, возвращается ошибка")
    public void deleteCourierWithoutIdReturns404() {
        courierSteps.deleteCourierWithoutId()
                .then()
                .statusCode(404);
    }

    @After
    public void tearDown() {
        if (!deletedInTest) {
            try {
                courierSteps.deleteCourier(courierId);
            } catch (Exception e) {}
        }
    }
}
