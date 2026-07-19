package payloads;

import com.github.javafaker.Faker;
import pojo.Login;

public class LoginPayload {

    private final Faker faker = new Faker();

    public Login loginPayload() {
        return Login.builder()
                .username("mor_2314")
                .password("83r5^_")
                .build();
    }

    /** For negative-path tests that need a syntactically valid but wrong credential. */
    public Login invalidLoginPayload() {
        return Login.builder()
                .username("invalid_user_" + faker.number().digits(6))
                .password("wrong_password_" + faker.number().digits(6))
                .build();
    }
}
