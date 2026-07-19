package clients;

import io.restassured.response.Response;
import pojo.Product;
import routes.Routes;

public class ProductService extends BaseService {

    public Response getAllProducts() {
        return get(Routes.GET_PRODUCTS);
    }

    public Response getProductById(int id) {
        return get(Routes.GET_SINGLE_PRODUCT, id);
    }

    public Response createProduct(Product product) {
        return post(Routes.ADD_PRODUCTS, product);
    }

    public Response updateProduct(int id, Product product) {
        return patch(Routes.UPDATE_PRODUCT, product, id);
    }

    public Response deleteProduct(int id) {
        return delete(Routes.DELETE_PRODUCT, id);
    }
}
