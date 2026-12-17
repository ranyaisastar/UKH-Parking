package parking.presentation;
import parking.controller.SearchController;
import java.sql.SQLException;
public class SearchScreen {
    public static void open(int userId) throws SQLException {

        String plate = Ui.ask("Enter the vehicle plate number:");
        var result = SearchController.search(plate);
        if (result.isEmpty()) {
            Ui.info("Vehicle not found.");
            return;
        }
        var car = result.get();
        Ui.info(
            "Vehicle found!\n" +
            "Plate: " + car.plate() + "\n" +
            "Model: " + car.model() + "\n" +
            "Contact owner through in-app messaging."
        );
    }
}