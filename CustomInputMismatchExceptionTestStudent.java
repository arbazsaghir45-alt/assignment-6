import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomInputMismatchExceptionTestStudent {
    @Test
    void testMessage() {
        assertEquals("Invalid", new CustomInputMismatchException("Invalid").getMessage());
    }
}
