package controller;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarControllerValidationTest {

    @Test
    void rejectsBlankModel() {
        assertThrows(IllegalArgumentException.class,
            () -> CarController.validateModel("  "));
    }

    @Test
    void acceptsNormalModel() {
        assertDoesNotThrow(() -> CarController.validateModel("Toyota Corolla"));
    }
}