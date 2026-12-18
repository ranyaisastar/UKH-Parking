package repository;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class NotificationRepository {

    public int latestUnreadId(int userId) throws SQLException {
        String sql = "SELECT COALESCE(MAX(id), 0) FROM messages "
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

    public String latestUnreadText(int userId) throws SQLException {
        String sql = "SELECT plate, body FROM messages "
                   + "WHERE recipient_id = ? AND is_read = FALSE "
                   + "ORDER BY id DESC LIMIT 1";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, userId);
            try (ResultSet r = s.executeQuery()) {
                if (!r.next()) {
                    return "";
                }
                return "Vehicle " + r.getString("plate") + ": " + r.getString("body");
            }
        }
    }
}