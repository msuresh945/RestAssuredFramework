package routes;

public final class Routes {

    private Routes() {
    }

    // products
    public static final String GET_PRODUCTS = "/products";
    public static final String GET_SINGLE_PRODUCT = "/products/{id}";
    public static final String ADD_PRODUCTS = "/products";
    public static final String UPDATE_PRODUCT = "/products/{id}";
    public static final String DELETE_PRODUCT = "/products/{id}";

    // cart
    public static final String GET_CARTS = "/carts";
    public static final String ADD_CART = "/carts";
    public static final String UPDATE_CART = "/carts/{id}";
    public static final String DELETE_CART = "/carts/{id}";
    // NOTE: this previously pointed at /products/{id} - fixed to the correct cart endpoint.
    public static final String GET_SINGLE_CART = "/carts/{id}";

    // users
    public static final String GET_USERS = "/users";
    public static final String ADD_USER = "/users";
    public static final String UPDATE_USER = "/users/{id}";
    public static final String DELETE_USER = "/users/{id}";
    public static final String GET_SINGLE_USER = "/users/{id}";

    // auth
    public static final String LOGIN = "/auth/login";
}
