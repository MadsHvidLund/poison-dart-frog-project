package animals;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

import java.awt.*;

/**
 * En ulveunge følger flokken, men den slås ikke, jager ikke og kan ikke få unger.
 * Når den er 5 år, vokser den op og bliver til en voksen ulv i samme flok.
 */
public class babyWolf extends Wolf {

    public babyWolf(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);
    }
    @Override
    public DisplayInformation getInformation() {
        if (wolfSleep) {
            return new DisplayInformation(Color.white, "wolf-small-sleeping");
        }
        return new DisplayInformation(Color.white, "wolf-small");
    }
    /** Gør det samme som en voksen ulv. Er ungen 5 år og står på kortet, vokser den op. */
    public void act(World world) {
        super.act(world);
        if (world.contains(this) && world.isOnTile(this) && this.age >= 5) {
            growUp(world);
        }
    }

    /** Skifter ungen ud med en voksen ulv på samme felt og i samme flok. */
    private void growUp(World world) {
        Location loc = world.getLocation(this);
        Wolf adult = new Wolf(this.age, true, "wolf", this.energy, this.maxEnergy, this.carcassSize);
        pack.remove(this);
        world.delete(this);
        world.setTile(loc, adult);
        pack.add(adult);
    }
    /** Unger slås ikke. */
    @Override
    public void checkFight(World world) {
    }

    /** Unger jager ikke. */
    @Override
    public boolean hunt(World world) {
        return false;
    }
    /** Unger kan ikke selv få unger. */
    @Override
    public void reproduce(World world) {
    }
}