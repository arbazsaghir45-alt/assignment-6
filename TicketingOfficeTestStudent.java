import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TicketingOfficeTestStudent {
    @Test
    void testBuildingMethods() {
        TicketingOffice building = new TicketingOffice("Blue", 100, 50);
        assertEquals("Blue", building.getColor());
        assertEquals(100.0, building.getLength(), 0.001);
        assertEquals(50.0, building.getWidth(), 0.001);
        assertEquals("Ticketing Office", building.getBuildingType());
        building.setColor("Red");
        building.setSize(80, 40);
        building.setBuildingType("New Type");
        assertEquals("Red", building.getColor());
        assertEquals(80.0, building.getLength(), 0.001);
        assertEquals(40.0, building.getWidth(), 0.001);
        assertEquals("New Type", building.getBuildingType());
        assertTrue(building.toString().contains("Red"));
    }
}
