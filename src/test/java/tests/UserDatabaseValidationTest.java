package tests;

import database.DBConnection;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.RequestSpec;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import static io.restassured.RestAssured.given;

public class UserDatabaseValidationTest {

    @Test
    public void validateUserCreatedInDatabase() throws Exception {

        String requestBody = """
                {
                    "name": "DB Validation User",
                    "email": "dbvalidation@example.com",
                    "age": 31,
                    "address": "Guelph",
                    "phoneNumber": "9998887777"
                }
                """;

        // Create user using API
        Response response =
                given()
                        .spec(RequestSpec.getRequestSpecification())
                        .body(requestBody)
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        int userId = response.jsonPath().getInt("id");

        System.out.println("Created User ID: " + userId);

        // Database connection
        Connection connection = DBConnection.getConnection();

        Statement statement = connection.createStatement();

        ResultSet resultSet =
                statement.executeQuery(
                        "SELECT * FROM users WHERE id = " + userId);

        // Validate DB data
        if (resultSet.next()) {

            String dbName = resultSet.getString("name");
            String dbEmail = resultSet.getString("email");
            int dbAge = resultSet.getInt("age");

            System.out.println("DB Name: " + dbName);
            System.out.println("DB Email: " + dbEmail);
            System.out.println("DB Age: " + dbAge);

            Assert.assertEquals(dbName, "DB Validation User");
            Assert.assertEquals(dbEmail, "dbvalidation@example.com");
            Assert.assertEquals(dbAge, 31);

        } else {

            Assert.fail("User not found in database");
        }
        
     // Cleanup - delete created user
        statement.executeUpdate(
                "DELETE FROM users WHERE id = " + userId);

        System.out.println("Test data cleaned successfully");

        connection.close();
    }
}