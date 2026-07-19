package specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matchers;

/**
 * Central factory for ResponseSpecification objects, so common assertions
 * (status code, response time SLA, content type) are declared once and
 * reused across every test rather than repeated inline.
 */
public final class ResponseSpecs {

    private static final long DEFAULT_MAX_RESPONSE_TIME_MS = 5000L;

    private ResponseSpecs() {
    }

    public static ResponseSpecification status(int statusCode) {
        return new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .expectResponseTime(Matchers.lessThan(DEFAULT_MAX_RESPONSE_TIME_MS))
                .build();
    }

    public static ResponseSpecification ok() {
        return status(200);
    }

    public static ResponseSpecification created() {
        return status(201);
    }

    public static ResponseSpecification noContent() {
        return status(204);
    }

    public static ResponseSpecification jsonWithSchema(int statusCode, String schemaClasspathPath) {
        return new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .expectResponseTime(Matchers.lessThan(DEFAULT_MAX_RESPONSE_TIME_MS))
                .expectBody(io.restassured.module.jsv.JsonSchemaValidator
                        .matchesJsonSchemaInClasspath(schemaClasspathPath))
                .build();
    }
}
