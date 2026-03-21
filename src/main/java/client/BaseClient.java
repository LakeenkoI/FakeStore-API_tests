package client;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import spec.Specifications;

import static io.restassured.RestAssured.given;

public class BaseClient {

    protected RequestSpecification requestSpec() {
        return Specifications.requestSpec();
    }

    protected RequestSpecification requestSpecWithBody() {
        return Specifications.requestSpecWithBody();
    }

    protected Response get(String path) {
        return given()
                .spec(requestSpec())
                .when()
                .get(path);
    }

    protected Response delete(String path) {
        return given()
                .spec(requestSpec())
                .when()
                .delete(path);
    }

    protected Response post(String path, Object body) {
        return given()
                .spec(requestSpecWithBody())
                .body(body)
                .when()
                .post(path);
    }

    protected Response put(String path, Object body) {
        return given()
                .spec(requestSpecWithBody())
                .body(body)
                .when()
                .put(path);
    }
}
