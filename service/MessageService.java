package service;

import model.Message;
import repository.MessageRepository;
import java.util.List;

public class MessageService {
    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public void send(int senderId, int recipientId, String plate, String body) {
        if (senderId == recipientId) throw new IllegalArgumentException("You cannot message yourself");
        if (body == null || body.isBlank()) throw new IllegalArgumentException("Message is empty");
        if (body.length() > 300) throw new IllegalArgumentException("Message is too long");
        repository.save(new Message(senderId, recipientId, plate, body.trim()));
    }

    public List<Message> getInbox(int userId) {
        return repository.findByRecipient(userId);
    }

    public void markAsRead(int messageId) {
        repository.markAsRead(messageId);
    }
}