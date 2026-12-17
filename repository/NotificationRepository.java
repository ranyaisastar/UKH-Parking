package repository;

import java.sql.*;
import src.config.DatabaseConnection;

public class NotificationRepository {

    public int latestUnreadId(int userId) throws SQLException {
        String sql = "SELECT COALESCE(MAX(message_id), 0) FROM messages "
                   + "WHERE recipient_id = ? AND is_read = FALSE";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, userId);
            try (ResultSet r = s.executeQuery()) {
                r.next();
                return r.getInt(1);
            }
        }
    }
}

