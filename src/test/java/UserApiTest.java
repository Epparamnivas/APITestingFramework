import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

public class UserApiTest {

    @Test
    public void testCreateUser() {

        String jsonBody = """
        		       {
						    "name": "h45at Smith",
						    "email": "jane.smith@example.com",
						    "age": 465,
						    "address": "London, UK",
						    "phoneNumber": "9871234560"
						  }
        """;

        RestAssured.given()
                .baseUri("http://localhost:8080")
                .basePath("/api/users")
                .contentType(ContentType.JSON)
                .body(jsonBody)
        .when()
                .post()
        .then()
                .statusCode(200)
                .log().all();
    }

    @Test
    public void testGetUsers() {

        RestAssured.given()
                .baseUri("http://localhost:8080")
                .basePath("/api/users")
        .when()
                .get()
        .then()
                .statusCode(200)
                .log().body();
    }
}
