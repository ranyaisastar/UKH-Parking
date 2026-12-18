package presentation;

import controller.MessageController;
import java.util.Scanner;

public class MessageMenu {

    public static void show(int userId, Scanner in) {
        while (true) {
            System.out.println("\n--- Messages ---");
            System.out.println("1. Send a message");
            System.out.println("2. View my inbox");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> send(userId, in);
                    case "2" -> System.out.println(MessageController.inbox(userId));
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void send(int userId, Scanner in) {
        System.out.print("Car number of the blocking car: ");
        String plate = in.nextLine();

        System.out.print("Recipient user id: ");
        int recipientId;
        try {
            recipientId = Integer.parseInt(in.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid number.");
        }

        System.out.print("Message: ");
        String body = in.nextLine();

        MessageController.send(userId, recipientId, plate, body);
        System.out.println("Message sent.");
    }
}