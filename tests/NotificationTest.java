package tests;
import controller.NotificationController;

public class NotificationTest {
    public static void main(String[] args) {
        new NotificationController().start(Integer.parseInt(args[0]));
    }
}