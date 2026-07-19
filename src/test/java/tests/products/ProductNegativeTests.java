package tests.products;

import clients.ProductService;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;
import tests.base.BaseTest;

/**
 * Negative-path coverage for the Product API.
 * <p>
 * NOTE: fakestoreapi.com is a mock/demo API and does not enforce strict
 * validation, auth, or 4xx semantics the way a real backend would - it will
 * often return 200 with an empty/null body instead of 404, and accepts
 * malformed payloads without complaint. The assertions below reflect that
 * observed (lenient) behavior. When you point this framework at a real
 * service, tighten these to assert the actual 4xx/5xx status codes and
 * error response bodies your API contract defines.
 */
@Epic("Product API")
@Feature("Product negative paths")
public class ProductNegativeTests extends BaseTest {

    private final ProductService productService = new ProductService();

    @Test(groups = "regression")
    @Description("Fetching a product id that (almost certainly) does not exist should not silently return a populated product")
    public void getProductById_nonExistentId_shouldNotReturnPopulatedProduct() {
        int veryUnlikelyId = 999_999_999;

        productService.getProductById(veryUnlikelyId)
                .then()
                .statusCode(200)
                .body(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.equalTo(""),
                        org.hamcrest.Matchers.equalTo("null")));
    }

    @Test(groups = "regression")
    @Description("Deleting an already-deleted / non-existent product id should still respond predictably, not error out")
    public void deleteProduct_nonExistentId_shouldRespondGracefully() {
        int veryUnlikelyId = 999_999_998;

        productService.deleteProduct(veryUnlikelyId)
                .then()
                .statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(200),
                        org.hamcrest.Matchers.is(404)));
    }
}
