package controller;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.swing.SwingUtilities;

import presentation.NotificationScreen;
import service.NotificationService;

public class NotificationController {

    private static final int CHECK_SECONDS = 2;

    private final NotificationService service =
        new NotificationService();

    private final NotificationScreen screen =
        new NotificationScreen();

    private ScheduledExecutorService timer;
    private volatile boolean running;

    public void setEnabled(boolean enabled) {
        service.setEnabled(enabled);
    }

    public synchronized void start(int userId) {

        if (running) {
            return;
        }

        running = true;

        timer = Executors.newSingleThreadScheduledExecutor();

        timer.scheduleWithFixedDelay(() -> {

            try {

                if (service.hasNewMessage(userId)) {

                    String text =
                        service.latestMessageText(userId);

                    SwingUtilities.invokeLater(() -> {

                        if (running) {
                            screen.showNewMessage(
                                text,
                                () -> screen.showMessage(text)
                            );
                        }
                    });
                }

            } catch (Exception e) {

                System.out.println(
                    "Notification error: " + e.getMessage()
                );
            }

        }, 0, CHECK_SECONDS, TimeUnit.SECONDS);
    }

    public synchronized void stop() {

        running = false;

        if (timer != null) {
            timer.shutdownNow();
            timer = null;
        }
    }
}