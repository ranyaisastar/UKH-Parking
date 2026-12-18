package service;

import java.sql.SQLException;
import repository.NotificationRepository;

public class NotificationService {

    private final NotificationRepository repository = new NotificationRepository();
    private volatile boolean enabled = true;
    private int lastSeenId = 0;

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean hasNewMessage(int userId) throws SQLException {
        if (!enabled) return false;

        int latest = repository.latestUnreadId(userId);
        boolean isNew = latest > lastSeenId;
        if (isNew) {
            lastSeenId = latest;
        }
        return isNew;
    }
     public String latestMessageText(int userId) throws SQLException {
        return repository.latestUnreadText(userId);
    }
}