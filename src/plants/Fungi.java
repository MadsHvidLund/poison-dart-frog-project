package plants;

import Carcass.Carcass;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.World;

import java.awt.*;

public class Fungi extends WorldObject implements DynamicDisplayInformationProvider {
    int size;
    int radiusSize = 2;
    int decay;
    public Fungi() {

    }

    public static void spawn(World world, Location loc, int size) {
        Fungi fungi = new Fungi();
        world.setTile(loc, fungi);
        fungi.size = size;
        fungi.decay = lifetime(size);

    }
    private static int lifetime(int size) {
        return size == 1 ? 40 : 20;
    }

    public void decay(World world) {
        if(decay > 0) {
            decay--;
        }
        if(decay <= 0) world.delete(this);
    }

    public boolean spread(World world) {
        Location loc = world.getLocation(this);

        for (Carcass c : world.getAll(Carcass.class, world.getSurroundingTiles(loc, radiusSize))) {
            if(c.getHasFungi(world)) continue;
            c.gainFungi(world);
            decay = lifetime(size);
            return true;
        }
        return false;
    }

    @Override
    public DisplayInformation getInformation() {
        if(size == 1) {
            return new DisplayInformation(Color.white, "fungi");
        }
        return new DisplayInformation(Color.white, "fungi-small");
    }
    @Override
    public void act(World world) {
        if (spread(world)) return;
        decay(world);
    }
}
