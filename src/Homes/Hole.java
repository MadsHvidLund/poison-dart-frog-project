package Homes;

import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;

public class Hole extends WorldObject implements NonBlocking{
    public void hole() {
    }

    public void act() {
    }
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
