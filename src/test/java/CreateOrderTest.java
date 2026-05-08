
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import data.OrderData;
import model.Order;
import steps.OrderSteps;

import java.util.List;

import static org.hamcrest.Matchers.*;

@RunWith(Parameterized.class)
public class CreateOrderTest {

    private final OrderSteps orderSteps = new OrderSteps();

    private final List<String> colors;

    private int track;

    public CreateOrderTest(List<String> colors) {
        this.colors = colors;
    }

    @Parameterized.Parameters(name = "Цвет: {0}")
    public static Object[][] data() {
        return new Object[][]{
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of("BLACK", "GREY")},
                {null},
        };
    }

    @Test
    @DisplayName("Создание заказа с разными вариантами цветов")
    @Description("Проверяем, что заказ создаётся и в ответе есть track")
    public void createOrderWithDifferentColorsReturnsTrack() {
        Order order = OrderData.getOrderWithColors(colors);

        track = orderSteps.createOrder(order)
                .then()
                .statusCode(201)
                .body("track", notNullValue())
                .extract()
                .path("track");
    }

    @After
    public void tearDown() {
        if (track > 0) {
            try {
                orderSteps.cancelOrder(track);
            } catch (Exception e) {}
        }
    }
}
