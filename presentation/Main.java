package presentation;

import controller.UserController;
import controller.NotificationController;
import javax.swing.JOptionPane;

public class Main {

    private static final int MANAGE_VEHICLES = 0;
    private static final int SEARCH_VEHICLE = 1;
    private static final int MESSAGES = 2;
    private static final int EXIT = 3;

    public static void main(String[] args) {
        UserController.main(args);
    }

    public static void showMenu(int userId) throws Exception {

        NotificationController notifications =
                new NotificationController();

        String[] options = {
            "Manage Vehicles",
            "Search Vehicle",
            "Messages",
            "Exit"
        };

        try {
            notifications.start(userId);

            while (true) {

                int choice = JOptionPane.showOptionDialog(
                    null,
                    "Welcome to UKH Parking",
                    "UKH Parking",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[MANAGE_VEHICLES]
                );

                if (choice == EXIT ||
                    choice == JOptionPane.CLOSED_OPTION) {
                    return;
                }

                switch (choice) {

                    case MANAGE_VEHICLES ->
                        CarScreen.open(userId);

                    case SEARCH_VEHICLE ->
                        SearchScreen.open(userId);

                    case MESSAGES ->
                        MessageMenu.show(userId);
                }
            }

        } finally {
            notifications.stop();
        }
    }
}