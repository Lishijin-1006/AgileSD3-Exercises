package ie.tus.tdd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testDivideReturnsCorrectResult() {
        assertEquals(4, calculator.divide(12, 3));
    }
    @Test
    void testDivideByZeroIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(12, 0));
    }
    @Test
    void testDivideNegative() {
        assertEquals(-4, calculator.divide(-12, 3));
    }

    @Test
    void testDivideRoundsDown() {
        assertEquals(3, calculator.divide(7, 2));
    }

    @Test
    void testDivideZeroByNumber() {
        assertEquals(0, calculator.divide(0, 5));
    }
}