package animals;

import Carcass.Carcass;
import itumulator.world.Location;
import itumulator.simulator.Actor;
import itumulator.simulator.WorldObject;
import itumulator.world.World;
import plants.Berry;

import java.util.Random;
import java.util.*;

/**
 * Fælles overklasse for rovdyr (ulv og bjørn). Rovdyr kan jage byttedyr og spise af ådsler.
 * Hvilke dyr et rovdyr jager, står i listen preyTypes.
 */
public abstract class Predator extends Animals {
    public double eatChance = 0.2;
    protected List<Class<? extends Animals>> preyTypes = new ArrayList<>();

    public Predator(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);
    }


    /**
     * Prøver at jage hver type byttedyr.
     * Giver true hvis rovdyret har lykkes med at fange noget i runden.
     */
    public boolean hunt(World world) {
        for (Class<? extends Animals> type : preyTypes) {
            if (huntType(type, world)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Finder det nærmeste byttedyr af en type inden for 3 felter. Står byttet ved siden af,
     * dræbes det med chancen eatChance. Ellers går rovdyret et skridt mod byttet.
     */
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

    /**
     * Leder efter et ådsel inden for 3 felter. Står rovdyret ved siden af, tager det en bid
     * og får 5 energi. Ellers går det et skridt mod ådslet. Giver false hvis der intet ådsel er.
     */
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

