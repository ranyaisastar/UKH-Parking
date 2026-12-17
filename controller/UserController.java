package controller;

import java.io.Console;

import model.User;
import service.UserService;

public class UserController {

    private final UserService userService = new UserService();

    public static void main(String[] args) {
        new UserController().showLogin();
    }

    /** Asks for an email and password in the terminal, then reports the result. */
    private void showLogin() {
        Console console = System.console();
        String email = console.readLine("Email: ").trim();
        String password = console.readLine("Password: ");
if (email.isEmpty() || password.isEmpty()) {
    System.out.println("Please enter both email and password.");
    return;
}
        try {
            User user = userService.login(email, password);
            if (user == null) {
                System.out.println("Wrong email or password.");
            } else {
                System.out.println("Welcome, " + user.getUsername() + "!");
            }
        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }
}