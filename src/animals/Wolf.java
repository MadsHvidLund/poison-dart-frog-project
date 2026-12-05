package animals;

import Homes.Den;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.World;

import java.awt.*;
import java.util.*;
import java.util.List;
import animals.Rabbit;

public class Wolf extends Predator implements DynamicDisplayInformationProvider {
    boolean inHome = false;
    double burrowChance = 0.1;
    Pack pack;
    boolean wolfSleep = false;

    public Wolf(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);
        preyTypes.add(Rabbit.class);
        this.minDieAge = 40;
        this.maxDieAge = 45;
        this.reproduceChance = 0.1;
        this.eatChance = 0.3;
        this.carcassSize = 0;
    }
    @Override
    public DisplayInformation getInformation() {
        if(wolfSleep) {
            return new DisplayInformation(Color.white, "wolf-sleeping");
        }
        return new DisplayInformation(Color.white, "wolf");
    }

    public static void spawn(int amount, World world) {
        int placed = 0;
        Pack pack = new Pack();
        while (placed < amount) {
            Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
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

        stepToward(world, world.getLocation(leader));
    }

    public void burrow(World world) {
        if (this != pack.getMembers().getFirst()) return;
        if (this.inHome || pack.getHome() != null) return;

        Location loc = world.getLocation(this);
        if (rand.nextDouble() <= burrowChance && !world.containsNonBlocking(loc)) {
            world.setTile(loc, new Den());
            pack.setHome(loc);
        }
    }

    public boolean moveToHome(World world) {
        if (inHome) return true;
        Location loc = world.getLocation(this);

        if(pack.getHome() == null) return false;
        Location homeLoc = pack.getHome();
        if (loc.equals(homeLoc)) {
            inHome = true;
            canReproduce = true;
            world.remove(this);
            return true;
        }
        stepToward(world, homeLoc);
        return true;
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
        if (!hasPackMateInHome()) return;
        Location loc = pack.getHome();

        if (rand.nextDouble() < reproduceChance) {
            List<Location> free = new ArrayList<>(world.getEmptySurroundingTiles(loc));
            if (free.isEmpty()) return;

            Location babyLoc = free.get(rand.nextInt(free.size()));
            babyWolf baby = new babyWolf(0, false, "BabyWolf", 100, 100, 0);
            world.setTile(babyLoc, baby);
            pack.add(baby);
            this.energy -= 30;
        }
    }

    private boolean hasPackMateInHome() {
        for (Wolf member : pack.getMembers()) {
            if (member != this && member.inHome) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void die(World world) {
        pack.remove(this);
        super.die(world);


    }

    public void act(World world) {
        if (!world.contains(this)) return;
        if (world.isDay()) {
            wolfSleep = false;
            if (inHome) {
                exitHome(world);
                return;
            }
            checkFight(world);
            if (!world.contains(this)) return;
            if (!seekCarcass(world) && !hunt(world)) {
                moveTowardsPack(this, world);
            }
            age();
            checkDeath(world);
            if (!world.contains(this)) return;
            burrow(world);
        } else {
            if (pack.getHome() == null) {
                wolfSleep = true;
                checkDeath(world);
            }
            else {
                moveToHome(world);
                checkDeath(world);
                if (!world.contains(this)) return;
                if (inHome) reproduce(world);
            }
        }
    }
}

