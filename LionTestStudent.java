import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LionTestStudent {
    @Test
    void testAnimalMethods() {
        Lion animal = new Lion("Buddy", 5, "Species", "Brown");
        assertEquals("Buddy", animal.getName());
        assertEquals(5, animal.getAge());
        assertTrue(animal.toString().contains("Species"));
        assertTrue(animal.toString().contains("Brown"));
        Lion copy = animal.clone();
        assertNotSame(animal, copy);
        assertEquals(animal, copy);
        assertEquals(animal.hashCode(), copy.hashCode());
        assertNotEquals(animal, new Lion("Other", 5, "Species", "Brown"));
        assertNotEquals(animal, null);
        assertDoesNotThrow(animal::move);
        assertDoesNotThrow(animal::makeSound);
    }
}
