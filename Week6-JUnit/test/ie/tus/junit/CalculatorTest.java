package ie.tus.junit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testAddWithNegative() {
        assertEquals(3, calculator.add(-2, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(6, calculator.subtract(10, 4));
    }

    @Test
    void testSubtractNegativeResult() {
        assertEquals(-4, calculator.subtract(3, 7));
    }

    @Test
    void testMultiply() {
        assertEquals(20, calculator.multiply(4, 5));
    }

    @Test
    void testMultiplyByZero() {
        assertEquals(0, calculator.multiply(8, 0));
    }
}