package presentation;

import controller.CarController;
import javax.swing.JOptionPane;

public class CarScreen {

    public static void open(int userId) {

        String[] options = {
            "Add Vehicle",
            "View Vehicles",
            "Edit Vehicle",
            "Delete Vehicle",
            "Back"
        };

        while (true) {

            int choice = JOptionPane.showOptionDialog(
                null,
                "Manage your vehicles",
                "UKH Parking",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
            );

            if (choice == -1 || choice == 4) {
                return;
            }

            try {

                switch (choice) {

                    case 0 -> {
                        String plate = ask("Enter plate:");
                        String model = ask("Enter model:");

                        CarController.add(userId, plate, model);

                        show("Vehicle added successfully.");
                    }

                    case 1 -> show(CarController.list(userId));

                    case 2 -> {
                        String oldPlate = ask("Current plate:");
                        String newPlate = ask("New plate:");
                        String model = ask("New model:");

                        CarController.edit(
                            userId, oldPlate, newPlate, model
                        );

                        show("Vehicle updated successfully.");
                    }

                    case 3 -> {
                        String plate = ask("Enter plate to delete:");

                        if (JOptionPane.showConfirmDialog(
                                null, "Delete this vehicle?",
                                "Confirm",
                                JOptionPane.YES_NO_OPTION
                            ) == JOptionPane.YES_OPTION) {

                            CarController.delete(userId, plate);
                            show("Vehicle deleted successfully.");
                        }
                    }
                }

            } catch (Exception e) {
                show(e.getMessage());
            }
        }
    }

    private static String ask(String message) {

        String input = JOptionPane.showInputDialog(message);

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                "No information entered."
            );
        }

        return input.trim();
    }

    private static void show(String message) {
        JOptionPane.showMessageDialog(null, message);
    }
}