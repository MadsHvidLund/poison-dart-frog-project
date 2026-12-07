package plants;

import itumulator.executable.DisplayInformation;
import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import itumulator.executable.DynamicDisplayInformationProvider;

import java.awt.*;

/**
 * En bærbusk. Bjørne kan spise bærrene,
 * og så vokser der nye bær frem i starten af en ny dag.
 */
public class Berry extends WorldObject implements DynamicDisplayInformationProvider {
    private static final double GROW_CHANCE = 1;
    boolean hasBerries = true;

    /** Hver runde tjekker busken om bærrene skal vokse frem igen. */
    @Override
    public void act(World world) {
        regrow(world);
    }
    @Override
    public DisplayInformation getInformation() {
        if (hasBerries) {
            return new DisplayInformation(Color.white, "bush-berries");
        }
        return new DisplayInformation(Color.white, "bush");
    }

    /** Planter et antal buske på tilfældige frie felter. */
    public static void spawn(int amount, World world) {
        int placed = 0;
        while (placed < amount) {
            if (plant(world, randomFreeTile(world))) {
                placed++;
            }
        }
    }

    /** Er bærrene spist, vokser der nye frem i starten af den næste dag. */
    public void regrow(World world) {
        if(world.getCurrentTime() == 1 && !hasBerries && rand.nextDouble() < GROW_CHANCE) {
            hasBerries = true;
        }
    }

    public boolean getHasBerries() {
        if(hasBerries) {
            return true;
        }
        else {
            return false;
        }
    }



    /** Planter en busk på feltet hvis der ikke ligger noget på jorden. Giver true hvis det lykkedes. */
    private static boolean plant(World world, Location loc) {
        if (world.containsNonBlocking(loc)) {
            return false;
        }
        world.setTile(loc, new Berry());
        return true;
    }

    /** Et dyr spiser bærrene så busken er tom. Giver false hvis der ingen bær var. */
    public boolean eaten(World world) {
        if(!hasBerries) return false;
        this.hasBerries = false;
        return true;
    }

}
