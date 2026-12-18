package controller;

import java.util.concurrent.*;
import service.NotificationService;

public class NotificationController {

    private static final int CHECK_SECONDS = 2;
    private final NotificationService service = new NotificationService();

    public void setEnabled(boolean enabled) {
        service.setEnabled(enabled);
    }

    public void start(int userId) {
        ScheduledExecutorService timer = Executors.newSingleThreadScheduledExecutor();
        timer.scheduleWithFixedDelay(() -> {
            try {
                if (service.hasNewMessage(userId)) {
                    System.out.println("You have a new message!");
                }
            } catch (Exception e) {
                System.out.println("Notification error: " + e.getMessage());
            }
        }, 0, CHECK_SECONDS, TimeUnit.SECONDS);
    }
}