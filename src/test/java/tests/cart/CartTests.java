package tests.cart;

import clients.CartService;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;
import payloads.CartPayload;
import pojo.Cart;
import tests.base.BaseTest;

@Epic("Cart API")
@Feature("Cart CRUD")
public class CartTests extends BaseTest {

    private final CartService cartService = new CartService();

    @Test(groups = {"smoke", "regression"})
    @Description("GET /carts returns 200")
    public void getAllCarts_shouldReturn200() {
        cartService.getAllCarts()
                .then()
                .statusCode(200);
    }

    @Test(groups = "regression")
    @Description("Full lifecycle: create -> read -> update -> delete a cart, using only IDs the test itself creates")
    public void cartLifecycle_createReadUpdateDelete() {
        Cart created = new CartPayload().cartPayload();

        int id = cartService.createCart(created)
                .then().statusCode(201)
                .extract().path("id");

        cartService.getCartById(id)
                .then().statusCode(200);

        Cart updated = new CartPayload().cartPayload();
        cartService.updateCart(id, updated)
                .then().statusCode(200);

        cartService.deleteCart(id)
                .then().statusCode(200);
    }
}
