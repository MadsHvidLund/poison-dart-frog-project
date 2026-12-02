package animals;

import Carcass.Carcass;
import itumulator.world.Location;
import itumulator.simulator.Actor;
import itumulator.simulator.WorldObject;
import itumulator.world.World;
import plants.Berry;

import java.util.Random;
import java.util.*;

public abstract class Predator extends Animals {
    public double eatChance = 0.2;
    protected List<Class<? extends Animals>> preyTypes = new ArrayList<>();

    public Predator(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);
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
        Animals victim = findNearest(world, type, world.getSurroundingTiles(loc, 3),
                a -> canEnter(world.getLocation(a)));
        if (victim == null) return false;
        Location preyLoc = world.getLocation(victim);

        if (world.getSurroundingTiles(loc, 1).contains(preyLoc)) {
            if (rand.nextDouble() < eatChance) {
                victim.die(world);
            }
            return true;
        }

        stepToward(world, preyLoc);
        return true;
    }

    public boolean seekCarcass(World world) {
        Location loc = world.getLocation(this);

        Carcass carcass = findNearest(world, Carcass.class, world.getSurroundingTiles(loc, 3), c -> canEnter(world.getLocation(c)));
        if (carcass == null) return false;
        Location carcassLoc = world.getLocation(carcass);
        if (distance(loc, carcassLoc) <= 1) {
            if (carcass.eat(world)) {
                this.increaseEnergy(5);
            }
            return true;
        }
        return stepToward(world, carcassLoc);
    }
}

