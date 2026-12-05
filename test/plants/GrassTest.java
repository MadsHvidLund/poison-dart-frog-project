package plants;

import TestHelpers.WorldCounter;
import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GrassTest {

    @Test
    void grassSpreadsToNeighbourTiles() {
        World world = new World(5);
        Location location = new Location(2, 2);
        Grass grass = new Grass();
        world.setTile(location, grass);

        for (int i = 0; i < 1000; i++) {
            grass.grow(world);
        }

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        assertTrue(grassCount > 1, "Grass never spread");
        for (Object object : world.getEntities().keySet()) {
            if (object instanceof Grass) {
                Location grassLocation = world.getLocation(object);
                int distanceX = Math.abs(grassLocation.getX() - location.getX());
                int distanceY = Math.abs(grassLocation.getY() - location.getY());
                assertTrue(distanceX <= 1 && distanceY <= 1, "Grass spread too far: (" + grassLocation.getX() + "," + grassLocation.getY() + ")");
            }
        }
    }
}
