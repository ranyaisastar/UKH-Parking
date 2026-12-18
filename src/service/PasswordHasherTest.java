
package tests.service;

import org.junit.jupiter.api.Test;
import service.PasswordHasher;

import static org.junit.jupiter.api.Assertions.*;

class PasswordHasherTest {

    private final PasswordHasher hasher =
            new PasswordHasher();

    @Test
    void passwordIsNotStoredAsPlainText() throws Exception {
        String password = "Test1234";
        String hashed = hasher.hash(password);

        assertNotEquals(password, hashed);
    }

    @Test
    void correctPasswordIsAccepted() throws Exception {
        String password = "Test1234";
        String hashed = hasher.hash(password);

        assertTrue(hasher.matches(password, hashed));
    }

    @Test
    void incorrectPasswordIsRejected() throws Exception {
        String hashed = hasher.hash("Test1234");

        assertFalse(hasher.matches("Wrong123", hashed));
    }

    @Test
    void samePasswordProducesDifferentHashes() throws Exception {
        String first = hasher.hash("Test1234");
        String second = hasher.hash("Test1234");

        assertNotEquals(first, second);
    }

    @Test
    void passwordIsCaseSensitive() throws Exception {
        String hashed = hasher.hash("Test1234");

        assertFalse(hasher.matches("test1234", hashed));
    }
}
