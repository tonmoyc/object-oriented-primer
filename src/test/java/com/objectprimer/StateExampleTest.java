package com.objectprimer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StateExampleTest {

    private StateExample stateExample;

    @BeforeEach
    void setUp() {
        // Arrange - Create object in known state before each test
        stateExample = new StateExample(10, "Test");
    }

    @Test
    void you_can_start_with_a_given_number() {
        // Act & Assert - No action needed, just verify initial state
        assertEquals(10, stateExample.getSomeNumber());
        assertEquals("Test", stateExample.getSomeString());
    }

    @Test
    void you_can_change_the_number() {
        // Arrange (done in setUp)
        // Act
        stateExample.setSomeNumber(25);

        // Assert
        assertEquals(25, stateExample.getSomeNumber());
    }

    @Test
    void you_can_access_constant_value() {
        // Act
        int constantValue = StateExample.getConstantNumber();

        // Assert
        assertEquals(42, constantValue);
    }

    @Test
    void you_can_access_another_instances_private_property() {
        // Arrange
        StateExample other = new StateExample(99, "Other");

        // Act
        int otherNumber = stateExample.getSomeNumberFrom(other);

        // Assert
        assertEquals(99, otherNumber);
    }

}
