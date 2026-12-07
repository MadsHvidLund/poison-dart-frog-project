package animals;

import Homes.Hole;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.World;
import plants.Berry;
import plants.Grass;

import java.awt.*;
import java.util.List;
import java.util.Random;
import java.util.*;
/**
 * En bjørnmhar sit eget område omkring det sted hvor den spawner, og bliver inden for det område.
 * Om dagen spiser den ådsler og bær eller jager kaniner eller ulve. Om natten sover den.
 */
public class Bear extends Predator implements DynamicDisplayInformationProvider {
    boolean inHome = false;
    Set<Location> homeArea = new HashSet<>();
    boolean isSleeping = false;


    public Bear(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);
        preyTypes.add(Rabbit.class);
        preyTypes.add(Wolf.class);
        this.reproduceChance = 0.07;
        this.minDieAge = 40;
        this.maxDieAge = 45;
        this.eatChance = 0.3;
        this.carcassSize = 1;
    }

    @Override
    public DisplayInformation getInformation() {
        if (isSleeping) {
            return new DisplayInformation(Color.white, "bear-sleeping");
        }
        return new DisplayInformation(Color.white, "bear");
    }

    /** Sætter et antal bjørne på tilfældige frie felter. */
    public static void spawn(int amount, World world) {
        int placed = 0;
        while (placed < amount) {
            spawnAt(world, randomFreeTile(world));
            placed++;
        }
    }

    /**
     * Sætter en bjørn på et bestemt felt. Feltet og alle felter
     * op til 2 skridt væk bliver bjørnens område.
     */
    public static void spawnAt(World world, Location tile) {
        Bear bear = new Bear(5, false, "bear", 90, 90, 1);
        world.setTile(tile, bear);
        bear.homeArea = world.getSurroundingTiles(tile, 2);
        bear.homeArea.add(tile);
    }

    /** Flytter bjørnen til et tilfældigt tomt felt inde i dens område. */
    public void moveInArea(World world) {
        if (this.energy <= 0) return;

        Location loc = world.getLocation(this);
        List<Location> options = new ArrayList<>();
        for (Location t : world.getEmptySurroundingTiles(loc)) {
            if (homeArea.contains(t)) {
                options.add(t);
            }
        }
        if (options.isEmpty()) return;

        world.move(this, options.get(rand.nextInt(options.size())));
        this.decreaseEnergy(2);

        if (this.age > 10) {
            this.canReproduce = true;
        }
    }

    /**
     * Leder efter en busk med bær i bjørnens område. Står bjørnen ved siden af, spiser den
     * bærrene og får 20 energi. Ellers går den et skridt mod busken. Giver false hvis der ingen bær er.
     */
    public boolean seekBerries(World world) {
        Location loc = world.getLocation(this);

        Berry bush = findNearest(world, Berry.class, homeArea, Berry::getHasBerries);
        if (bush == null) return false;

        Location bushLoc = world.getLocation(bush);
        if (distance(loc, bushLoc) <= 1) {
            if (bush.eaten(world)) {
                this.increaseEnergy(20);
            }
            return true;
        }
        return stepToward(world, bushLoc);
    }

    /** Bjørnen må kun gå ind på felter i sit eget område. */
    @Override
    protected boolean canEnter(Location loc) {
        return homeArea.contains(loc);
    }

    /**
     * Det bjørnen gør hver runde. Om dagen prøver den først at spise et ådsel, så bær og så at jage.
     * Kan den ingen af delene, går den rundt i sit område.
     */
    public void act(World world) {
        if (world.isDay()) {
            isSleeping = false;
            if (!seekCarcass(world) && !seekBerries(world) && !hunt(world)) moveInArea(world);
            age();
            checkDeath(world);
        }
        else{
            isSleeping = true;
        }
    }
}
