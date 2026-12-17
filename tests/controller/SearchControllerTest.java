package controller;

import repository.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class SearchControllerTest {

    @Test
    void testExistingPlate() throws Exception {
        var vehicle = new VehicleRepository.Vehicle(
            1, 1, "ERB 12345", "Toyota Corolla"
        );

        var result = SearchController.search(
            "ERB 12345", plate -> Optional.of(vehicle)
        );

        assertEquals(vehicle, result.orElseThrow());
    }

    @Test
    void testUnregisteredPlate() throws Exception {
        var result = SearchController.search(
            "ERB 99999", plate -> Optional.empty()
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void testLowercasePlate() throws Exception {
        SearchController.search("erb 12345", plate -> {
            assertEquals("ERB 12345", plate);
            return Optional.empty();
        });
    }

    @Test
    void testNullPlate() {
        assertThrows(IllegalArgumentException.class,
            () -> SearchController.search(
                null, plate -> Optional.empty()
            ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "ABC", "??", "ERB!123"})
    void testInvalidPlate(String plate) {
        assertThrows(IllegalArgumentException.class,
            () -> SearchController.search(
                plate, value -> Optional.empty()
            ));
    }
}