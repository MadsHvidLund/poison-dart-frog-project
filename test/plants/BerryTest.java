package plants;

import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BerryTest {

    @Test
    void berriesDoNotGrowBackRightAway() {
        World world = new World(3);
        Berry bush = new Berry();
        world.setTile(new Location(1, 1), bush);
        bush.eaten(world);

        bush.act(world);

        assertFalse(bush.getHasBerries());
    }

    @Test
    void berriesGrowBackLater() {
        World world = new World(3);
        Berry bush = new Berry();
        world.setTile(new Location(1, 1), bush);
        bush.eaten(world);
        world.step();

        bush.act(world);

        assertTrue(bush.getHasBerries());
    }
}
