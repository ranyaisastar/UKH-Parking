package repository;

import config.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VehicleRepository {

    public record Vehicle(
        int id, int ownerId, String plate, String model
    ) {}

    private static Connection connect() throws SQLException {

        try {
            Connection connection =
                DatabaseConnection.getConnection();

            if (connection == null) {
                throw new SQLException("Connection unavailable.");
            }

            return connection;

        } catch (Exception e) {
            throw new SQLException(
                "Database connection failed.", e
            );
        }
    }

    private static int update(String sql, Object... values)
            throws SQLException {

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                stmt.setObject(i + 1, values[i]);
            }

            return stmt.executeUpdate();
        }
    }

    public static void add(int ownerId, String plate,
                           String model) throws SQLException {

        update(
            "INSERT INTO vehicles (owner_id, plate, model) " +
            "VALUES (?, ?, ?)",
            ownerId, plate, model
        );
    }

    public static int edit(int ownerId, String oldPlate,
                           String newPlate, String model)
            throws SQLException {

        return update(
            "UPDATE vehicles SET plate = ?, model = ? " +
            "WHERE owner_id = ? AND plate = ?",
            newPlate, model, ownerId, oldPlate
        );
    }

    public static int delete(int ownerId, String plate)
            throws SQLException {

        return update(
            "DELETE FROM vehicles WHERE owner_id = ? AND plate = ?",
            ownerId, plate
        );
    }

    private static Vehicle readVehicle(ResultSet rs)
            throws SQLException {

        return new Vehicle(
            rs.getInt("id"),
            rs.getInt("owner_id"),
            rs.getString("plate"),
            rs.getString("model")
        );
    }

    public static List<Vehicle> findMine(int ownerId)
            throws SQLException {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql =
            "SELECT * FROM vehicles WHERE owner_id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ownerId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    vehicles.add(readVehicle(rs));
                }
            }
        }

        return vehicles;
    }

    public static Optional<Vehicle> findByPlate(String plate)
            throws SQLException {

        String sql =
            "SELECT * FROM vehicles WHERE plate = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, plate);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(readVehicle(rs));
                }
            }
        }

        return Optional.empty();
    }
}