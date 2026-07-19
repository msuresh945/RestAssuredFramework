package payloads;

import com.github.javafaker.Faker;
import pojo.User;

public class UserPayload {

    private final Faker faker = new Faker();

    public User userPayload() {
        return User.builder()
                .id(faker.number().numberBetween(1, 100))
                .username(faker.name().username())
                .email(faker.internet().emailAddress())
                .password(faker.internet().password())
                .build();
    }
}
