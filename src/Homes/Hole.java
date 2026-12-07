package Homes;

import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;

/**
 * Kaniner kan grave et kaninhul og sover i det om natten.
 * Hullet ligger på jorden (NonBlocking) så dyr kan stå oven på det.
 */
public class Hole extends WorldObject implements NonBlocking{

    public void act() {}
    /** Lægger et antal kaninhuller på tilfældige felter hvor der ikke allerede ligger noget på jorden. */
    public static void spawn(int amount, World world) {
        int size = world.getSize();
        int placed = 0;
        while (placed < amount) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (!world.containsNonBlocking(loc)) {
                world.setTile(loc, new Hole());
                placed++;
            }
        }
    }
}
