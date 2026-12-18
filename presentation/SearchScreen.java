package presentation;

import controller.SearchController;
import javax.swing.JOptionPane;

public class SearchScreen {

    private static final int CONTACT_OWNER = 0;

    public static void open(int userId) {

        String plate = JOptionPane.showInputDialog(
            "Enter vehicle plate number:"
        );

        if (plate == null) {
            return;
        }

        try {

            var result = SearchController.search(plate);

            if (result.isEmpty()) {

                JOptionPane.showMessageDialog(
                    null, "Vehicle not found."
                );

                return;
            }

            var car = result.get();

            String details =
                "Vehicle found!\n" +
                "Plate: " + car.plate() + "\n" +
                "Model: " + car.model();

            if (car.ownerId() == userId) {

                JOptionPane.showMessageDialog(
                    null,
                    details + "\nThis is your own vehicle."
                );

                return;
            }

            String[] options = {
                "Contact Owner",
                "Back"
            };

            int choice = JOptionPane.showOptionDialog(
                null,
                details,
                "Vehicle Search",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[1]
            );

            if (choice == CONTACT_OWNER) {
                MessageMenu.contact(userId, car.plate());
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                null, e.getMessage()
            );
        }
    }
}