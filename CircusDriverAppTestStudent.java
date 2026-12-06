import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CircusDriverAppTestStudent {
    @Test
    void testTicketSample() {
        java.io.InputStream oldInput = System.in;
        java.io.PrintStream oldOutput = System.out;
        java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
        try {
            System.setIn(new java.io.ByteArrayInputStream(
                    "4\n20\n1\n1\n1\n2\ny\n1\n3\n1\n2\nn\n11\n".getBytes()));
            System.setOut(new java.io.PrintStream(output));
            CircusDriverApp.main(new String[0]);
            assertTrue(output.toString().contains("Final Total Amount: $68.00"));
        } finally {
            System.setIn(oldInput);
            System.setOut(oldOutput);
        }
    }
}
