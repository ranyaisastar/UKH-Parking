
package controller;

import java.util.Scanner;

import model.User;
import service.UserService;

public class UserController {

    private final UserService userService = new UserService();

    public static void main(String[] args) {
        new UserController().showLogin();
    }

    private void showLogin() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        try {
            User user = userService.login(email, password);

            if (user == null) {
                System.out.println("Wrong email or password.");
            } else {
                System.out.println("Welcome, " + user.getUsername() + "!");
                presentation.Main.showMenu(user.getUserId());
            }

        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }
}
