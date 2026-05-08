package data;

import com.github.javafaker.Faker;
import model.Courier;
import model.CourierCredentials;

public class CourierData {

    private static final Faker FAKER = new Faker();

    // Курьер со всеми полями
    public static Courier getRandomCourier() {
        return new Courier(
                FAKER.name().username(),
                FAKER.internet().password(),
                FAKER.name().firstName()
        );
    }

    // Курьер без firstName (только обязательные поля)
    public static Courier getCourierWithoutFirstName() {
        return new Courier(
                FAKER.name().username(),
                FAKER.internet().password(),
                null
        );
    }

    // Курьер без логина
    public static Courier getCourierWithoutLogin() {
        return new Courier(
                null,
                FAKER.internet().password(),
                FAKER.name().firstName()
        );
    }

    // Курьер без пароля
    public static Courier getCourierWithoutPassword() {
        return new Courier(
                FAKER.name().username(),
                null,
                FAKER.name().firstName()
        );
    }

    // Учётные данные для логина из объекта Courier
    public static CourierCredentials getCredentials(Courier courier) {
        return new CourierCredentials(courier.getLogin(), courier.getPassword());
    }

    // Несуществующие учётные данные
    public static CourierCredentials getNonExistentCredentials() {
        return new CourierCredentials(
                FAKER.name().username() + "_ghost",
                FAKER.internet().password()
        );
    }
}
