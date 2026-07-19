package tests.users;

import clients.UserService;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;
import payloads.UserPayload;
import pojo.User;
import tests.base.BaseTest;

import static org.hamcrest.Matchers.greaterThan;

@Epic("User API")
@Feature("User CRUD")
public class UserTests extends BaseTest {

    private final UserService userService = new UserService();

    @Test(groups = {"smoke", "regression"})
    @Description("GET /users returns a non-empty JSON list")
    public void getAllUsers_shouldReturnNonEmptyList() {
        userService.getAllUsers()
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", greaterThan(0));
    }

    @Test(groups = "regression")
    @Description("Full lifecycle: create -> read -> update -> delete a user, using only IDs the test itself creates")
    public void userLifecycle_createReadUpdateDelete() {
        User created = new UserPayload().userPayload();

        int id = userService.createUser(created)
                .then().statusCode(201)
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/user-schema.json"))
                .extract().path("id");

        userService.getUserById(id)
                .then().statusCode(200);

        User updated = new UserPayload().userPayload();
        userService.updateUser(id, updated)
                .then().statusCode(200);

        userService.deleteUser(id)
                .then().statusCode(200);
    }
}
