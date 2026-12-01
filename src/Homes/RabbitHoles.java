package Homes;

import itumulator.simulator.WorldObject;
import itumulator.world.NonBlocking;
import itumulator.world.World;

import java.util.Random;

public class RabbitHoles extends WorldObject implements NonBlocking {
    private static Random rand = new Random();
    private static final double BURROW_CHANCE = 0.1;

    @Override
    public void act(World world) {}

    public static void spawn(int amount, World world) {

    }

}
