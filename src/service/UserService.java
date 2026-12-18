package service;

import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.Locale;

import model.User;
import repository.UserRepository;

public class UserService {

    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final int MAX_USERNAME_LENGTH = 100;
    private static final int MAX_EMAIL_LENGTH = 150;

    private final UserRepository userRepository =
        new UserRepository();

    private final PasswordHasher passwordHasher =
        new PasswordHasher();

    public User login(String email, String password)
            throws SQLException, GeneralSecurityException {

        email = email.trim().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmail(email);

        if (user == null ||
            !passwordHasher.matches(password, user.getPasswordHash())) {
            return null;
        }

        return user;
    }

    public void register(String username, String email,
                         String password)
            throws SQLException, GeneralSecurityException {

        username = username.trim();
        email = email.trim().toLowerCase(Locale.ROOT);

        if (username.isEmpty() ||
            username.length() > MAX_USERNAME_LENGTH) {
            throw new IllegalArgumentException(
                "Please enter a valid username."
            );
        }

        if (email.length() > MAX_EMAIL_LENGTH ||
            !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException(
                "Please enter a valid email address."
            );
        }

        if (password.length() < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                "Password must contain at least 8 characters."
            );
        }

        if (userRepository.findByEmail(email) != null) {
            throw new IllegalArgumentException(
                "This email is already registered."
            );
        }

        String passwordHash = passwordHasher.hash(password);

        userRepository.create(username, email, passwordHash);
    }
}