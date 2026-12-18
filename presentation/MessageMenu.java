package presentation;

import controller.MessageController;
import javax.swing.JOptionPane;

public class MessageMenu {

    private static final int SEND = 0;
    private static final int INBOX = 1;
    private static final int BACK = 2;

    public static void show(int userId) {

        String[] options = {
            "Send Message",
            "View Inbox",
            "Back"
        };

        while (true) {

            int choice = JOptionPane.showOptionDialog(
                null,
                "Messages",
                "UKH Parking",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[SEND]
            );

            if (choice == JOptionPane.CLOSED_OPTION ||
                choice == BACK) {
                return;
            }

            switch (choice) {

                case SEND -> {
                    String plate = JOptionPane.showInputDialog(
                        "Enter the vehicle plate number:"
                    );

                    if (plate != null) {
                        contact(userId, plate);
                    }
                }

                case INBOX -> {
                    try {
                        JOptionPane.showMessageDialog(
                            null,
                            MessageController.inbox(userId)
                        );
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(
                            null, "Unable to load messages."
                        );
                    }
                }
            }
        }
    }

    public static void contact(int userId, String plate) {

        String body = JOptionPane.showInputDialog(
            "Enter your message for vehicle " + plate + ":"
        );

        if (body == null) {
            return;
        }

        try {

            MessageController.send(userId, plate, body);

            JOptionPane.showMessageDialog(
                null, "Message sent successfully."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                null, e.getMessage()
            );
        }
    }
}