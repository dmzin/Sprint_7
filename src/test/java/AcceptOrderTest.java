
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import data.CourierData;
import data.OrderData;
import model.Courier;
import model.Order;
import steps.CourierSteps;
import steps.OrderSteps;

import java.util.Collections;

import static data.Constants.NON_EXISTENT_ID;
import static org.hamcrest.Matchers.equalTo;

public class AcceptOrderTest {

    private final CourierSteps courierSteps = new CourierSteps();
    private final OrderSteps orderSteps = new OrderSteps();

    private Courier courier;
    private int courierId;
    private int orderTrack;
    private int orderId;

    @Before
    public void setUp() {
        courier = CourierData.getRandomCourier();
        courierSteps.createCourier(courier);
        courierId = courierSteps.getCourierId(CourierData.getCredentials(courier));

        Order order = OrderData.getOrderWithColors(Collections.singletonList("BLACK"));
        orderTrack = orderSteps.getTrackFromResponse(
                orderSteps.createOrder(order)
        );

        orderId = orderSteps.getOrderByTrack(orderTrack)
                .then()
                .extract()
                .path("order.id");
    }

    @Test
    @DisplayName("Успешное принятие заказа")
    @Description("При верных orderId и courierId возвращается 200 и ok: true")
    public void acceptOrderSuccess() {
        orderSteps.acceptOrder(orderId, courierId)
                .then()
                .statusCode(200)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Принять заказ без courierId — ошибка 400")
    @Description("Если не передать courierId, возвращается 400")
    public void acceptOrderWithoutCourierIdReturns400() {
        orderSteps.acceptOrderWithoutCourierId(orderId)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("Принять заказ с несуществующим courierId — ошибка 404")
    @Description("Если передать несуществующий courierId, возвращается 404")
    public void acceptOrderWithNonExistentCourierIdReturns404() {
        orderSteps.acceptOrder(orderId, NON_EXISTENT_ID)
                .then()
                .statusCode(404)
                .body("message", equalTo("Курьера с таким id не существует"));
    }

    @Test
    @DisplayName("Принять заказ без orderId — ошибка 404")
    @Description("Если не передать orderId, возвращается 404")
    public void acceptOrderWithoutOrderIdReturns404() {
        orderSteps.acceptOrderWithoutOrderId(courierId)
                .then()
                .statusCode(404);
    }

    @Test
    @DisplayName("Принять заказ с несуществующим orderId — ошибка 404")
    @Description("Если передать несуществующий orderId, возвращается 404")
    public void acceptOrderWithNonExistentOrderIdReturns404() {
        orderSteps.acceptOrder(NON_EXISTENT_ID, courierId)
                .then()
                .statusCode(404)
                .body("message", equalTo("Заказа с таким id не существует"));
    }

    @After
    public void tearDown() {
        try {
            courierSteps.deleteCourier(courierId);
        } catch (Exception e) {}
    }
}
