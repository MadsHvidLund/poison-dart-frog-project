package plants;

import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import java.util.*;

/**
 * Græs. Det breder sig langsomt til nabofelterne, og kaniner kan spise det.
 * Græsset ligger på jorden (NonBlocking) så dyr kan stå oven på det.
 */
public class Grass extends WorldObject implements NonBlocking {
    private static final Random rand = new Random();
    private static final double GROW_CHANCE = 0.03;
    private static final int MIN_GRASS = 2;
    private static final int REGROW_AMOUNT = 2;

    /** Hver runde kan græsset brede sig. */
    @Override
    public void act(World world) {
        grow(world);
    }

    /** Planter et antal græs på tilfældige felter hvor der ikke allerede ligger noget på jorden. */
    public static void spawn(int amount, World world) {
        int size = world.getSize();
        int placed = 0;
        while (placed < amount) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (plant(world, loc)) {
                placed++;
            }
        }
    }

    /**
     * Med en lille chance breder græsset sig til et tilfældigt nabofelt
     * hvor der ikke allerede ligger noget på jorden.
     */
    public void grow(World world) {
        if (rand.nextDouble() >= GROW_CHANCE) {
            return;
        }

        List<Location> freeTiles = new ArrayList<>();
        for (Location loc : world.getSurroundingTiles(world.getLocation(this))) {
            if (!world.containsNonBlocking(loc)) {
                freeTiles.add(loc);
            }
        }

        if (freeTiles.isEmpty()) {
            return;
        }

        Location target = freeTiles.get(rand.nextInt(freeTiles.size()));
        plant(world, target);
    }

    /** Planter græs på feltet hvis der ikke ligger noget på jorden. Giver true hvis det lykkedes. */
    private static boolean plant(World world, Location loc) {
        if (world.containsNonBlocking(loc)) {
            return false;
        }
        world.setTile(loc, new Grass());
        return true;
    }


    /** Tæller hvor meget græs der er i verdenen. */
    public static int count(World world) {
        int count = 0;
        for (Object o : world.getEntities().keySet()) {
            if (o instanceof Grass) {
                count++;
            }
        }
        return count;
    }

    /**
     * Græsset bliver spist og forsvinder. Er der næsten intet græs tilbage,
     * kommer der lidt nyt græs tilfældige steder så det ikke slipper op.
     */
    public void eaten(World world) {
        world.delete(this);
        if (count(world) <= MIN_GRASS) {
            spawn(REGROW_AMOUNT, world);
        }
    }

}
