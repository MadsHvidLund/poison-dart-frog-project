package animals;

import Homes.Hole;
import itumulator.world.Location;
import itumulator.world.World;

import java.util.Random;
import java.util.*;
public class Bear extends Animals {
    private static final Random rand = new Random();
    double reproduceChance = 0.07;
    int minDieAge = 40;
    int maxDieAge = 45;
    double eatChance = 0.5;
    boolean inHome = false;
    Set<Location> homeArea = new HashSet<>();

    public Bear(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
    }

    public static void spawn(int amount, World world) {
        int size = world.getSize();
        int placed = 0;
        while (placed < amount) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (world.isTileEmpty(loc)) {
                Bear bear = new Bear(5, false, "bear", 90, 90);
                world.setTile(loc, bear);
                bear.homeArea = world.getSurroundingTiles(loc, 3);
                bear.homeArea.add(loc);
                placed++;
            }
        }
    }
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
    public void act(World world) {
        if (!world.contains(this)) return;
        moveInArea(world);
    }
}
