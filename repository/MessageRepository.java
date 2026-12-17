package repository;

import model.Message;
import java.util.List;

public interface MessageRepository {
    void save(Message message);
    List<Message> findByRecipient(int recipientId);
    void markAsRead(int messageId);
}