
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        System.getenv().getOrDefault(
            "UKH_DB_URL",
            "jdbc:mysql://localhost:3306/ukh_parking"
        );

    private static final String USER =
        System.getenv().getOrDefault("UKH_DB_USER", "ukh_user");

    private static final String PASSWORD =
        System.getenv("UKH_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
