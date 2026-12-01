package animals;

import Homes.Hole;
import itumulator.world.Location;
import itumulator.world.World;
import java.util.*;
import animals.Rabbit;

public class Wolf extends Predator {
    boolean inHome = false;
    double burrowChance = 0.1;
    Hole currentHome;
    Pack pack;

    public Wolf(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
        preyTypes.add(Rabbit.class);
        this.minDieAge = 40;
        this.maxDieAge = 45;
        this.reproduceChance = 0.1;
        this.eatChance = 0.3;
    }

    public static void spawn(int amount, World world) {
        int placed = 0;
        Pack pack = new Pack();
        while (placed < amount) {
            Wolf wolf = new Wolf(5, false, "wolf", 90, 90);
            world.setTile(randomFreeTile(world), wolf);
            placed++;
            pack.add(wolf);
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

        this.checkDeath(world);
        enemy.checkDeath(world);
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
            int d = distance(t, leaderLoc);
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
        pack.remove(this);
        super.die(world);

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
            if (!hunt(world)) {
                moveTowardsPack(this, world);
            }
            age();
            checkDeath(world);
            if (!world.contains(this)) return;
            burrow(world);
        } else {
            moveToHole(world);
            checkDeath(world);
            if (!world.contains(this)) return;
            if (inHome) reproduce(world);
        }
    }
}

