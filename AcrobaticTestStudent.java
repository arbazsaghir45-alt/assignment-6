import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AcrobaticTestStudent {
    @Test
    void testPersonMethods() {
        Acrobatic person = new Acrobatic("Alex", 35, 10, "Circus employee");
        assertEquals("Alex", person.getName());
        assertEquals(35, person.getAge());
        assertEquals(10, person.getYearsWorked());
        assertEquals("Circus employee", person.getJob());
        assertEquals("Name: Alex\nAge: 35\nYears Worked: 10\nJob: Circus employee", person.toString());
    }
}
