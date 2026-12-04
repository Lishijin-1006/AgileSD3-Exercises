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
}