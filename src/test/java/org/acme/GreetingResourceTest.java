package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {
    @Test
    void logoutResponde200() {
        given()
          .when().post("/home/logout")
          .then()
             .statusCode(200)
             .body(is("Hello from Quarkus REST"));
    }

    @Test
    void loginConPasswordIncorrectaResponde401() {
        given()
          .contentType(ContentType.JSON)
          .body("{\"username\":\"test-user\",\"password\":\"incorrecta\"}")
          .when().post("/home/authenticate")
          .then()
             .statusCode(401);
    }
}
