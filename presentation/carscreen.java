
package presentation;

import controller.CarController;

import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.util.concurrent.CancellationException;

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
                        String plate = ask("Enter plate number:");
                        String model = ask("Enter vehicle model:");

                        CarController.add(userId, plate, model);

                        show("Vehicle added successfully.");
                    }

                    case 1 -> show(
                        CarController.list(userId)
                    );

                    case 2 -> {
                        String oldPlate = ask("Current plate:");
                        String newPlate = ask("New plate:");
                        String model = ask("New vehicle model:");

                        CarController.edit(
                            userId, oldPlate, newPlate, model
                        );

                        show("Vehicle updated successfully.");
                    }

                    case 3 -> {
                        String plate = ask("Plate number to delete:");

                        int confirm = JOptionPane.showConfirmDialog(
                            null,
                            "Delete this vehicle?",
                            "Confirm",
                            JOptionPane.YES_NO_OPTION
                        );

                        if (confirm == JOptionPane.YES_OPTION) {

                            CarController.delete(userId, plate);

                            show("Vehicle deleted successfully.");
                        }
                    }
                }

            } catch (CancellationException e) {
                // Return to the vehicle menu.

            } catch (IllegalArgumentException e) {
                show(e.getMessage());

            } catch (SQLException e) {
                e.printStackTrace();
                show("Database error. Check your connection.");
            }
        }
    }

    private static String ask(String message) {

        String input = JOptionPane.showInputDialog(message);

        if (input == null) {
            throw new CancellationException();
        }

        if (input.isBlank()) {
            throw new IllegalArgumentException(
                "This field cannot be empty."
            );
        }

        return input.trim();
    }

    private static void show(String message) {

        JOptionPane.showMessageDialog(null, message);
    }
}