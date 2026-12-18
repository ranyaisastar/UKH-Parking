package controller;

import java.sql.SQLException;

import model.Message;
import repository.MySqlMessageRepository;
import repository.VehicleRepository;
import service.MessageService;
import service.PlateNumbers;

public class MessageController {

    private static final MessageService SERVICE =
        new MessageService(new MySqlMessageRepository());

    public static void send(int senderId, String plate,
                            String body) throws SQLException {

        plate = PlateNumbers.normalize(plate);

        var vehicle = VehicleRepository.findByPlate(plate)
            .orElseThrow(() ->
                new IllegalArgumentException("Vehicle not found.")
            );

        int recipientId = vehicle.ownerId();

        if (senderId == recipientId) {
            throw new IllegalArgumentException(
                "You cannot send a message to yourself."
            );
        }

        SERVICE.send(senderId, recipientId, plate, body);
    }

    public static String inbox(int userId) {

        StringBuilder result = new StringBuilder();

        for (Message m : SERVICE.getInbox(userId)) {
            result.append(m.isRead() ? "  " : "* ")
                  .append("Car ").append(m.getPlate())
                  .append(" | ").append(m.getBody())
                  .append("\n");
        }

        return result.length() == 0
            ? "You have no messages."
            : result.toString();
    }

    public static void markAsRead(int messageId) {
        SERVICE.markAsRead(messageId);
    }
}