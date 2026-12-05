package animals;

import Carcass.Carcass;
import Homes.Den;
import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WolfTest {

    private List<Wolf> findWolves(World world) {
        List<Wolf> wolves = new ArrayList<>();
        for (Object object : world.getEntities().keySet()) {
            if (object instanceof Wolf) {
                wolves.add((Wolf) object);
            }
        }
        return wolves;
    }

    @Test
    void loneWolfInDenDoesNotReproduce() {
        int expectedPackSize = 1;
        World world = new World(5);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        pack.setHome(new Location(2, 2));
        wolf.inHome = true;
        wolf.canReproduce = true;
        wolf.reproduceChance = 1;

        wolf.reproduce(world);

        assertEquals(expectedPackSize, pack.getMembers().size());
    }

    @Test
    void wolfWithPackMateOutsideDenDoesNotReproduce() {
        int expectedPackSize = 2;
        World world = new World(5);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        Wolf packMate = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        pack.add(packMate);
        pack.setHome(new Location(2, 2));
        wolf.inHome = true;
        wolf.canReproduce = true;
        wolf.reproduceChance = 1;

        wolf.reproduce(world);

        assertEquals(expectedPackSize, pack.getMembers().size());
    }

    @Test
    void wolfWithPackMateInDenReproduces() {
        int expectedPackSize = 3;
        World world = new World(5);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        Wolf packMate = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        pack.add(packMate);
        pack.setHome(new Location(2, 2));
        wolf.inHome = true;
        packMate.inHome = true;
        wolf.canReproduce = true;
        wolf.reproduceChance = 1;

        wolf.reproduce(world);

        assertEquals(expectedPackSize, pack.getMembers().size());
    }

    @Test
    void deadWolfIsRemovedFromWorldAndPack() {
        int expectedPackSize = 1;
        World world = new World(5);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 0, 90, 0);
        Wolf packMate = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        pack.add(packMate);
        world.setTile(new Location(2, 2), wolf);
        world.setTile(new Location(0, 0), packMate);

        wolf.checkDeath(world);

        assertFalse(world.contains(wolf));
        assertFalse(pack.getMembers().contains(wolf));
        assertEquals(expectedPackSize, pack.getMembers().size());
    }

    @Test
    void wolfKillsRabbitNextToIt() {
        World world = new World(5);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        world.setTile(new Location(2, 2), wolf);
        wolf.eatChance = 1;
        Location rabbitLocation = new Location(2, 3);
        Rabbit rabbit = new Rabbit(5, false, "rabbit", 90, 90, 0);
        world.setTile(rabbitLocation, rabbit);

        wolf.hunt(world);

        assertFalse(world.contains(rabbit));
        assertTrue(world.getTile(rabbitLocation) instanceof Carcass);
    }

    @Test
    void wolvesSpawnedTogetherAreInSamePack() {
        int expectedPackSize = 3;
        World world = new World(5);

        Wolf.spawn(3, world);

        List<Wolf> wolves = findWolves(world);
        Pack pack = wolves.get(0).pack;
        for (Wolf wolf : wolves) {
            assertSame(pack, wolf.pack);
        }
        assertEquals(expectedPackSize, pack.getMembers().size());
    }

    @Test
    void wolvesSpawnedSeparatelyAreInDifferentPacks() {
        int expectedPackSize = 2;
        int expectedWolvesInOtherPack = 2;
        World world = new World(5);
        Wolf.spawn(2, world);
        Pack firstPack = findWolves(world).get(0).pack;

        Wolf.spawn(2, world);

        int wolvesInOtherPack = 0;
        for (Wolf wolf : findWolves(world)) {
            if (wolf.pack != firstPack) {
                wolvesInOtherPack++;
            }
        }
        assertEquals(expectedPackSize, firstPack.getMembers().size());
        assertEquals(expectedWolvesInOtherPack, wolvesInOtherPack);
    }

    @Test
    void wolfMovesTowardPackLeader() {
        Location expectedLocation = new Location(3, 3);
        World world = new World(5);
        Pack pack = new Pack();
        Wolf leader = new Wolf(5, false, "wolf", 90, 90, 0);
        Wolf follower = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(leader);
        pack.add(follower);
        world.setTile(new Location(0, 0), leader);
        world.setTile(new Location(4, 4), follower);

        follower.moveTowardsPack(follower, world);

        assertEquals(expectedLocation, world.getLocation(follower));
    }

    @Test
    void packLeaderDigsDen() {
        World world = new World(5);
        Location location = new Location(2, 2);
        Pack pack = new Pack();
        Wolf leader = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(leader);
        world.setTile(location, leader);
        leader.burrowChance = 1;

        leader.burrow(world);

        assertTrue(world.getNonBlocking(location) instanceof Den);
        assertEquals(location, pack.getHome());
    }

    @Test
    void wolfThatIsNotLeaderDoesNotDigDen() {
        World world = new World(5);
        Location location = new Location(2, 2);
        Pack pack = new Pack();
        Wolf leader = new Wolf(5, false, "wolf", 90, 90, 0);
        Wolf follower = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(leader);
        pack.add(follower);
        world.setTile(new Location(0, 0), leader);
        world.setTile(location, follower);
        follower.burrowChance = 1;

        follower.burrow(world);

        assertFalse(world.containsNonBlocking(location));
        assertNull(pack.getHome());
    }

    @Test
    void wolvesFromDifferentPacksFight() {
        int expectedEnergy = 70;
        World world = new World(5);
        Pack pack = new Pack();
        Pack otherPack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        Wolf enemy = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        otherPack.add(enemy);
        world.setTile(new Location(2, 2), wolf);
        world.setTile(new Location(2, 3), enemy);

        wolf.checkFight(world);

        assertEquals(expectedEnergy, wolf.energy);
        assertEquals(expectedEnergy, enemy.energy);
    }

    @Test
    void wolvesFromSamePackDoNotFight() {
        int expectedEnergy = 90;
        World world = new World(5);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        Wolf packMate = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        pack.add(packMate);
        world.setTile(new Location(2, 2), wolf);
        world.setTile(new Location(2, 3), packMate);

        wolf.checkFight(world);

        assertEquals(expectedEnergy, wolf.energy);
        assertEquals(expectedEnergy, packMate.energy);
    }

    @Test
    void wolfMovesTowardDenAtNight() {
        Location expectedLocation = new Location(1, 1);
        World world = new World(5);
        Location denLocation = new Location(3, 3);
        world.setTile(denLocation, new Den());
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        pack.setHome(denLocation);
        world.setTile(new Location(0, 0), wolf);
        world.setNight();

        wolf.act(world);

        assertEquals(expectedLocation, world.getLocation(wolf));
    }

    @Test
    void wolfOnDenGoesInAtNight() {
        World world = new World(5);
        Location denLocation = new Location(2, 2);
        world.setTile(denLocation, new Den());
        Pack pack = new Pack();
        Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
        pack.add(wolf);
        pack.setHome(denLocation);
        world.setTile(denLocation, wolf);
        world.setNight();

        wolf.act(world);

        assertTrue(wolf.inHome);
        assertTrue(world.contains(wolf));
        assertFalse(world.isOnTile(wolf));
    }
}
