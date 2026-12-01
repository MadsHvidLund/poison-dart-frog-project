package animals;

import itumulator.world.Location;
import itumulator.world.World;

public class babyRabbit extends Rabbit {

    public babyRabbit(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
    }
    public void act(World world) {
        super.act(world);
        if (world.contains(this) && world.isOnTile(this) && this.age >= 5 ) {
            growUp(world);
        }
    }

    private void growUp(World world) {
        Location loc = world.getLocation(this);
        Rabbit adult = new Rabbit(this.age, true, "rabbit", this.energy, this.maxEnergy);
        adult.rabbitsHole = this.rabbitsHole;
        adult.canBurrow = this.canBurrow;
        world.delete(this);
        world.setTile(loc, adult);
    }
}

