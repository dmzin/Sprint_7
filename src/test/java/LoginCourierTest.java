
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import data.CourierData;
import model.Courier;
import model.CourierCredentials;
import steps.CourierSteps;

import static org.hamcrest.Matchers.*;

public class LoginCourierTest {

    private final CourierSteps courierSteps = new CourierSteps();
    private Courier courier;

    @Before
    public void setUp() {
        courier = CourierData.getRandomCourier();
        courierSteps.createCourier(courier);
    }

    @Test
    @DisplayName("Успешная авторизация курьера")
    @Description("При верных логине и пароле возвращается 200 и id")
    public void loginCourierSuccess() {
        CourierCredentials credentials = CourierData.getCredentials(courier);

        courierSteps.loginCourier(credentials)
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Авторизация без логина — ошибка 400")
    @Description("Если не передать логин, возвращается 400")
    public void loginWithoutLoginReturns400() {
        CourierCredentials credentials = new CourierCredentials(null, courier.getPassword());

        courierSteps.loginCourier(credentials)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация без пароля — ошибка 400")
    @Description("Если не передать пароль, возвращается 400")
    public void loginWithoutPasswordReturns400() {
        CourierCredentials credentials = new CourierCredentials(courier.getLogin(), null);

        courierSteps.loginCourier(credentials)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация с неверным паролем — ошибка 404")
    @Description("При неверном пароле возвращается 404")
    public void loginWithWrongPasswordReturns404() {
        CourierCredentials credentials = new CourierCredentials(courier.getLogin(), "wrong_password_xyz");

        courierSteps.loginCourier(credentials)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Авторизация с неверным логином — ошибка 404")
    @Description("При неверном логине возвращается 404")
    public void loginWithWrongLoginReturns404() {
        CourierCredentials credentials = new CourierCredentials("nonexistent_user_xyz", courier.getPassword());

        courierSteps.loginCourier(credentials)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Авторизация несуществующего пользователя — ошибка 404")
    @Description("Если пользователя нет в системе, возвращается 404")
    public void loginNonExistentUserReturns404() {
        CourierCredentials nonExistent = CourierData.getNonExistentCredentials();

        courierSteps.loginCourier(nonExistent)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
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
