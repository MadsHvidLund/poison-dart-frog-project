package animals;

import Carcass.Carcass;
import Homes.Hole;
import TestHelpers.WorldCounter;
import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Grass;

import static org.junit.jupiter.api.Assertions.*;

public class RabbitTest {

    @Test
    void rabbitWithoutHoleDigsOne() {
        int expectedHoleCount = 1;
        World world = new World(5);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(2, 2), rabbit);
        rabbit.burrowChance = 1;

        rabbit.burrow(world);

        assertEquals(expectedHoleCount, WorldCounter.countObjectsOfType(world, Hole.class));
        assertNotNull(rabbit.rabbitsHole);
    }

    @Test
    void rabbitWithHoleDoesNotDigAnother() {
        int expectedHoleCount = 1;
        World world = new World(5);
        Hole sharedHole = new Hole();
        world.setTile(new Location(0, 0), sharedHole);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(2, 2), rabbit);
        rabbit.rabbitsHole = sharedHole;
        rabbit.burrowChance = 1;

        rabbit.burrow(world);

        assertEquals(expectedHoleCount, WorldCounter.countObjectsOfType(world, Hole.class));
        assertSame(sharedHole, rabbit.rabbitsHole);
    }

    @Test
    void babyRabbitKeepsItsHoleWhenGrowingUp() {
        World world = new World(5);
        Hole hole = new Hole();
        world.setTile(new Location(0, 0), hole);
        BabyRabbit baby = new BabyRabbit(4, false, "BabyRabbit", 100, 100, 0);
        world.setTile(new Location(2, 2), baby);
        baby.rabbitsHole = hole;

        baby.act(world);

        Rabbit adult = null;
        for (Object object : world.getEntities().keySet()) {
            if (object instanceof Rabbit && !(object instanceof BabyRabbit)) {
                adult = (Rabbit) object;
            }
        }
        assertNotNull(adult);
        assertSame(hole, adult.rabbitsHole);
    }

    @Test
    void rabbitDoesNotMoveIntoWolfDen() {
        World world = new World(5);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        world.setTile(new Location(2, 2), wolf);
        wolf.burrowChance = 1;
        wolf.burrow(world);
        world.delete(wolf);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(3, 3), rabbit);

        rabbit.moveToHole(world);

        assertNull(rabbit.rabbitsHole);
    }

    @Test
    void rabbitWithoutEnergyDies() {
        World world = new World(5);
        Location location = new Location(2, 2);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 0, 90, 0);
        world.setTile(location, rabbit);

        rabbit.checkDeath(world);

        assertFalse(world.contains(rabbit));
        assertTrue(world.getTile(location) instanceof Carcass);
    }

    @Test
    void deadRabbitLeavesSmallCarcass() {
        String expectedImage = "carcass-small";
        World world = new World(5);
        Location location = new Location(2, 2);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(location, rabbit);

        rabbit.die(world);

        Carcass carcass = (Carcass) world.getTile(location);
        assertEquals(expectedImage, carcass.getInformation().getImageKey());
    }

    @Test
    void rabbitEatsGrassItStandsOn() {
        int expectedEnergy = 70;
        World world = new World(5);
        Location location = new Location(2, 2);
        Grass grass = new Grass();
        world.setTile(location, grass);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 50, 90, 0);
        world.setTile(location, rabbit);

        rabbit.seekGrass(world);

        assertFalse(world.contains(grass));
        assertEquals(expectedEnergy, rabbit.energy);
    }

    @Test
    void rabbitLosesMaxEnergyWhenAging() {
        int expectedMaxEnergy = 88;
        int expectedEnergy = 88;
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);

        rabbit.age();

        assertEquals(expectedMaxEnergy, rabbit.maxEnergy);
        assertEquals(expectedEnergy, rabbit.energy);
    }

    @Test
    void rabbitWithNeighbourReproduces() {
        int expectedBabyCount = 1;
        int expectedEnergy = 60;
        World world = new World(5);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        Rabbit neighbour = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(2, 2), rabbit);
        world.setTile(new Location(2, 3), neighbour);
        rabbit.canReproduce = true;
        rabbit.reproduceChance = 1;

        rabbit.reproduce(world);

        assertEquals(expectedBabyCount, WorldCounter.countObjectsOfType(world, BabyRabbit.class));
        assertEquals(expectedEnergy, rabbit.energy);
    }

    @Test
    void loneRabbitDoesNotReproduce() {
        int expectedBabyCount = 0;
        int expectedEnergy = 90;
        World world = new World(5);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(2, 2), rabbit);
        rabbit.canReproduce = true;
        rabbit.reproduceChance = 1;

        rabbit.reproduce(world);

        assertEquals(expectedBabyCount, WorldCounter.countObjectsOfType(world, BabyRabbit.class));
        assertEquals(expectedEnergy, rabbit.energy);
    }

    @Test
    void rabbitSharesExistingHole() {
        World world = new World(7);
        Hole hole = new Hole();
        world.setTile(new Location(0, 0), hole);
        Rabbit owner = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(6, 6), owner);
        owner.rabbitsHole = hole;
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(2, 2), rabbit);

        rabbit.moveToHole(world);

        assertSame(hole, rabbit.rabbitsHole);
        assertSame(owner.rabbitsHole, rabbit.rabbitsHole);
    }

    @Test
    void rabbitMovesTowardItsHoleAtNight() {
        Location expectedLocation = new Location(2, 2);
        World world = new World(5);
        Hole hole = new Hole();
        world.setTile(new Location(4, 4), hole);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(new Location(1, 1), rabbit);
        rabbit.rabbitsHole = hole;
        world.setNight();

        rabbit.act(world);

        assertEquals(expectedLocation, world.getLocation(rabbit));
    }

    @Test
    void rabbitOnItsHoleGoesInAtNight() {
        World world = new World(5);
        Location holeLocation = new Location(2, 2);
        Hole hole = new Hole();
        world.setTile(holeLocation, hole);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(holeLocation, rabbit);
        rabbit.rabbitsHole = hole;
        world.setNight();

        rabbit.act(world);

        assertTrue(rabbit.inHole);
        assertTrue(world.contains(rabbit));
        assertFalse(world.isOnTile(rabbit));
    }

    @Test
    void rabbitComesOutOfHoleInTheMorning() {
        World world = new World(5);
        Location holeLocation = new Location(2, 2);
        Hole hole = new Hole();
        world.setTile(holeLocation, hole);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(holeLocation, rabbit);
        rabbit.rabbitsHole = hole;
        rabbit.moveToHole(world);
        world.setDay();

        rabbit.act(world);

        assertFalse(rabbit.inHole);
        assertTrue(world.isOnTile(rabbit));
        assertEquals(holeLocation, world.getLocation(rabbit));
    }
}
