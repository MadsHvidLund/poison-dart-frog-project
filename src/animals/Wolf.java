package animals;

import Homes.Hole;
import itumulator.world.Location;
import itumulator.world.World;
import java.util.*;
import animals.Rabbit;

public class Wolf extends Animals {
    private static final Random rand = new Random();
    double reproduceChance = 0.05;
    int minDieAge = 40;
    int maxDieAge = 45;
    double eatChance = 0.5;
    boolean inHome = false;
    double burrowChance = 0.1;
    Hole currentHome;
    Pack pack;

    public Wolf(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
    }

    public static void spawn(int amount, World world) {
        int size = world.getSize();
        int placed = 0;
        Pack pack = new Pack();
        while (placed < amount) {
            Location loc = new Location(rand.nextInt(size), rand.nextInt(size));
            if (world.isTileEmpty(loc)) {
                Wolf wolf = new Wolf(5, false, "wolf", 90, 90);
                world.setTile(loc, wolf);
                placed++;
                pack.add(wolf);
            }
        }
    }

    public void checkFight(World world) {
        Location loc = world.getLocation(this);   
        Set<Wolf> wolves = world.getAll(Wolf.class, world.getSurroundingTiles(loc, 1));
        for(Wolf wolf : wolves) {
            if (wolf.pack != this.pack && wolf.age >= 5) {
                fight(wolf, world);
                return;
            }
        }
    }
    public void fight(Wolf enemy, World world) {
        this.decreaseEnergy(20);
        enemy.decreaseEnergy(20);

        this.die(world);
        enemy.die(world);
    }

    public boolean hunt(Wolf wolf, World world) {
        if (!world.contains(this) || !world.isOnTile(this)) return false;
        Location loc = world.getLocation(this);
        Set<Rabbit> prey = world.getAll(Rabbit.class, world.getSurroundingTiles(loc, 10));
        if (prey.isEmpty()) return false;

        Rabbit victim = null;
        int nearest = Integer.MAX_VALUE;
        for (Rabbit r : prey) {
            Location l = world.getLocation(r);
            int d = Math.max(Math.abs(l.getX() - loc.getX()), Math.abs(l.getY() - loc.getY()));
            if (d < nearest) {
                nearest = d;
                victim = r;
            }
        }
        Location preyLoc = world.getLocation(victim);

        if (world.getSurroundingTiles(loc, 1).contains(preyLoc)) {
            if (rand.nextDouble() < eatChance) {
                world.delete(victim);
                world.move(this, preyLoc);
                this.increaseEnergy(30);
            }
            return true;
        }

        Location step = null;
        int best = Integer.MAX_VALUE;
        for (Location t : world.getEmptySurroundingTiles(loc)) {
            int d = Math.max(Math.abs(t.getX() - preyLoc.getX()), Math.abs(t.getY() - preyLoc.getY()));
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

    public void moveTowardsPack(Wolf wolf, World world) {
        if (pack.getMembers().size() <= 1) {
            move(wolf, world);
            return;
        }

        Wolf leader = pack.getMembers().getFirst();
        if (this == leader || !world.isOnTile(leader)) {
            move(wolf, world);
            return;
        }

        Location loc = world.getLocation(this);
        Location leaderLoc = world.getLocation(leader);

        Location step = null;
        int best = Integer.MAX_VALUE;
        for (Location t : world.getEmptySurroundingTiles(loc)) {
            int d = Math.max(Math.abs(t.getX() - leaderLoc.getX()), Math.abs(t.getY() - leaderLoc.getY()));
            if (d < best) {
                best = d;
                step = t;
            }
        }
        if (step != null) {
            world.move(this, step);
            decreaseEnergy(2);
        }
    }

    public void burrow(World world) {
        if (this != pack.getMembers().getFirst()) return;
        if (this.inHome || pack.getHome() != null) return;

        Location loc = world.getLocation(this);
        if (rand.nextDouble() <= burrowChance && !world.containsNonBlocking(loc)) {
            world.setTile(loc, new Hole());
            pack.setHome(loc);
        }
    }

    public void moveToHole(World world) {
        if (inHome) return;

        if (pack.getHome() == null) {
            moveTowardsPack(this, world);
            return;
        }

        Location loc = world.getLocation(this);
        Location holeLoc = pack.getHome();

        if (!loc.equals(holeLoc)) {
            if (!world.isTileEmpty(holeLoc)) {
                stepTowards(world);
                return;
            }
            world.move(this, holeLoc);
        }
        canReproduce = true;
        world.remove(this);
        inHome = true;
    }

    public void stepTowards(World world) {
        move(this, world);
        if (!world.contains(this)) return;
        Location loc = world.getLocation(this);
        Object o = world.getNonBlocking(loc);
        if (o != null && o.getClass() == Hole.class) {
            world.remove(this);
            this.inHome = true;
            this.canReproduce = true;
        }
    }

    public void exitHome(World world) {
        Location holeLoc = pack.getHome();
        if (world.isTileEmpty(holeLoc)) {
            world.setTile(holeLoc, this);
            inHome = false;
            canReproduce = false;
        }
    }

    public void reproduce(World world) {
        if (!this.canReproduce || this.energy <= 30) return;
        Location loc = pack.getHome();

        if (rand.nextDouble() < reproduceChance) {
            List<Location> free = new ArrayList<>(world.getEmptySurroundingTiles(loc));
            if (free.isEmpty()) return;

            Location babyLoc = free.get(rand.nextInt(free.size()));
            babyWolf baby = new babyWolf(0, false, "BabyWolf", 100, 100);
            world.setTile(babyLoc, baby);
            pack.add(baby);
            this.energy -= 30;
        }
    }

    @Override
    public void die(World world) {
        if (energy <= 0 || age >= maxDieAge) {
            pack.remove(this);
            world.delete(this);
        }
    }

    public void act(World world) {
        if (!world.contains(this)) return;
        if (world.isDay()) {
            if (inHome) {
                exitHome(world);
                return;
            }

            checkFight(world);
            if (!world.contains(this)) return;
            if (!hunt(this, world)) {
                moveTowardsPack(this, world);
            }
            age();
            die(world);
            if (!world.contains(this)) return;
            burrow(world);
        } else {
            moveToHole(world);
            die(world);
            if (!world.contains(this)) return;
            if (inHome) reproduce(world);
        }
    }
}