package parking.controller;
import parking.repository.VehicleRepository;
import parking.service.PlateNumbers;
import java.sql.SQLException;
import java.util.Optional;
public class SearchController {
   public static Optional<VehicleRepository.Vehicle> search(
            String plate) throws SQLException {

        return search(plate, VehicleRepository::findByPlate);
        }
}
@FunctionalInterface
    interface PlateLookup {
        Optional<VehicleRepository.Vehicle> find(String plate)
                throws SQLException;
    }
    static Optional<VehicleRepository.Vehicle> search(
            String plate, PlateLookup lookup) throws SQLException {

        String validPlate = PlateNumbers.normalize(plate);
    
        return lookup.find(validPlate);
    }