package model;

import java.time.LocalDateTime;

public class Message {
    private int id;
    private final int senderId;
    private final int recipientId;
    private final String plate;
    private final String body;
    private boolean read;
    private LocalDateTime sentAt;

    public Message(int senderId, int recipientId, String plate, String body) {
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.plate = plate;
        this.body = body;
    }

    public Message(int id, int senderId, int recipientId, String plate,
                   String body, boolean read, LocalDateTime sentAt) {
        this(senderId, recipientId, plate, body);
        this.id = id;
        this.read = read;
        this.sentAt = sentAt;
    }

    public int getId() { return id; }
    public int getSenderId() { return senderId; }
    public int getRecipientId() { return recipientId; }
    public String getPlate() { return plate; }
    public String getBody() { return body; }
    public boolean isRead() { return read; }
    public LocalDateTime getSentAt() { return sentAt; }
}