package clients;

import io.restassured.response.Response;
import pojo.Login;
import routes.Routes;

public class AuthService extends BaseService {

    public Response login(Login credentials) {
        return post(Routes.LOGIN, credentials);
    }

    /** Convenience helper: logs in and returns just the token, failing fast if the call itself errors. */
    public String loginAndGetToken(Login credentials) {
        return login(credentials)
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}
