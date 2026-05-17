package database;

import config.ConfigReader;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                ConfigReader.getProperty("db.url"),
                ConfigReader.getProperty("db.username"),
                ConfigReader.getProperty("db.password")
        );
    }
}