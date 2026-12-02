package animals;

import Homes.Hole;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
import plants.Berry;
import plants.Grass;

import java.awt.*;
import java.util.*;
import java.util.List;


public class Rabbit extends Animals implements DynamicDisplayInformationProvider {
    double burrowChance = 0.1;
    boolean canBurrow = true;
    Hole rabbitsHole;
    boolean inHole = false;
    Hole currentHole;
    boolean asleep = false;

    public Rabbit(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);
        this.minDieAge = 40;
        this.maxDieAge = 45;
        this.reproduceChance = 0.1;
        this.carcassSize = 0;
    }

    @Override
    public DisplayInformation getInformation() {
        if (asleep) {
            return new DisplayInformation(Color.white, "rabbit-sleeping");
        }
        return new DisplayInformation(Color.white, "rabbit-large");
    }
    public static void spawn(int amount, World world) {
        int placed = 0;
        while (placed < amount) {
            Rabbit rabbit = new Rabbit(5, false, "rabbit", 90,90, 0);
            world.setTile(randomFreeTile(world), rabbit);
            placed++;
        }
    }

    public boolean seekGrass(World world) {
        Location loc = world.getLocation(this);

        Object under = world.getNonBlocking(loc);
        if (under instanceof Grass) {
            ((Grass) under).eaten(world);
            this.increaseEnergy(20);
            return true;
        }

        Grass grass = findNearest(world, Grass.class, world.getSurroundingTiles(loc, 4), g -> true);
        if (grass == null) return false;

        return stepToward(world, world.getLocation(grass));
    }

    public void reproduce(World world) {
        if (!this.canReproduce || this.energy <= 30) return;
        Location loc = world.getLocation(this);
        Set<Location> tiles = world.getSurroundingTiles(loc);
        Set<Rabbit> nearbyRabbits = world.getAll(Rabbit.class, tiles);

        if (!nearbyRabbits.isEmpty() && rand.nextDouble() < reproduceChance) {
            List<Location> free = new ArrayList<>(world.getEmptySurroundingTiles(loc));
            if (free.isEmpty()) return;

            Location babyLoc = free.get(rand.nextInt(free.size()));
            world.setTile(babyLoc, new BabyRabbit(0, false, "BabyRabbit", 100, 100, 0));
            this.energy -= 30;
        }
    }

    public void burrow(World world) {
        if (!this.canBurrow || this.inHole) {
            return;
        }
        Location loc = world.getLocation(this);
        if(rand.nextDouble() <= burrowChance && !world.containsNonBlocking(loc)) {
            Hole hole = new Hole();
            rabbitsHole = hole;
            this.canBurrow = false;
            world.setTile(loc, hole);
        }
    }

    public boolean moveToHole(World world) {
        if (inHole) return true;
        Location loc = world.getLocation(this);

        if(rabbitsHole == null) {
            Hole newHole = findNearest(world, Hole.class, world.getSurroundingTiles(loc, 4), h -> true);
            if(newHole == null) return false;
            rabbitsHole = newHole;
        }
        Location holeLoc = world.getLocation(rabbitsHole);
        if (loc.equals(holeLoc)) {
            inHole = true;
            currentHole = rabbitsHole;
            world.remove(this);
            return true;
        }
        stepToward(world, holeLoc);
        return true;
    }

    public void exitHole(World world) {
        Location holeLoc = world.getLocation(currentHole);
        if (world.isTileEmpty(holeLoc)) {
            world.setTile(holeLoc, this);
            inHole = false;
        }
    }
    @Override
    public void die(World world) {

       super.die(world);
    }

    public void act(World world) {
        if (!world.contains(this)) return;
        if (world.isDay()) {
            asleep = false;
            if (inHole) {
                exitHole(world);
                return;
            }
            if (!seekGrass(world)) move(this, world);
            reproduce(world);
            checkDeath(world);
            if (!world.contains(this)) return;
            burrow(world);
            age();
        } else {
            if (!moveToHole(world)) asleep = true;
            checkDeath(world);
            if (!world.contains(this)) return;
        }
    }
}


