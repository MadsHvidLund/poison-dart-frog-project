package animals;

import itumulator.world.Location;
import itumulator.simulator.Actor;
import itumulator.simulator.WorldObject;
import itumulator.world.World;

import java.util.Random;
import java.util.*;

public abstract class Predator extends Animals {
    public double eatChance = 0.2;
    protected List<Class<? extends Animals>> preyTypes = new ArrayList<>();

    public Predator(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
    }


    public boolean hunt(World world) {
        for (Class<? extends Animals> type : preyTypes) {
            if (huntType(type, world)) {
                return true;
            }
        }
        return false;
    }

    private boolean huntType(Class<? extends Animals> type, World world) {
        if (!world.contains(this) || !world.isOnTile(this)) return false;
        Location loc = world.getLocation(this);
        Set<? extends Animals> prey = world.getAll(type, world.getSurroundingTiles(loc, 5));
        if (prey.isEmpty()) return false;

        Animals victim = null;
        int nearest = Integer.MAX_VALUE;
        for (Animals r : prey) {
            Location l = world.getLocation(r);
            if (!canEnter(l)) continue;
            int d = distance(l, loc);
            if (d < nearest) {
                nearest = d;
                victim = r;
            }
        }
        if (victim == null) return false;
        Location preyLoc = world.getLocation(victim);

        if (world.getSurroundingTiles(loc, 1).contains(preyLoc)) {
            if (rand.nextDouble() < eatChance) {
                victim.die(world);
                world.move(this, preyLoc);
                this.increaseEnergy(30);
            }
            return true;
        }

        Location step = null;
        int best = Integer.MAX_VALUE;
        for (Location t : world.getEmptySurroundingTiles(loc)) {
            if (!canEnter(t)) continue;
            int d = distance(t, preyLoc);
            if (d < best) {
                best = d;
                step = t;
            }
        }
        if (step != null) {
            world.move(this, step);
            decreaseEnergy(2);
        }
        return true;
    }
    protected boolean canEnter(Location loc) {
        return true;
    }
}

