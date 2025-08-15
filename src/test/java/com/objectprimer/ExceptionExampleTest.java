package com.objectprimer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExceptionExampleTest {

    @Test
    void constructor_throws_exception_for_negative_numbers() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new ExceptionExample(-5)
        );

        assertTrue(exception.getMessage().contains("negative"));
    }

    @Test
    void constructor_succeeds_for_positive_numbers() {
        // Act
        ExceptionExample example = new ExceptionExample(10);

        // Assert
        assertEquals(10, example.getValue());
    }

    @Test
    void process_value_throws_exception_for_small_values() {
        // Arrange
        ExceptionExample example = new ExceptionExample(3);

        // Act & Assert
        CanNotFindFoo exception = assertThrows(
                CanNotFindFoo.class,
                () -> example.processValue()
        );

        assertTrue(exception.getMessage().contains("too small"));
    }

    @Test
    void process_value_succeeds_for_large_values() {
        // Arrange
        ExceptionExample example = new ExceptionExample(10);

        // Act & Assert (should not throw)
        assertDoesNotThrow(() -> example.processValue());
    }

    @Test
    void try_process_returns_false_for_small_values() {
        // Arrange
        ExceptionExample example = new ExceptionExample(3);

        // Act
        boolean result = example.tryProcess();

        // Assert
        assertFalse(result);
    }

    @Test
    void try_process_returns_true_for_large_values() {
        // Arrange
        ExceptionExample example = new ExceptionExample(10);

        // Act
        boolean result = example.tryProcess();

        // Assert
        assertTrue(result);
    }

}
