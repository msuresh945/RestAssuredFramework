package clients;

import io.restassured.response.Response;
import pojo.Cart;
import routes.Routes;

public class CartService extends BaseService {

    public Response getAllCarts() {
        return get(Routes.GET_CARTS);
    }

    public Response getCartById(int id) {
        return get(Routes.GET_SINGLE_CART, id);
    }

    public Response createCart(Cart cart) {
        return post(Routes.ADD_CART, cart);
    }

    public Response updateCart(int id, Cart cart) {
        return put(Routes.UPDATE_CART, cart, id);
    }

    public Response deleteCart(int id) {
        return delete(Routes.DELETE_CART, id);
    }
}
