
package controller;

import repository.VehicleRepository;
import service.PlateNumbers;

import java.sql.SQLException;

public class CarController {

    public static void add(int userId, String plate,
                           String model) throws SQLException {

        plate = PlateNumbers.normalize(plate);
        validateModel(model);

        if (VehicleRepository.findByPlate(plate).isPresent()) {
            throw new IllegalArgumentException(
                "Plate number already registered."
            );
        }

        VehicleRepository.add(userId, plate, model.trim());
    }

    public static void edit(int userId, String oldPlate,
                            String newPlate, String model)
            throws SQLException {

        oldPlate = PlateNumbers.normalize(oldPlate);
        newPlate = PlateNumbers.normalize(newPlate);

        validateModel(model);

        if (!oldPlate.equals(newPlate) &&
            VehicleRepository.findByPlate(newPlate).isPresent()) {

            throw new IllegalArgumentException(
                "Plate number already registered."
            );
        }

        int changed = VehicleRepository.edit(
            userId, oldPlate, newPlate, model.trim()
        );

        if (changed == 0) {
            throw new IllegalArgumentException(
                "Vehicle not found or no changes made."
            );
        }
    }

    public static void delete(int userId, String plate)
            throws SQLException {

        plate = PlateNumbers.normalize(plate);

        if (VehicleRepository.delete(userId, plate) == 0) {
            throw new IllegalArgumentException(
                "Vehicle not found in your account."
            );
        }
    }

    public static String list(int userId)
            throws SQLException {

        StringBuilder result = new StringBuilder();

        for (var vehicle : VehicleRepository.findMine(userId)) {

            result.append(vehicle.plate())
                  .append(" - ")
                  .append(vehicle.model())
                  .append("\n");
        }

        return result.length() == 0
            ? "You have no registered vehicles."
            : result.toString();
    }

    static void validateModel(String model) {

        if (model == null || model.isBlank()
                || model.length() > 100) {

            throw new IllegalArgumentException(
                "Enter a valid vehicle model."
            );
        }
    }
}