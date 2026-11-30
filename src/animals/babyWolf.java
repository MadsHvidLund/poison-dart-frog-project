package animals;

import itumulator.world.Location;
import itumulator.world.World;

public class babyWolf extends Wolf {

    public babyWolf(int age, boolean canReproduce, String name, int energy, int maxEnergy) {
        super(age, canReproduce, name, energy, maxEnergy);
    }

    public void act(World world) {
        super.act(world);
        if (world.contains(this) && world.isOnTile(this) && this.age >= 5) {
            growUp(world);
        }
    }

    private void growUp(World world) {
        Location loc = world.getLocation(this);
        Wolf adult = new Wolf(this.age, true, "wolf", this.energy, this.maxEnergy);
        pack.remove(this);
        world.delete(this);
        world.setTile(loc, adult);
        pack.add(adult);
    }
    @Override
    public void checkFight(World world) {
    }

    @Override
    public boolean hunt(Wolf wolf, World world) {
        return false;
    }
    @Override
    public void reproduce(World world) {
    }
}