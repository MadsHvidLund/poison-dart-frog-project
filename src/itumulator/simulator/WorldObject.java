package itumulator.simulator;
import java.util.*;

import itumulator.world.Location;
import itumulator.world.World;

public abstract class WorldObject implements Actor {
    protected static final Random rand = new Random();
    public WorldObject() {

    }
    protected static Location randomFreeTile(World world) {
        int size = world.getSize();
        while (true) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (world.isTileEmpty(loc)) {
                return loc;
            }
        }
    }
    public void act(World world) {
    }

}
