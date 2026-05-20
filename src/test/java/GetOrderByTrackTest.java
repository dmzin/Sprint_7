
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import data.OrderData;
import model.Order;
import steps.OrderSteps;

import java.util.Collections;

import static data.Constants.NON_EXISTENT_TRACK;
import static org.hamcrest.Matchers.*;

public class GetOrderByTrackTest {

    private final OrderSteps orderSteps = new OrderSteps();
    private int orderTrack;

    @Before
    public void setUp() {
        Order order = OrderData.getOrderWithColors(Collections.singletonList("BLACK"));
        orderTrack = orderSteps.getTrackFromResponse(
                orderSteps.createOrder(order)
        );
    }

    @Test
    @DisplayName("Успешное получение заказа по треку")
    @Description("По существующему треку возвращается объект заказа")
    public void getOrderByTrackSuccess() {
        orderSteps.getOrderByTrack(orderTrack)
                .then()
                .statusCode(200)
                .body("order", notNullValue())
                .body("order.track", equalTo(orderTrack));
    }

    @Test
    @DisplayName("Получение заказа без трекового номера — ошибка 400")
    @Description("Запрос без параметра t возвращает 400")
    public void getOrderWithoutTrackReturns400() {
        orderSteps.getOrderWithoutTrack()
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("Получение заказа с несуществующим треком — ошибка 404")
    @Description("Запрос с несуществующим треком возвращает 404")
    public void getOrderWithNonExistentTrackReturns404() {
        orderSteps.getOrderByTrack(NON_EXISTENT_TRACK)
                .then()
                .statusCode(404)
                .body("message", equalTo("Заказ не найден"));
    }

    @After
    public void tearDown() {
        if (orderTrack > 0) {
            try {
                orderSteps.cancelOrder(orderTrack);
            } catch (Exception e) {}
        }
    }
}
