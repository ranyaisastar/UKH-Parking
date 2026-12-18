package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RanyaPlateNumbersTest {

    @Test
    void testRemoveExtraSpaces() {
        assertEquals(
            "ERB 12345",
            PlateNumbers.normalize("  erb   12345  ")
        );
    }
}