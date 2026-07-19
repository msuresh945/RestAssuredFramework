package clients;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import specs.RequestSpecs;

import static io.restassured.RestAssured.given;

/**
 * Base class for all API "service" wrappers (ProductService, UserService, ...).
 * <p>
 * Holds the active RequestSpecification in a ThreadLocal so parallel test
 * execution (testng.xml parallel="methods") is safe: each thread gets its
 * own spec instead of mutating RestAssured's static/global state.
 * <p>
 * Subclasses expose intention-revealing, typed methods (e.g. getProductById)
 * instead of tests calling given()/when()/then() directly - this is what
 * keeps test classes readable as business flows rather than raw HTTP calls.
 */
public abstract class BaseService {

    private static final ThreadLocal<RequestSpecification> REQUEST_SPEC =
            ThreadLocal.withInitial(RequestSpecs::baseSpec);

    protected RequestSpecification spec() {
        return REQUEST_SPEC.get();
    }

    /** Swap in an authenticated (or otherwise customized) spec for the current thread. */
    public static void useSpec(RequestSpecification spec) {
        REQUEST_SPEC.set(spec);
    }

    /** Resets the current thread back to the default, unauthenticated base spec. */
    public static void resetSpec() {
        REQUEST_SPEC.set(RequestSpecs.baseSpec());
    }

    protected Response get(String path) {
        return given().spec(spec()).when().get(path);
    }

    protected Response get(String path, Object... pathParams) {
        return given().spec(spec()).when().get(path, pathParams);
    }

    protected Response post(String path, Object body) {
        return given().spec(spec()).body(body).when().post(path);
    }

    protected Response put(String path, Object body, Object... pathParams) {
        return given().spec(spec()).body(body).when().put(path, pathParams);
    }

    protected Response patch(String path, Object body, Object... pathParams) {
        return given().spec(spec()).body(body).when().patch(path, pathParams);
    }

    protected Response delete(String path, Object... pathParams) {
        return given().spec(spec()).when().delete(path, pathParams);
    }
}
