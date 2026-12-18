package controller;

import model.Message;
import repository.MySqlMessageRepository;
import service.MessageService;
import service.PlateNumbers;

public class MessageController {

    private static final MessageService SERVICE =
        new MessageService(new MySqlMessageRepository());

    public static void send(int senderId, int recipientId,
                            String plate, String body) {

        plate = PlateNumbers.normalize(plate);
        SERVICE.send(senderId, recipientId, plate, body);
    }

    public static String inbox(int userId) {

        StringBuilder result = new StringBuilder();

        for (Message m : SERVICE.getInbox(userId)) {
            result.append(m.isRead() ? "  " : "* ")
                  .append("Car ").append(m.getPlate())
                  .append(" | from user ").append(m.getSenderId())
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