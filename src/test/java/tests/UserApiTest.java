package tests;

import io.restassured.response.Response;
import models.UserPayload;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.CustomLogger;
import utils.RequestSpec;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UserApiTest {

    @Test
    public void createUserTest() {

        String requestBody = """
                {
                    "name": "API Assertion User",
                    "email": "apiassertion@example.com",
                    "age": 27,
                    "address": "Guelph, Canada",
                    "phoneNumber": "9876543210"
                }
                """;

        Response response =
                CustomLogger.logRequest(
                        given()
                                .spec(RequestSpec.getRequestSpecification())
                                .body(requestBody)
                )
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.jsonPath().getString("name"), "API Assertion User");
        Assert.assertEquals(response.jsonPath().getString("email"), "apiassertion@example.com");
        Assert.assertEquals(response.jsonPath().getInt("age"), 27);
        Assert.assertEquals(response.jsonPath().getString("address"), "Guelph, Canada");
        Assert.assertEquals(response.jsonPath().getString("phoneNumber"), "9876543210");
        Assert.assertNotNull(response.jsonPath().getInt("id"));
        Assert.assertTrue(response.getTime() < 3000);
        Assert.assertTrue(response.getHeader("Content-Type").contains("application/json"));
    }

    @Test
    public void getUserByIdTest() {

        String requestBody = """
                {
                    "name": "Get User Test",
                    "email": "getuser@example.com",
                    "age": 26,
                    "address": "Toronto",
                    "phoneNumber": "1234567890"
                }
                """;

        Response createResponse =
                CustomLogger.logRequest(
                        given()
                                .spec(RequestSpec.getRequestSpecification())
                                .body(requestBody)
                )
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        int userId = createResponse.jsonPath().getInt("id");

        CustomLogger.logRequest(
                given()
                        .spec(RequestSpec.getRequestSpecification())
        )
        .when()
                .get("/" + userId)
        .then()
                .statusCode(200)
                .log().body();
    }

    @Test
    public void updateUserTest() {

        String createBody = """
                {
                    "name": "User Before Update",
                    "email": "beforeupdate@example.com",
                    "age": 28,
                    "address": "Guelph",
                    "phoneNumber": "1112223333"
                }
                """;

        Response createResponse =
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(createBody)
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        int userId = createResponse.jsonPath().getInt("id");

        String updateBody = """
                {
                    "name": "Updated User",
                    "email": "updateduser@example.com",
                    "age": 29,
                    "address": "Toronto, Canada",
                    "phoneNumber": "9998887777"
                }
                """;

        Response response =
                CustomLogger.logRequest(
                        given()
                                .spec(RequestSpec.getRequestSpecification())
                                .body(updateBody)
                )
                .when()
                        .put("/" + userId)
                .then()
                        .statusCode(200)
                        .extract()
                        .response();

        Assert.assertEquals(response.jsonPath().getString("name"), "Updated User");
        Assert.assertEquals(response.jsonPath().getString("email"), "updateduser@example.com");
        Assert.assertEquals(response.jsonPath().getInt("age"), 29);
    }

    @Test
    public void patchUserTest() {

        String createBody = """
                {
                    "name": "Patch Test User",
                    "email": "patchtest@example.com",
                    "age": 24,
                    "address": "Guelph",
                    "phoneNumber": "1111111111"
                }
                """;

        Response createResponse =
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(createBody)
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        int userId = createResponse.jsonPath().getInt("id");

        String patchBody = """
                {
                    "address": "Waterloo, Canada"
                }
                """;

        Response response =
                CustomLogger.logRequest(
                        given()
                                .spec(RequestSpec.getRequestSpecification())
                                .body(patchBody)
                )
                .when()
                        .patch("/" + userId)
                .then()
                        .statusCode(200)
                        .extract()
                        .response();

        Assert.assertEquals(response.jsonPath().getString("address"), "Waterloo, Canada");
    }

    @Test
    public void deleteUserTest() {

        String requestBody = """
                {
                    "name": "Delete Test User",
                    "email": "deletetest@example.com",
                    "age": 25,
                    "address": "Toronto",
                    "phoneNumber": "9999999999"
                }
                """;

        Response createResponse =
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(requestBody)
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        int userId = createResponse.jsonPath().getInt("id");

        CustomLogger.logRequest(
                given()
                        .spec(RequestSpec.getRequestSpecification())
        )
        .when()
                .delete("/" + userId)
        .then()
                .statusCode(200)
                .log().body();

        given()
                .spec(RequestSpec.getRequestSpecification())
        .when()
                .get("/" + userId)
        .then()
                .statusCode(404);
    }

    @Test
    public void getInvalidUserIdTest() {

        given()
                .spec(RequestSpec.getRequestSpecification())
        .when()
                .get("/99999")
        .then()
                .statusCode(404)
                .log().body();
    }

    @Test
    public void deleteInvalidUserIdTest() {

        given()
                .spec(RequestSpec.getRequestSpecification())
        .when()
                .delete("/99999")
        .then()
                .statusCode(404)
                .log().body();
    }

    @Test
    public void createUserUsingPojoTest() {

        UserPayload user = new UserPayload();

        user.setName("Pojo User");
        user.setEmail("pojo@example.com");
        user.setAge(28);
        user.setAddress("Guelph");
        user.setPhoneNumber("9876543210");

        Response response =
                CustomLogger.logRequest(
                        given()
                                .spec(RequestSpec.getRequestSpecification())
                                .body(user)
                )
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        Assert.assertEquals(response.jsonPath().getString("name"), "Pojo User");
    }

    @DataProvider(name = "userData")
    public Object[][] userData() {

        return new Object[][]{
                {"Data User One", "datauser1@example.com", 25, "Guelph", "1111111111"},
                {"Data User Two", "datauser2@example.com", 30, "Toronto", "2222222222"},
                {"Data User Three", "datauser3@example.com", 35, "Waterloo", "3333333333"}
        };
    }

    @Test(dataProvider = "userData")
    public void createMultipleUsersUsingDataProviderTest(
            String name,
            String email,
            int age,
            String address,
            String phoneNumber) {

        UserPayload user = new UserPayload();

        user.setName(name);
        user.setEmail(email);
        user.setAge(age);
        user.setAddress(address);
        user.setPhoneNumber(phoneNumber);

        Response response =
                CustomLogger.logRequest(
                        given()
                                .spec(RequestSpec.getRequestSpecification())
                                .body(user)
                )
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        Assert.assertEquals(response.jsonPath().getString("name"), name);
        Assert.assertEquals(response.jsonPath().getString("email"), email);
        Assert.assertEquals(response.jsonPath().getInt("age"), age);
        Assert.assertEquals(response.jsonPath().getString("address"), address);
        Assert.assertEquals(response.jsonPath().getString("phoneNumber"), phoneNumber);

        int userId = response.jsonPath().getInt("id");
        Assert.assertTrue(userId > 0);

        System.out.println("Created user from DataProvider with ID: " + userId);
    }

    @Test
    public void validateCreateUserResponseSchemaTest() {

        UserPayload user = new UserPayload();

        user.setName("Schema User");
        user.setEmail("schemauser@example.com");
        user.setAge(29);
        user.setAddress("Guelph");
        user.setPhoneNumber("1231231234");

        given()
                .spec(RequestSpec.getRequestSpecification())
                .body(user)
        .when()
                .post()
        .then()
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
    }

    @Test
    public void createUserWithMissingNameTest() {

        String requestBody = """
                {
                    "email": "missingname@example.com",
                    "age": 25,
                    "address": "Guelph",
                    "phoneNumber": "1234567890"
                }
                """;

        CustomLogger.logRequest(
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(requestBody)
        )
        .when()
                .post()
        .then()
                .statusCode(400)
                .log().body();
    }

    @Test
    public void createUserWithInvalidEmailTest() {

        String requestBody = """
                {
                    "name": "Invalid Email User",
                    "email": "invalid-email",
                    "age": 25,
                    "address": "Toronto",
                    "phoneNumber": "1234567890"
                }
                """;

        CustomLogger.logRequest(
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(requestBody)
        )
        .when()
                .post()
        .then()
                .statusCode(400)
                .log().body();
    }

    @Test
    public void createUserWithInvalidAgeTest() {

        String requestBody = """
                {
                    "name": "Invalid Age User",
                    "email": "invalidage@example.com",
                    "age": -5,
                    "address": "Waterloo",
                    "phoneNumber": "1234567890"
                }
                """;

        CustomLogger.logRequest(
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(requestBody)
        )
        .when()
                .post()
        .then()
                .statusCode(400)
                .log().body();
    }

    @Test
    public void createUserWithInvalidJsonTest() {

        String invalidJson = """
                {
                    "name": "Broken JSON",
                    "email": "broken@example.com",
                    "age": 25
                """;

        CustomLogger.logRequest(
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(invalidJson)
        )
        .when()
                .post()
        .then()
                .statusCode(400)
                .log().body();
    }
}