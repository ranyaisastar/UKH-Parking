
package service;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import repository.NotificationRepository;

class NotificationServiceTest {

    private static class FakeRepository
            extends NotificationRepository {

        int latest;
        int calls;
        String message = "Please move your car.";

        @Override
        public int latestUnreadId(int userId) {
            calls++;
            return latest;
        }

        @Override
        public String latestUnreadText(int userId) {
            return message;
        }
    }

    private final FakeRepository fake = new FakeRepository();

    private final NotificationService service =
            new NotificationService(fake);

    @ParameterizedTest
    @CsvSource({"0, false", "1, true", "50, true"})
    void detectsUnreadMessages(int latestId, boolean expected)
            throws SQLException {

        fake.latest = latestId;

        assertEquals(expected, service.hasNewMessage(2));
    }

    @Test
    void doesNotRepeatSameMessage() throws SQLException {

        fake.latest = 1;

        assertTrue(service.hasNewMessage(2));
        assertFalse(service.hasNewMessage(2));
    }

    @Test
    void reportsNextMessage() throws SQLException {

        fake.latest = 1;
        service.hasNewMessage(2);

        fake.latest = 2;

        assertTrue(service.hasNewMessage(2));
    }

    @Test
    void staysQuietWhenOff() throws SQLException {

        fake.latest = 1;
        service.setEnabled(false);

        assertFalse(service.hasNewMessage(2));
        assertEquals(0, fake.calls);
    }

    @Test
    void detectsMessageAfterReEnabling() throws SQLException {

        fake.latest = 1;
        service.setEnabled(false);

        assertFalse(service.hasNewMessage(2));

        service.setEnabled(true);

        assertTrue(service.hasNewMessage(2));
    }

    @Test
    void returnsLatestMessageText() throws SQLException {

        assertEquals(
                "Please move your car.",
                service.latestMessageText(2)
        );
    }

    @Test
    void passesOnDatabaseError() {

        NotificationService broken =
                new NotificationService(
                        new NotificationRepository() {

                    @Override
                    public int latestUnreadId(int userId)
                            throws SQLException {

                        throw new SQLException("Database down");
                    }
                });

        assertThrows(
                SQLException.class,
                () -> broken.hasNewMessage(2)
        );
    }
}
