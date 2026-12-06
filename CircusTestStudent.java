import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CircusTestStudent {
    @Test
    void testCollectionsSortingAndSearching() {
        Circus circus = new Circus();
        Dog dog = new Dog("Zack", 2, "Dog", "White");
        Bird bird = new Bird("Amy", 5, "Bird", "Blue");
        circus.addAnimal(bird);
        circus.addAnimal(dog);
        circus.sortAnimalsByAge();
        assertEquals(dog, circus.getAnimals().get(0));
        circus.sortAnimalsByName();
        assertEquals(bird, circus.getAnimals().get(0));
        assertEquals(dog, circus.searchAnimalByName("zack"));
        assertNull(circus.searchAnimalByName("Missing"));
        Clerk clerk = new Clerk("Alex", 35, 10, "Sales");
        Arena arena = new Arena("Blue", 100, 50);
        circus.addPerson(clerk);
        circus.addBuilding(arena);
        assertEquals(clerk, circus.getPersons().get(0));
        assertEquals(arena, circus.getBuildings().get(0));
        Ticket ticket = circus.generateTicket("Monday", 20, 10);
        assertEquals(ticket, circus.getTickets().get(0));
        circus.addTicket(new Ticket("Sunday", 20, 30));
        assertEquals(2, circus.getTickets().size());
        assertDoesNotThrow(circus::displayAllAnimals);
        assertDoesNotThrow(circus::displayAllPersons);
        assertDoesNotThrow(circus::displayAllBuildings);
        assertDoesNotThrow(circus::displayAllTickets);
    }
}
