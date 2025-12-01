import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

public class dirstAPITesting {

    // Base URI for ReqRes
    private final String BASE_URI = "https://reqres.in";

    @Test
    public void getUser() {
        RestAssured.baseURI = BASE_URI;

        // Send GET request
        Response response = given()
                                .header("Accept", "application/json")
                            .when()
                                .get("/api/users/1")
                            .then()
                                .statusCode(200) // Validate response
                                .extract().response(); // Extract full response

        // Extract fields
        String email = response.path("data.email");
        String firstName = response.path("data.first_name");
        String lastName = response.path("data.last_name");

        // Print individual fields
        System.out.println("Email: " + email);
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);

        // Print full JSON response prettily
        System.out.println("Full Response:");
        System.out.println(response.getBody().prettyPrint());
    }

    @Test
    public void postUser() {
        RestAssured.baseURI = BASE_URI;

        // Prepare request body
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("job", "Developer");

        // Send POST request and extract response
        Response response = given()
                                .contentType(ContentType.JSON)
                                .body(requestBody)
                            .when()
                                .post("/api/users")
                            .then()
                                .statusCode(201)
                                .log().all()
                                .extract().response();
        // Extract fields from JSON
        String id = response.path("id");
        String createdAt = response.path("createdAt");
        String name = response.path("name");
        String job = response.path("job");

        // Print extracted fields
        System.out.println("User ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Job: " + job);
        System.out.println("Created At: " + createdAt);

        // Print full JSON response
        System.out.println("Full Response:");
        System.out.println(response.getBody().prettyPrint());
    }
}
