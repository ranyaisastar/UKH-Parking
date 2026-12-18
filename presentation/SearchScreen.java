package presentation;

import controller.SearchController;
import javax.swing.JOptionPane;

public class SearchScreen {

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

            } else {

                var car = result.get();

                JOptionPane.showMessageDialog(
                    null,
                    "Vehicle found!\n" +
                    "Plate: " + car.plate() + "\n" +
                    "Model: " + car.model()
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                null, e.getMessage()
            );
        }
    }
}