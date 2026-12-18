package service;

import java.sql.SQLException;
import repository.NotificationRepository;

/** Decides whether a user has an unread message they have not been told about yet. */
public class NotificationService {

    private final NotificationRepository repository;
    private volatile boolean enabled = true;
    // Remembers the newest announced message so it is not announced on every check.
    private int lastSeenId = 0;

    public NotificationService() {
    this(new NotificationRepository());
}

    public NotificationService(NotificationRepository repository) {
    this.repository = repository;
}

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean hasNewMessage(int userId) throws SQLException {
        if (!enabled) {
            return false;
        }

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