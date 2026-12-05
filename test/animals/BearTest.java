package animals;

import Carcass.Carcass;
import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Berry;

import static org.junit.jupiter.api.Assertions.*;

public class BearTest {

    @Test
    void bearKillsRabbitNextToIt() {
        World world = new World(7);
        Location start = new Location(3, 3);
        Bear.spawnAt(world, start);
        Bear bear = (Bear) world.getTile(start);
        bear.eatChance = 1;
        Location rabbitLocation = new Location(4, 3);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(rabbitLocation, rabbit);

        bear.hunt(world);

        assertFalse(world.contains(rabbit));
        assertTrue(world.getTile(rabbitLocation) instanceof Carcass);
    }

    @Test
    void bearKillsWolfNextToIt() {
        World world = new World(7);
        Location start = new Location(3, 3);
        Bear.spawnAt(world, start);
        Bear bear = (Bear) world.getTile(start);
        bear.eatChance = 1;
        Location wolfLocation = new Location(4, 3);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        world.setTile(wolfLocation, wolf);

        bear.hunt(world);

        assertFalse(world.contains(wolf));
        assertTrue(world.getTile(wolfLocation) instanceof Carcass);
    }

    @Test
    void bearEatsCarcassNextToIt() {
        int expectedEnergy = 55;
        World world = new World(7);
        Location start = new Location(3, 3);
        Bear.spawnAt(world, start);
        Bear bear = (Bear) world.getTile(start);
        bear.energy = 50;
        Carcass.spawn(world, 0, new Location(4, 3));

        bear.seekCarcass(world);

        assertEquals(expectedEnergy, bear.energy);
    }

    @Test
    void bearOnlyMovesInsideItsTerritory() {
        int territoryRadius = 2;
        World world = new World(15);
        Location start = new Location(7, 7);
        Bear.spawnAt(world, start);
        Bear bear = (Bear) world.getTile(start);
        bear.energy = 1000;
        boolean hasMoved = false;

        for (int i = 0; i < 100; i++) {
            bear.moveInArea(world);

            Location location = world.getLocation(bear);
            int distanceX = Math.abs(location.getX() - start.getX());
            int distanceY = Math.abs(location.getY() - start.getY());
            assertTrue(distanceX <= territoryRadius && distanceY <= territoryRadius, "Bear left its territory: (" + location.getX() + "," + location.getY() + ")");
            if (!location.equals(start)) {
                hasMoved = true;
            }
        }

        assertTrue(hasMoved, "Bear never moved");
    }

    @Test
    void bearDoesNotHuntRabbitOutsideItsTerritory() {
        World world = new World(15);
        Location start = new Location(7, 7);
        Bear.spawnAt(world, start);
        Bear bear = (Bear) world.getTile(start);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(10, 7), rabbit);

        boolean hunted = bear.hunt(world);

        assertFalse(hunted);
        assertEquals(start, world.getLocation(bear));
    }

    @Test
    void bearEatsBerriesFromBushNextToIt() {
        int expectedEnergy = 70;
        World world = new World(7);
        Location start = new Location(3, 3);
        Bear.spawnAt(world, start);
        Bear bear = (Bear) world.getTile(start);
        bear.energy = 50;
        Berry bush = new Berry();
        world.setTile(new Location(4, 3), bush);

        bear.seekBerries(world);

        assertEquals(expectedEnergy, bear.energy);
        assertFalse(bush.getHasBerries());
    }

    @Test
    void deadBearLeavesLargeCarcass() {
        String expectedImage = "carcass";
        World world = new World(7);
        Location start = new Location(3, 3);
        Bear.spawnAt(world, start);
        Bear bear = (Bear) world.getTile(start);

        bear.die(world);

        Carcass carcass = (Carcass) world.getTile(start);
        assertEquals(expectedImage, carcass.getInformation().getImageKey());
    }
}
