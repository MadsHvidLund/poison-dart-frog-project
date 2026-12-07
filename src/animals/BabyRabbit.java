package animals;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

import java.awt.*;

/**
 * En kaninunge gør det samme som en voksen kanin,
 * men når den er 5 år, vokser den op og bliver til en voksen kanin.
 */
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

    /** Gør det samme som en voksen kanin. Er ungen 5 år eller ældre, vokser den op. */
    public void act(World world) {
        super.act(world);
        if (world.contains(this) && this.age >= 5) {
            growUp(world);
        }
    }

    /**
     * Skifter ungen ud med en voksen kanin på samme felt.
     * Den voksne beholder ungens alder, energi og hul.
     */
    private void growUp(World world) {
        Location loc = world.getLocation(this);
        world.delete(this);
        Rabbit adult = new Rabbit(this.age, true, "rabbit", this.energy, this.maxEnergy, this.carcassSize);
        adult.rabbitsHole = this.rabbitsHole;
        world.setTile(loc, adult);
    }
}