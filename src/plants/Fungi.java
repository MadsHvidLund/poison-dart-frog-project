package plants;

import Carcass.Carcass;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.World;

import java.awt.*;

/**
 * En svamp. Den kommer frem hvor et ådsel med svamp er forsvundet,
 * og spreder sig til ådsler i nærheden. Har den ingen ådsler at sprede sig til, dør den efter et stykke tid.
 */
public class Fungi extends WorldObject implements DynamicDisplayInformationProvider {
    int size;
    int radiusSize = 2;
    int decay;
    public Fungi() {

    }

    /** Sætter en svamp på et felt. Størrelse 1 giver en stor svamp, alt andet en lille. */
    public static void spawn(World world, Location loc, int size) {
        Fungi fungi = new Fungi();
        world.setTile(loc, fungi);
        fungi.size = size;
        fungi.decay = lifetime(size);

    }
    /** Hvor mange runder svampen lever: 40 for en stor svamp og 20 for en lille. */
    private static int lifetime(int size) {
        return size == 1 ? 40 : 20;
    }

    /** Tæller svampens levetid ned. Når den når nul, forsvinder svampen. */
    public void decay(World world) {
        if(decay > 0) {
            decay--;
        }
        if(decay <= 0) world.delete(this);
    }

    /**
     * Leder efter et ådsel uden svamp inden for 2 felter. Finder den et, får ådslet svamp,
     * og svampen får fuld levetid igen. Giver true hvis svampen spredte sig.
     */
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
    /** Hver runde prøver svampen at sprede sig. Lykkes det ikke, mister den lidt af sin levetid. */
    @Override
    public void act(World world) {
        if (spread(world)) return;
        decay(world);
    }
}
