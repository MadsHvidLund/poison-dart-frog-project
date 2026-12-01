package animals;

import Homes.Hole;
import itumulator.world.Location;
import itumulator.world.World;
import plants.Berry;
import plants.Grass;

import java.util.Random;
import java.util.*;
public class Bear extends Predator {
    boolean inHome = false;
    Set<Location> homeArea = new HashSet<>();

    public Bear(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
        preyTypes.add(Rabbit.class);
        preyTypes.add(Wolf.class);
        this.reproduceChance = 0.07;
        this.minDieAge = 40;
        this.maxDieAge = 45;
        this.eatChance = 0.3;
    }

    public static void spawn(int amount, World world) {

        int placed = 0;
        while (placed < amount) {
            Location tile = randomFreeTile(world);
            Bear bear = new Bear(5, false, "bear", 90, 90);
            world.setTile(tile, bear);
            bear.homeArea = world.getSurroundingTiles(tile, 1);
            bear.homeArea.add(tile);
            placed++;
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
    public void eat(World world) {
        Location loc = world.getLocation(this);
        if(!world.containsNonBlocking(loc)) {
            return;
        }
        Object o = world.getNonBlocking(loc);
        if (o instanceof Berry && this.energy < maxEnergy) {
            if (((Berry) o).eaten(world)) {
                this.increaseEnergy(10);
            }
        }
    }


    @Override
    protected boolean canEnter(Location loc) {
        return homeArea.contains(loc);
    }

    public void act(World world) {
        eat(world);
        if (!hunt(world)) {
            moveInArea(world);
        }
        age();

        checkDeath(world);
    }
}
