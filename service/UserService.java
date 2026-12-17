package service;

import java.security.GeneralSecurityException;
import java.sql.SQLException;

import model.User;
import repository.UserRepository;

public class UserService {

    private final UserRepository userRepository = new UserRepository();
    private final PasswordHasher passwordHasher = new PasswordHasher();

    /** Returns the user if the email and password are correct, otherwise null. */
    public User login(String email, String password)
            throws SQLException, GeneralSecurityException {

        User user = userRepository.findByEmail(email);

        if (user == null || !passwordHasher.matches(password, user.getPasswordHash())) {
            return null;
        }
        return user;
    }
}