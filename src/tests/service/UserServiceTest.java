
package tests.service;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import config.DatabaseConnection;
import model.User;
import repository.UserRepository;
import service.UserService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private final UserService userService = new UserService();
    private final UserRepository userRepository = new UserRepository();

    private final String email =
            "test" + UUID.randomUUID() + "@example.com";

    @AfterEach
    void cleanUp() throws Exception {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "DELETE FROM users WHERE email = ?")) {

            statement.setString(1, email);
            statement.executeUpdate();
        }
    }

    @Test
    void userCanRegisterSuccessfully() throws Exception {
        userService.register("Test User", email, "Test1234");

        User user = userRepository.findByEmail(email);

        assertNotNull(user);
        assertEquals("Test User", user.getUsername());
    }

    @Test
    void passwordIsStoredAsHash() throws Exception {
        userService.register("Test User", email, "Test1234");

        User user = userRepository.findByEmail(email);

        assertNotEquals("Test1234", user.getPasswordHash());
    }

    @Test
    void duplicateEmailIsRejected() throws Exception {
        userService.register("Test User", email, "Test1234");

        assertThrows(IllegalArgumentException.class, () ->
                userService.register("Another User", email, "Password123"));
    }

    @Test
    void shortPasswordIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                userService.register("Test User", email, "123"));
    }

    @Test
    void userCanLoginSuccessfully() throws Exception {
        userService.register("Test User", email, "Test1234");

        User user = userService.login(email, "Test1234");

        assertNotNull(user);
        assertEquals(email, user.getEmail());
    }

    @Test
    void incorrectPasswordIsRejected() throws Exception {
        userService.register("Test User", email, "Test1234");

        User user = userService.login(email, "Wrong123");

        assertNull(user);
    }

    @Test
    void unknownEmailIsRejected() throws Exception {
        User user = userService.login(email, "Test1234");

        assertNull(user);
    }
}
