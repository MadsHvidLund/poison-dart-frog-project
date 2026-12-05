package Carcass;

import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Fungi;

import static org.junit.jupiter.api.Assertions.*;

public class CarcassTest {

    @Test
    void carcassDisappearsWhenDecayed() {
        World world = new World(3);
        Carcass carcass = Carcass.spawn(world, 0, new Location(1, 1));

        for (int i = 0; i < 21; i++) {
            carcass.act(world);
        }

        assertFalse(world.contains(carcass));
    }

    @Test
    void largeCarcassDecaysSlowerThanSmallCarcass() {
        World world = new World(3);
        Carcass smallCarcass = Carcass.spawn(world, 0, new Location(0, 0));
        Carcass largeCarcass = Carcass.spawn(world, 1, new Location(2, 2));

        for (int i = 0; i < 21; i++) {
            smallCarcass.act(world);
            largeCarcass.act(world);
        }

        assertFalse(world.contains(smallCarcass));
        assertTrue(world.contains(largeCarcass));
    }

    @Test
    void carcassDisappearsWhenEatenUp() {
        World world = new World(3);
        Carcass carcass = Carcass.spawn(world, 0, new Location(1, 1));

        for (int i = 0; i < 12; i++) {
            carcass.eat(world);
        }

        assertFalse(world.contains(carcass));
    }

    @Test
    void largeCarcassHasMoreMeatThanSmallCarcass() {
        World world = new World(3);
        Carcass smallCarcass = Carcass.spawn(world, 0, new Location(0, 0));
        Carcass largeCarcass = Carcass.spawn(world, 1, new Location(2, 2));

        for (int i = 0; i < 12; i++) {
            smallCarcass.eat(world);
            largeCarcass.eat(world);
        }

        assertFalse(world.contains(smallCarcass));
        assertTrue(world.contains(largeCarcass));
    }

    @Test
    void carcassWithFungiLeavesFungusWhenGone() {
        World world = new World(3);
        Location location = new Location(1, 1);
        Carcass carcass = Carcass.spawn(world, 0, location);
        carcass.gainFungi(world);

        for (int i = 0; i < 21; i++) {
            carcass.act(world);
        }

        assertTrue(world.getTile(location) instanceof Fungi);
    }

    @Test
    void carcassWithoutFungiLeavesNoFungus() {
        World world = new World(3);
        Location location = new Location(1, 1);
        Carcass carcass = Carcass.spawn(world, 0, location);
        carcass.gainFungiChance = 0;

        for (int i = 0; i < 21; i++) {
            carcass.act(world);
        }

        assertNull(world.getTile(location));
    }
}
