package database;

import java.sql.Connection;
import java.sql.Statement;
import database.DBUtils;

public class DBUtils {

    public static void deleteUserById(int userId) {

        try {
            Connection connection = DBConnection.getConnection();
            Statement statement = connection.createStatement();

            statement.executeUpdate("DELETE FROM users WHERE id = " + userId);

            connection.close();

            System.out.println("Deleted test user from DB with ID: " + userId);

        } catch (Exception e) {
            throw new RuntimeException("Failed to delete user from database: " + userId, e);
        }
    }
}