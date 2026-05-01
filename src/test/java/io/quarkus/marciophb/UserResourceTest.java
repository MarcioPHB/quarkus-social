package io.quarkus.marciophb;

import io.quarkus.marciophb.quarkussocial.rest.User.dto.CreateUserRequest;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class UserResourceTest {

    @Test
    public void testCreateUserEndpoint() {
        CreateUserRequest request = new CreateUserRequest();
        request.setName("Marcio");
        request.setAge(30);

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users")
                .then()
                .statusCode(200)
                .body("name", is("Marcio"))
                .body("age", is(30));
    }

    @Test
    public void testListAllUsersEndpoint() {
        given()
                .when()
                .get("/users")
                .then()
                .statusCode(200);
    }
}
