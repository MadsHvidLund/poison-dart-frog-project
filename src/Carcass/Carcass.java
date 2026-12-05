package Carcass;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.World;
import plants.Fungi;

import java.awt.*;

public class Carcass extends WorldObject implements DynamicDisplayInformationProvider {
    boolean isSmall;
    boolean originalIsSmall;
    int eatPoint;
    int decay;
    boolean hasFungi = false;
    double gainFungiChance = 0.01;
    public Carcass(int size) {
        if (size == 0) {
            eatPoint = 12;
            decay = 20;
            isSmall = true;
            originalIsSmall = true;
        }
        else {
            eatPoint = 24;
            decay = 40;
            isSmall = false;
            originalIsSmall = false;
        }
    }

    public static Carcass spawn(World world, int size, Location loc) {
        Carcass carcass = new Carcass(size);
        world.setTile(loc, carcass);
        return carcass;
    }

    public static void spawn(int amount, World world, boolean withFungi) {
        int placed = 0;
        while (placed < amount) {
            Carcass carcass = spawn(world, 0, randomFreeTile(world));
            if (withFungi) {
                carcass.gainFungi(world);
            }
            placed++;
        }
    }

    public void decay(World world) {
        if (decay > 0) decay--;
        else {
            remove(world);
        }
    }

    private void remove(World world) {
        Location loc = world.getLocation(this);
        world.delete(this);
        if (hasFungi) {
            int size;
            if(originalIsSmall) size = 0;
            else size = 1;
            Fungi.spawn(world, loc, size);
        }
    }

    public boolean eat(World world) {
        if (eatPoint <= 0) return false;
        eatPoint--;
        if (eatPoint <= 2) {
            isSmall = true;
        }
        if (eatPoint == 0) {
            remove(world);
        }
        return true;
    }
    public void gainRandomFungi(World world) {
        if(rand.nextDouble() < gainFungiChance) {
            hasFungi = true;
        }
    }
    public void gainFungi(World world) {
        hasFungi = true;
    }

    public boolean getHasFungi(World world) {
        return hasFungi;
    }

    @Override
    public DisplayInformation getInformation() {
        if (isSmall) {
            return new DisplayInformation(Color.white, "carcass-small");
        }
        else {
            return new DisplayInformation(Color.white, "carcass");
        }
    }
    @Override
    public void act(World world) {
        decay(world);
        if (!world.contains(this)) return;
        gainRandomFungi(world);
    }
}
