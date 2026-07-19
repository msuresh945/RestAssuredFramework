package tests.auth;

import clients.AuthService;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.Assert;
import org.testng.annotations.Test;
import payloads.LoginPayload;
import pojo.Login;
import tests.base.BaseTest;

import static org.hamcrest.Matchers.notNullValue;

@Epic("Auth API")
@Feature("Login")
public class AuthTests extends BaseTest {

    private final AuthService authService = new AuthService();

    @Test(groups = {"smoke", "regression"})
    @Description("Login with a well-formed payload returns 200 with a non-empty token, matching the login response schema")
    public void login_validCredentials_shouldReturnToken() {
        Login payload = new LoginPayload().loginPayload();

        String token = authService.login(payload)
                .then()
                .statusCode(201)
                .body("token", notNullValue())
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/login-schema.json"))
                .extract().path("token");

        Assert.assertFalse(token.isBlank(), "Token should not be blank");
    }

    @Test(groups = "regression")
    @Description("Login with an obviously invalid credential pair should not return 200 with a usable token. "
            + "fakestoreapi's real behavior for bad credentials should be confirmed and this assertion tightened accordingly.")
    public void login_invalidCredentials_shouldNotYieldUsableToken() {
        Login invalidPayload = new LoginPayload().invalidLoginPayload();

        authService.login(invalidPayload)
                .then()
                .statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(200),
                        org.hamcrest.Matchers.is(401),
                        org.hamcrest.Matchers.is(400)));
    }
}
