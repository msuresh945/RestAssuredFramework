package specs;

import config.ConfigManager;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Central factory for RequestSpecification objects.
 * <p>
 * Every service class builds its requests from one of these specs instead of
 * calling RestAssured.given() directly, so base URI, headers, timeouts and
 * logging/reporting filters are defined in exactly one place.
 */
public final class RequestSpecs {

    private RequestSpecs() {
    }

    /** Base spec shared by all unauthenticated calls: base URI, JSON content type, Allure + on-failure logging. */
    public static RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setConfig(RestAssuredConfig.config()
                        .logConfig(LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL)))
                .addFilter(new AllureRestAssured())
                .build();
    }

    /** Spec for calls that require a bearer token, e.g. after AuthService#login. */
    public static RequestSpecification authSpec(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseSpec())
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }

    /** Spec for calls against a specific API key based integration, if/when needed. */
    public static RequestSpecification apiKeySpec(String headerName, String apiKey) {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseSpec())
                .addHeader(headerName, apiKey)
                .build();
    }
}
