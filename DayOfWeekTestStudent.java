import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DayOfWeekTestStudent {
    @Test
    void testDiscounts() {
        assertEquals(7, DayOfWeek.values().length);
        for (DayOfWeek day : DayOfWeek.values()) {
            assertEquals(day.ordinal() < 5 ? 0.10 : 0.0, day.getDiscount(), 0.001);
        }
    }
}
