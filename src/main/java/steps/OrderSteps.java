package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Order;

import static io.restassured.RestAssured.given;
import static data.Constants.*;

public class OrderSteps {

    @Step("Создать заказ")
    public Response createOrder(Order order) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Получить список заказов")
    public Response getOrders() {
        return given()
                .baseUri(BASE_URL)
                .when()
                .get(ORDERS_PATH);
    }

    @Step("Принять заказ: orderId={orderId}, courierId={courierId}")
    public Response acceptOrder(int orderId, int courierId) {
        return given()
                .baseUri(BASE_URL)
                .queryParam("courierId", courierId)
                .when()
                .put(ORDERS_ACCEPT_PATH + orderId);
    }

    @Step("Принять заказ без courierId: orderId={orderId}")
    public Response acceptOrderWithoutCourierId(int orderId) {
        return given()
                .baseUri(BASE_URL)
                .when()
                .put(ORDERS_ACCEPT_PATH + orderId);
    }

    @Step("Принять заказ без orderId: courierId={courierId}")
    public Response acceptOrderWithoutOrderId(int courierId) {
        return given()
                .baseUri(BASE_URL)
                .queryParam("courierId", courierId)
                .when()
                .put(ORDERS_ACCEPT_PATH);
    }

    @Step("Получить заказ по треку: track={track}")
    public Response getOrderByTrack(int track) {
        return given()
                .baseUri(BASE_URL)
                .queryParam("t", track)
                .when()
                .get(ORDERS_TRACK_PATH);
    }

    @Step("Получить заказ без трекового номера")
    public Response getOrderWithoutTrack() {
        return given()
                .baseUri(BASE_URL)
                .when()
                .get(ORDERS_TRACK_PATH);
    }

    @Step("Получить трек из ответа на создание заказа")
    public int getTrackFromResponse(Response response) {
        return response
                .then()
                .extract()
                .path("track");
    }

    @Step("Отменить заказ по треку: track={track}")
    public Response cancelOrder(int track) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body("{\"track\":" + track + "}")
                .when()
                .put(ORDERS_CANCEL_PATH);
    }
}
