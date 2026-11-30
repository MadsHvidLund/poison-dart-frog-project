package animals;

import Homes.Hole;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
import plants.Grass;

import java.util.*;

public class Rabbit extends Animals {
    private static final Random rand = new Random();
    double reproduceChance = 0.1;
    double burrowChance = 0.1;
    boolean canBurrow = true;
    int minDieAge = 40;
    int maxDieAge = 45;
    Hole rabbitsHole;
    boolean inHole = false;
    Hole currentHole;

    public Rabbit(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
    }

    public static void spawn(int amount, World world) {
        int size = world.getSize();
        int placed = 0;
        while (placed < amount) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (world.isTileEmpty(loc)) {

                world.setTile(loc, new Rabbit(5, false, "rabbit", 90,90 ));
                placed++;
            }
        }
    }

    public void eat(Rabbit rabbit, World world) {
        Location loc = world.getLocation(rabbit);
        if(!world.containsNonBlocking(loc)) {
            return;
        }
        Object o = world.getNonBlocking(loc);
        if (o instanceof Grass && this.energy < maxEnergy) {
            ((Grass) o).eaten(world);
            this.increaseEnergy(20);
        }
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
            world.setTile(babyLoc, new babyRabbit(0, false, "BabyRabbit", 100, 100));
            this.energy -= 30;
        }
    }

    @Override
    public void die(World world) {
        Random rand = new Random();
        if(this.energy <= 0 || this.age > rand.nextInt(minDieAge, maxDieAge)) {
            world.delete(this);
        }
    }

    public void burrow(World world) {
        Random rand = new Random();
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

    public void moveToHole(World world) {
        if (inHole) return;

        if (rabbitsHole == null) {
            stepTowards(world);
            return;
        }

        Location loc = world.getLocation(this);
        Location holeLoc = world.getLocation(rabbitsHole);

        if (!loc.equals(holeLoc)) {
            if (!world.isTileEmpty(holeLoc)) {
                stepTowards(world);
                return;
            }
            world.move(this, holeLoc);
        }
        currentHole = rabbitsHole;
        world.remove(this);
        inHole = true;
    }

    public void stepTowards(World world) {
        move(this, world);
        if (!world.contains(this)) return;
        Location loc = world.getLocation(this);
        Object o = world.getNonBlocking(loc);
        if (o != null && o.getClass() == Hole.class) {
            currentHole = (Hole) o;
            if (rabbitsHole == null) {
                rabbitsHole = currentHole;
                canBurrow = false;
            }
            world.remove(this);
            inHole = true;
        }
    }


    public void exitHole(World world) {
        Location holeLoc = world.getLocation(currentHole);
        if (world.isTileEmpty(holeLoc)) {
            world.setTile(holeLoc, this);
            inHole = false;
        }
    }

    public void act(World world) {
        if (!world.contains(this)) return;
        if (world.isDay()) {
            if (inHole) {
                exitHole(world);
                return;
            }
            move(this, world);
            eat(this, world);
            reproduce(world);
            die(world);
            if (!world.contains(this)) return;
            burrow(world);
            age();
        } else {
            moveToHole(world);
            die(world);
            if (!world.contains(this)) return;
            burrow(world);
        }
    }
}


