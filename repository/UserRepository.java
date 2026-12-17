package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.User;
import src.config.DatabaseConnection;

public class UserRepository {

    private static final String FIND_BY_EMAIL =
        "SELECT user_id, username, email, password FROM users WHERE email = ?";

    /** Returns the user with this email, or null if there is none. */
    public User findByEmail(String email) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_EMAIL)) {

            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }
                return new User(
                    result.getInt("user_id"),
                    result.getString("username"),
                    result.getString("email"),
                    result.getString("password"));
            }
        }
    }
}