package animals;

import itumulator.simulator.Actor;
import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.World;

import java.util.Random;
import java.util.Set;


public abstract class Animals extends WorldObject implements Actor {
    private static final Random rand = new Random();
    int age;
    boolean canReproduce;
    String name;
    int energy;
    int maxEnergy;

    public Animals(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        this.age = age;
        this.canReproduce = canReproduce;
        this.name = name;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
    }

    public void die(World world) {
        world.delete(this);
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

}
