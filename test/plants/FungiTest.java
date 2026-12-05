package plants;

import Carcass.Carcass;
import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FungiTest {

    @Test
    void fungusSpreadsToCarcassTwoTilesAway() {
        World world = new World(7);
        Location location = new Location(3, 3);
        Fungi.spawn(world, location, 0);
        Fungi fungus = (Fungi) world.getTile(location);
        Carcass carcass = Carcass.spawn(world, 0, new Location(5, 3));

        fungus.act(world);

        assertTrue(carcass.getHasFungi(world));
    }

    @Test
    void fungusDoesNotReachCarcassThreeTilesAway() {
        World world = new World(7);
        Location location = new Location(3, 3);
        Fungi.spawn(world, location, 0);
        Fungi fungus = (Fungi) world.getTile(location);
        Carcass carcass = Carcass.spawn(world, 0, new Location(6, 3));

        fungus.act(world);

        assertFalse(carcass.getHasFungi(world));
    }

    @Test
    void fungusThatSpreadsGetsNewLifetime() {
        int expectedDecay = 20;
        World world = new World(7);
        Location location = new Location(3, 3);
        Fungi.spawn(world, location, 0);
        Fungi fungus = (Fungi) world.getTile(location);
        fungus.decay = 1;
        Carcass.spawn(world, 0, new Location(4, 3));

        fungus.act(world);

        assertTrue(world.contains(fungus));
        assertEquals(expectedDecay, fungus.decay);
    }

    @Test
    void fungusWithoutCarcassesDiesAfterAWhile() {
        World world = new World(7);
        Location location = new Location(3, 3);
        Fungi.spawn(world, location, 0);
        Fungi fungus = (Fungi) world.getTile(location);

        for (int i = 0; i < 20; i++) {
            fungus.act(world);
        }

        assertFalse(world.contains(fungus));
    }

    @Test
    void largeFungusLivesLongerThanSmallFungus() {
        World world = new World(7);
        Location smallLocation = new Location(0, 0);
        Location largeLocation = new Location(6, 6);
        Fungi.spawn(world, smallLocation, 0);
        Fungi.spawn(world, largeLocation, 1);
        Fungi smallFungus = (Fungi) world.getTile(smallLocation);
        Fungi largeFungus = (Fungi) world.getTile(largeLocation);

        for (int i = 0; i < 20; i++) {
            smallFungus.act(world);
            largeFungus.act(world);
        }

        assertFalse(world.contains(smallFungus));
        assertTrue(world.contains(largeFungus));
    }
}
