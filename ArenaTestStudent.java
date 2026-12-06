import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArenaTestStudent {
    @Test
    void testBuildingMethods() {
        Arena building = new Arena("Blue", 100, 50);
        assertEquals("Blue", building.getColor());
        assertEquals(100.0, building.getLength(), 0.001);
        assertEquals(50.0, building.getWidth(), 0.001);
        assertEquals("Arena", building.getBuildingType());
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
