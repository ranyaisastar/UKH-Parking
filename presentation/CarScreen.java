
package presentation;

import controller.CarController;

import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.util.concurrent.CancellationException;

public class CarScreen {

    private static final int ADD_VEHICLE = 0;
    private static final int VIEW_VEHICLES = 1;
    private static final int EDIT_VEHICLE = 2;
    private static final int DELETE_VEHICLE = 3;
    private static final int BACK = 4;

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
                options[ADD_VEHICLE]
            );

            if (choice == JOptionPane.CLOSED_OPTION || choice == BACK) {
                return;
            }

            try {

                switch (choice) {

                    case ADD_VEHICLE  -> {
                        String plate = ask("Enter plate number:");
                        String model = ask("Enter vehicle model:");

                        CarController.add(userId, plate, model);

                        show("Vehicle added successfully.");
                    }

                    case VIEW_VEHICLES -> show(
                        CarController.list(userId)
                    );

                    case EDIT_VEHICLE -> {
                        String oldPlate = ask("Current plate:");
                        String newPlate = ask("New plate:");
                        String model = ask("New vehicle model:");

                        CarController.edit(
                            userId, oldPlate, newPlate, model
                        );

                        show("Vehicle updated successfully.");
                    }

                    case DELETE_VEHICLE -> {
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