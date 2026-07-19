package tests.products;

import clients.ProductService;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;
import payloads.ProductPayload;
import pojo.Product;
import tests.base.BaseTest;
import utils.DataProviders;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.lessThan;

@Epic("Product API")
@Feature("Product CRUD")
public class ProductTests extends BaseTest {

    private final ProductService productService = new ProductService();

    @Test(groups = {"smoke", "regression"})
    @Description("GET /products returns a non-empty list matching the product list schema")
    public void getAllProducts_shouldReturnListWithValidSchema() {
        productService.getAllProducts()
                .then()
                .statusCode(200)
                .time(lessThan(5000L))
                .body("size()", greaterThan(0))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/product-list-schema.json"));
    }

    @Test(groups = {"smoke", "regression"})
    @Description("POST /products with a valid payload returns 201 and echoes the submitted product, matching schema")
    public void createProduct_shouldReturn201AndMatchSchema() {
        Product product = new ProductPayload().productPayload();

        productService.createProduct(product)
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("title", equalTo(product.getTitle()))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/product-schema.json"));
    }

    @Test(groups = "regression")
    @Description("Full lifecycle: create -> read -> update -> delete a product, using only IDs the test itself creates")
    public void productLifecycle_createReadUpdateDelete() {
        Product created = new ProductPayload().productPayload();

        int id = productService.createProduct(created)
                .then().statusCode(201)
                .extract().path("id");

        productService.getProductById(id)
                .then().statusCode(200);

        Product updated = new ProductPayload().productPayload();
        productService.updateProduct(id, updated)
                .then().statusCode(200);

        productService.deleteProduct(id)
                .then().statusCode(200);
    }

    @Test(groups = "regression", dataProvider = "jsonDataProvider", dataProviderClass = DataProviders.class)
    @Description("Data-driven product creation sourced from testdata/product.json")
    public void createProduct_dataDriven(Map<String, String> productData) {
        Product product = new Product(
                Integer.parseInt(productData.get("id")),
                productData.get("title"),
                productData.get("description"),
                productData.get("category"),
                Double.parseDouble(productData.get("price")),
                productData.get("image"));

        productService.createProduct(product)
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("title", equalTo(product.getTitle()));
    }
}
