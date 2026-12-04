package ie.tus.junit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class GreetingServiceTest {

    @Test
    void testGreeting() {
        // Arrange
        GreetingService service = new GreetingService();
        // Act
        String result = service.getGreeting("Amit");
        // Assert
        assertEquals("Hello Amit!", result);
    }

    @Test
    void testGreetingWithAnotherName() {
        GreetingService service = new GreetingService();
        assertEquals("Hello Sam!", service.getGreeting("Sam"));
    }
}