package repository;

import src.config.DatabaseConnection;
import model.Message;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySqlMessageRepository implements MessageRepository {

    @Override
    public void save(Message m) {
        String sql = "INSERT INTO messages (sender_id, recipient_id, plate, body) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, m.getSenderId());
            ps.setInt(2, m.getRecipientId());
            ps.setString(3, m.getPlate());
            ps.setString(4, m.getBody());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not save message", e);
        }
    }

    @Override
    public List<Message> findByRecipient(int recipientId) {
        String sql = "SELECT * FROM messages WHERE recipient_id = ? ORDER BY sent_at DESC";
        List<Message> result = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, recipientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(new Message(
                        rs.getInt("id"), rs.getInt("sender_id"), rs.getInt("recipient_id"),
                        rs.getString("plate"), rs.getString("body"), rs.getBoolean("is_read"),
                        rs.getTimestamp("sent_at").toLocalDateTime()));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not load messages", e);
        }
        return result;
    }

    @Override
    public void markAsRead(int messageId) {
        String sql = "UPDATE messages SET is_read = TRUE WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, messageId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not update message", e);
        }
    }
}