
package service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import model.Message;
import org.junit.jupiter.api.Test;
import repository.MessageRepository;

class DhuhaMessageServiceTest {

    private static class FakeMessages
            implements MessageRepository {

        int markedAsRead = -1;
        int requestedUserId = -1;

        @Override
        public void save(Message message) {
        }

        @Override
        public List<Message> findByRecipient(int userId) {

            requestedUserId = userId;
            return List.of();
        }

        @Override
        public void markAsRead(int messageId) {

            markedAsRead = messageId;
        }
    }

    private final FakeMessages fake = new FakeMessages();

    private final MessageService service =
            new MessageService(fake);

    @Test
    void markAsReadPassesTheMessageId() {

        service.markAsRead(7);

        assertEquals(7, fake.markedAsRead);
    }

    @Test
    void emptyInboxReturnsNoMessages() {

        assertTrue(service.getInbox(2).isEmpty());
        assertEquals(2, fake.requestedUserId);
    }
}
