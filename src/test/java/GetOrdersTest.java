
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import steps.OrderSteps;

import static org.hamcrest.Matchers.*;

public class GetOrdersTest {

    private final OrderSteps orderSteps = new OrderSteps();

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверяем, что ответ содержит список заказов (поле orders)")
    public void getOrderListReturnsList() {
        orderSteps.getOrders()
                .then()
                .statusCode(200)
                .body("orders", notNullValue())
                .body("orders", not(empty()));
    }
}
