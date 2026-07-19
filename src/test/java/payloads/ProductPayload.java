package payloads;

import com.github.javafaker.Faker;
import pojo.Product;

public class ProductPayload {

    private final Faker faker = new Faker();

    public Product productPayload() {
        return Product.builder()
                .id(faker.number().numberBetween(1, 100))
                .title(faker.commerce().productName())
                .description(faker.lorem().sentence())
                .category(faker.commerce().department())
                .price(Double.parseDouble(faker.commerce().price()))
                .image(faker.internet().image())
                .build();
    }
}
