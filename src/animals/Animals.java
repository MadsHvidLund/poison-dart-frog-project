package animals;

import itumulator.simulator.Actor;
import itumulator.simulator.WorldObject;
import itumulator.world.World;


public abstract class Animals extends WorldObject implements Actor {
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
}
