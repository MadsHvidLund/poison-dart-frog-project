package animals;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

import java.awt.*;

public class BabyRabbit extends Rabbit {

    public BabyRabbit(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);

    }
    @Override
    public DisplayInformation getInformation() {
        if (asleep) {
            return new DisplayInformation(Color.white, "rabbit-small-sleeping");
        }
        return new DisplayInformation(Color.white, "rabbit-small");
    }

    public void act(World world) {
        super.act(world);
        if (world.contains(this) && this.age >= 5) {
            growUp(world);
        }
    }

    private void growUp(World world) {
        Location loc = world.getLocation(this);
        world.delete(this);
        Rabbit adult = new Rabbit(this.age, true, "rabbit", this.energy, this.maxEnergy, this.carcassSize);
        adult.rabbitsHole = this.rabbitsHole;
        world.setTile(loc, adult);
    }
}