package itumulator.simulator;
import java.util.*;

import itumulator.world.Location;
import itumulator.world.World;

/**
 * Fælles overklasse for alt der kan stå i verdenen: dyr, planter, huller og ådsler.
 * Giver alle klasserne den samme tilfældighedsgenerator og en metode til at finde et frit felt.
 */
public abstract class WorldObject implements Actor {
    protected static final Random rand = new Random();
    public WorldObject() {

    }
    /**
     * Finder et tilfældigt felt hvor der ikke står noget der fylder feltet (fx et dyr).
     * Bliver ved med at prøve indtil den finder et.
     */
    protected static Location randomFreeTile(World world) {
        int size = world.getSize();
        while (true) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (world.isTileEmpty(loc)) {
                return loc;
            }
        }
    }
    /** Gør ingenting. Alle klasser der nedarver fra WorldObject, skal implementere act().
     * act() er ansvarlig for at bestemme hvad det givne objekt kan gøre hver runde. */
    public void act(World world) {
    }

}
