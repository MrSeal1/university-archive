package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CalculatorTest {

    Calculator calculator = null;

    @BeforeEach
    void setup() {
        calculator = new Calculator();
    }

    @Test
    void addTwoNumbers() {
        assertEquals(4, calculator.addTwoNumbers(2,2));
    }

    @Test
    void failAddTwoNumbers() {
        assertEquals(5, calculator.addTwoNumbers(2,2));
    }

    @Test
    void assertFalseTest() {
        assertFalse(5 < 0);
    }
}