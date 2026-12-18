package controller;

import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import model.User;
import service.UserService;

public class UserController {

    private static final int LOGIN = 0;
    private static final int REGISTER = 1;
    private static final int EXIT = 2;

    private final UserService userService = new UserService();

    public static void main(String[] args) {
        new UserController().showStartMenu();
    }

    private void showStartMenu() {

        String[] options = {
            "Login",
            "Create Account",
            "Exit"
        };

        while (true) {

            int choice = JOptionPane.showOptionDialog(
                null,
                "Welcome to UKH Parking",
                "UKH Parking",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[LOGIN]
            );

            if (choice == JOptionPane.CLOSED_OPTION ||
                choice == EXIT) {
                return;
            }

            switch (choice) {

                case LOGIN -> {
                    if (showLogin()) {
                        return;
                    }
                }

                case REGISTER -> showRegistration();
            }
        }
    }

    private boolean showLogin() {

        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(
            null,
            panel,
            "Login",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return false;
        }

        try {

            String email = emailField.getText().trim();
            String password =
                new String(passwordField.getPassword());

            User user = userService.login(email, password);

            if (user == null) {
                show("Wrong email or password.");
                return false;
            }

            show("Welcome, " + user.getUsername() + "!");

            // Main menu will be added later

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            show("Unable to complete login. Check your connection.");
            return false;
        }
    }

    private void showRegistration() {

        JTextField usernameField = new JTextField();
        JTextField emailField = new JTextField();

        JPasswordField passwordField = new JPasswordField();
        JPasswordField confirmField = new JPasswordField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(new JLabel("Confirm password:"));
        panel.add(confirmField);

        int result = JOptionPane.showConfirmDialog(
            null,
            panel,
            "Create Account",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String password =
            new String(passwordField.getPassword());

        String confirm =
            new String(confirmField.getPassword());

        if (!password.equals(confirm)) {
            show("Passwords do not match.");
            return;
        }

        try {

            userService.register(
                usernameField.getText(),
                emailField.getText(),
                password
            );

            show("Account created successfully. You can now log in.");

        } catch (IllegalArgumentException e) {

            show(e.getMessage());

        } catch (Exception e) {

            e.printStackTrace();
            show("Registration failed. Check your database connection.");
        }
    }

    private void show(String message) {
        JOptionPane.showMessageDialog(null, message);
    }
}