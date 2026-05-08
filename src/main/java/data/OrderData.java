package data;

import com.github.javafaker.Faker;
import model.Order;

import java.time.LocalDate;
import java.util.List;

public class OrderData {

    private static final Faker FAKER = new Faker();

    public static Order getOrderWithColors(List<String> colors) {
        return Order.builder()
                .firstName(FAKER.name().firstName())
                .lastName(FAKER.name().lastName())
                .address(FAKER.address().streetAddress())
                .metroStation(4)
                .phone("+7 800 355 35 35")
                .rentTime(FAKER.number().numberBetween(1, 7))
                .deliveryDate(LocalDate.now().plusDays(1).toString())
                .comment(FAKER.lorem().sentence())
                .color(colors)
                .build();
    }
}
