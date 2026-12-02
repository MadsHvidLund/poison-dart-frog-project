package animals;

import itumulator.simulator.Actor;
import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.World;

import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;
import Carcass.Carcass;


public abstract class Animals extends WorldObject implements Actor {
    int age;
    boolean canReproduce;
    String name;
    int energy;
    int maxEnergy;
    int minDieAge;
    int maxDieAge;
    double reproduceChance;
    int carcassSize;

    public Animals(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        this.age = age;
        this.canReproduce = canReproduce;
        this.name = name;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.carcassSize = carcassSize;
    }

    public void die(World world) {
        if (!world.isOnTile(this)) {
            world.delete(this);
            return;
        }
        Location loc = world.getLocation(this);
        int size = this.getCarcassSize();
        world.delete(this);
        Carcass.spawn(world, size, loc);
    }
    public int getCarcassSize() {
        return this.carcassSize;
    }

    public void age(){
        this.age++;
        this.maxEnergy = maxEnergy - 2;
        if (this.energy > this.maxEnergy) {
            this.energy = this.maxEnergy;
        }
    }
    public void decreaseEnergy(int amount){
        this.energy -= amount;
    }
    public void increaseEnergy(int amount){
        if(this.energy < this.maxEnergy) {
            this.energy += amount;
        }
        if (this.energy >= this.maxEnergy) {
            this.energy = this.maxEnergy;
        }
    }
    public void move(Object o, World world) {
        Random rand = new Random();
        Location loc = world.getLocation(this);
        Set<Location> movementTiles = world.getEmptySurroundingTiles(loc);
        if (movementTiles.isEmpty()) return;
        int pick = rand.nextInt(movementTiles.size());
        int i = 0;
        Location target = null;
        for (Location l : movementTiles) {
            if (i == pick) {
                target = l;
            }
            i++;
        }
        if(this.energy > 0) {
            world.move(o, target);
            this.decreaseEnergy(2);
        }

        if(this.age > 10) {
            this.canReproduce = true;
        }
    }

    protected int distance(Location a, Location b) {
        return Math.max(Math.abs(a.getX() - b.getX()), Math.abs(a.getY() - b.getY()));
    }

    protected <T> T findNearest(World world, Class<T> type, Set<Location> area, Predicate<T> filter) {
        Location loc = world.getLocation(this);
        T nearest = null;
        int best = Integer.MAX_VALUE;
        for (T candidate : world.getAll(type, area)) {
            if (!world.isOnTile(candidate) || !filter.test(candidate)) continue;
            int d = distance(world.getLocation(candidate), loc);
            if (d < best) {
                best = d;
                nearest = candidate;
            }
        }
        return nearest;
    }

    protected boolean stepToward(World world, Location target) {
        Location loc = world.getLocation(this);
        Location step = null;
        int best = Integer.MAX_VALUE;
        for (Location t : world.getEmptySurroundingTiles(loc)) {
            if (!canEnter(t)) continue;
            int d = distance(t, target);
            if (d < best) {
                best = d;
                step = t;
            }
        }
        if (step == null) return false;
        world.move(this, step);
        decreaseEnergy(2);
        return true;
    }

    protected boolean canEnter(Location loc) {
        return true;
    }



    protected void checkDeath(World world) {
        if(this.energy <= 0 || this.age > rand.nextInt(this.minDieAge, this.maxDieAge)) {
            die(world);
        }
    }

}
