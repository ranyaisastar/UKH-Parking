package presentation;

import controller.UserController;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        UserController.main(args);
    }

    public static void showMenu(int userId) throws Exception {

        String[] options = {
            "Manage Vehicles",
            "Search Vehicle",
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
                options[0]
            );

            if (choice == 0) {
                CarScreen.open(userId);
            } else if (choice == 1) {
                SearchScreen.open(userId);
            } else {
                return;
            }
        }
    }
}