package service;

import model.Message;
import repository.MessageRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MessageServiceTest {

    static class FakeRepository implements MessageRepository {
        final List<Message> saved = new ArrayList<>();

        public void save(Message m) { saved.add(m); }

        public List<Message> findByRecipient(int id) {
            List<Message> result = new ArrayList<>();
            for (Message m : saved) {
                if (m.getRecipientId() == id) result.add(m);
            }
            return result;
        }

        public void markAsRead(int id) { }
    }

    FakeRepository repo;
    MessageService service;

    @BeforeEach
    void setUp() {
        repo = new FakeRepository();
        service = new MessageService(repo);
    }

    @Test
    void sendsValidMessage() {
        service.send(1, 2, "ABC123", "Please move your car");
        assertEquals(1, repo.saved.size());
        assertEquals(2, repo.saved.get(0).getRecipientId());
    }

    @Test
    void trimsMessageText() {
        service.send(1, 2, "ABC123", "  hello  ");
        assertEquals("hello", repo.saved.get(0).getBody());
    }

    @Test
    void rejectsMessageToSelf() {
        assertThrows(IllegalArgumentException.class,
            () -> service.send(1, 1, "ABC123", "hi"));
        assertTrue(repo.saved.isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   "})
    void rejectsBlankMessages(String body) {
        assertThrows(IllegalArgumentException.class,
            () -> service.send(1, 2, "ABC123", body));
    }

    @Test
    void rejectsNullMessage() {
        assertThrows(IllegalArgumentException.class,
            () -> service.send(1, 2, "ABC123", null));
    }

    @Test
    void acceptsMessageOfExactly300Characters() {
        service.send(1, 2, "ABC123", "a".repeat(300));
        assertEquals(1, repo.saved.size());
    }

    @Test
    void rejectsMessageOf301Characters() {
        assertThrows(IllegalArgumentException.class,
            () -> service.send(1, 2, "ABC123", "a".repeat(301)));
    }

    @Test
    void inboxContainsOnlyMessagesForThatUser() {
        service.send(1, 2, "ABC123", "for user 2");
        service.send(1, 3, "XYZ789", "for user 3");
        assertEquals(1, service.getInbox(2).size());
    }
}