package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Courier;
import model.CourierCredentials;

import static io.restassured.RestAssured.given;
import static data.Constants.*;

public class CourierSteps {

    @Step("Создать курьера")
    public Response createCourier(Courier courier) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(courier)
                .when()
                .post(COURIER_PATH);
    }

    @Step("Авторизоваться как курьер")
    public Response loginCourier(CourierCredentials credentials) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(credentials)
                .when()
                .post(COURIER_LOGIN_PATH);
    }

    @Step("Получить ID курьера по учётным данным")
    public int getCourierId(CourierCredentials credentials) {
        return loginCourier(credentials)
                .then()
                .extract()
                .path("id");
    }

    @Step("Удалить курьера по ID")
    public Response deleteCourier(int id) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .when()
                .delete(COURIER_PATH + "/" + id);
    }

    @Step("Удалить курьера без ID")
    public Response deleteCourierWithoutId() {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .when()
                .delete(COURIER_PATH + "/");
    }
}
