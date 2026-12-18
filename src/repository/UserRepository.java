package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import config.DatabaseConnection;
import model.User;

public class UserRepository {

    private static final String FIND_BY_EMAIL =
        "SELECT user_id, username, email, password "
        + "FROM users WHERE email = ?";

    private static final String INSERT_USER =
        "INSERT INTO users (username, email, password) "
        + "VALUES (?, ?, ?)";

    public User findByEmail(String email) throws SQLException {

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(FIND_BY_EMAIL)) {

            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    return null;
                }

                return new User(
                    result.getInt("user_id"),
                    result.getString("username"),
                    result.getString("email"),
                    result.getString("password")
                );
            }
        }
    }

    public void create(String username, String email,
                       String passwordHash) throws SQLException {

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(INSERT_USER)) {

            statement.setString(1, username);
            statement.setString(2, email);
            statement.setString(3, passwordHash);

            statement.executeUpdate();
        }
    }
}