import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TicketTestStudent {
    @Test
    void testAgeBasedTicket() {
        Ticket child = new Ticket("Monday", 20, 10);
        assertEquals(16.0, child.calculatePrice(), 0.001);
        assertEquals(20.0, new Ticket("Sunday", 20, 30).calculatePrice(), 0.001);
        assertEquals(17.0, new Ticket("Friday", 20, 70).calculatePrice(), 0.001);
        assertTrue(child.toString().contains("16.00"));
        assertDoesNotThrow(child::displayTicketDetails);
    }

    @Test
    void testCustomerAndSeatDiscounts() {
        assertEquals(16.0, new Ticket(DayOfWeek.MONDAY, 20, 2, 1).calculatePrice(), 0.001);
        assertEquals(40.0, new Ticket(DayOfWeek.SUNDAY, 20, 3, 2).calculatePrice(), 0.001);
        assertEquals(16.0, new Ticket(DayOfWeek.MONDAY, 20, 4, 3).calculatePrice(), 0.001);
    }
}
