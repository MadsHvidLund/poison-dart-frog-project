package Homes;

import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;

/**
 * En ulvehule som en ulveflok går ind i om natten.
 * Den ligger på jorden (NonBlocking) så dyr kan stå oven på den.
 */
public class Den extends WorldObject implements NonBlocking {
    public void act() {}
    /** Lægger et antal ulvehuler på tilfældige felter hvor der ikke allerede ligger noget på jorden. */
    public static void spawn(int amount, World world) {
        int size = world.getSize();
        int placed = 0;
        while (placed < amount) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (!world.containsNonBlocking(loc)) {
                world.setTile(loc, new Den());
                placed++;
            }
        }
    }
}
