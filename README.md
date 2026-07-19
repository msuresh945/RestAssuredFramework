# REST Assured API Automation Framework

An enterprise-style API test automation framework built with **REST Assured**, **TestNG**,
and **Java**, demonstrating scalable framework design patterns for multi-environment,
parallel, CI/CD-driven API testing.

Sample API under test: [fakestoreapi.com](https://fakestoreapi.com)

## Tech Stack

| Category | Tools |
|---|---|
| Language | Java 21 |
| API Testing | REST Assured 6 |
| Test Runner | TestNG (parallel execution) |
| Build | Maven |
| Reporting | Allure |
| Logging | SLF4J + Logback |
| Test Data | Java Faker |
| Boilerplate Reduction | Lombok |
| Schema Validation | JSON Schema Validator |
| CI/CD | GitHub Actions |

## Key Features

- **Service-layer design** — `ProductService`, `UserService`, `CartService`, `AuthService`
  wrap all HTTP calls; tests read as business flows, not raw `given()/when()/then()` chains
- **Thread-safe parallel execution** — request specs are held in a `ThreadLocal` per test
  thread (not static/global RestAssured state), so `parallel="methods"` execution is safe
- **RequestSpecBuilder / ResponseSpecBuilder** — request and response configuration (base
  URI, headers, status codes, response-time SLA, schema checks) defined once and reused
- **JSON Schema validation** — response contracts verified against schema files, not just
  individual field assertions
- **Multi-environment configuration** — `dev` / `qa` / `staging` config profiles, selected
  via `-Denv=`, with secret-safe system-property overrides for tokens/credentials
- **TestNG groups** — `smoke` and `regression` tags allow a fast subset to run per-commit
  and a full suite to run on a schedule
- **Retry on transient failure** — an `IRetryAnalyzer` applied globally via an
  `IAnnotationTransformer`, so flaky network blips don't fail a build outright
- **Self-contained test data** — lifecycle tests create their own resource and operate on
  the ID they get back, rather than depending on hardcoded IDs pre-existing on the server
- **Lombok** — `@Data` / `@Builder` / `@NoArgsConstructor` / `@AllArgsConstructor` on POJOs,
  with fluent builders for constructing test payloads
- **Allure reporting** — step-level HTML reports with request/response attachments, and
  automatic publishing to GitHub Pages from CI
- **CI/CD pipeline** — GitHub Actions runs the smoke suite on every push/PR and the full
  regression suite nightly

## Architecture

```
config/      Environment-aware configuration loader (thread-safe, override-friendly)
specs/       RequestSpecs / ResponseSpecs - single source of truth for request & response specs
clients/     BaseService + one Service class per resource (Product/User/Cart/Auth)
routes/      Centralized endpoint path constants
pojo/        Request/response models (Lombok + Jackson-serializable)
payloads/    Faker-backed builders that produce valid and invalid test payloads
utils/       DataProviders, RetryAnalyzer, RetryTransformer
tests/       Test classes grouped by domain (auth/products/users/cart), tagged with
             TestNG groups ("smoke", "regression")
```

## Getting Started

### Prerequisites
- Java 21+
- Maven 3.9+
- (Optional) Lombok IDE plugin — install in IntelliJ/Eclipse so annotated POJOs render
  correctly in the editor

### Run the tests
```bash
mvn test                      # full regression suite (testng.xml), defaults to qa environment
mvn test -Dgroups=smoke       # smoke-tagged tests only, across all classes
mvn test -Denv=staging        # run against a different environment
mvn test -Denv=qa -Dauth.token=xxxxx   # pass a secret/override without editing any file
```

### View the Allure report
```bash
mvn allure:serve              # builds the report and opens it in your browser
# or
mvn allure:report             # writes static HTML to target/site/allure-maven-plugin
```

## CI/CD

`.github/workflows/api-tests.yml` runs:
- **Smoke suite** on every push and pull request
- **Full regression suite** nightly (and on manual trigger, with a selectable environment)
- Publishes the Allure report to GitHub Pages after each regression run

## Project Structure Highlights

- Response validation combines status code, response-time SLA, JSON Schema conformance, and
  targeted field assertions — not just a single `statusCode(200)` check
- Negative-path test classes (`ProductNegativeTests`, and negative cases in `AuthTests`)
  cover invalid IDs and bad credentials
- Config and secrets are fully separated from test logic, supporting promotion of the same
  suite across environments without code changes
