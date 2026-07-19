package payloads;

import com.github.javafaker.Faker;
import pojo.Cart;

import java.util.List;

public class CartPayload {

    private final Faker faker = new Faker();

    public Cart cartPayload() {
        return Cart.builder()
                .id(faker.number().numberBetween(1, 100))
                .userId(faker.number().numberBetween(1, 100))
                .products(List.of(new ProductPayload().productPayload()))
                .build();
    }
}
