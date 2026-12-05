package util;

import Carcass.Carcass;
import Homes.Hole;
import animals.Bear;
import animals.Rabbit;
import animals.Wolf;
import itumulator.world.World;
import plants.Berry;
import plants.Grass;
import java.util.HashMap;
import java.util.Random;

public class WorldLoader {
    private static final Random rand = new Random();
    private static final HashMap<String, Spawner> spawners = spawners();

    private static HashMap<String, Spawner> spawners() {
        HashMap<String, Spawner> spawners = new HashMap<>();
        spawners.put("grass", (amount, world) -> Grass.spawn(amount, world));
        spawners.put("berry", (amount, world) -> Berry.spawn(amount, world));

        spawners.put("rabbit", (amount, world) -> Rabbit.spawn(amount, world));
        spawners.put("wolf", (amount, world) -> Wolf.spawn(amount, world));
        spawners.put("bear", (amount, world) -> Bear.spawn(amount, world));

        spawners.put("carcass", (amount, world) -> Carcass.spawn(amount, world, false));
        spawners.put("carcass fungi", (amount, world) -> Carcass.spawn(amount, world, true));

        spawners.put("burrow", (amount, world) -> Hole.spawn(amount, world));
        return spawners;
    }

    public static void populate(World world, InputFile input) {
        for (InputLine line : input.getLines()) {
            int minAmount = line.getMinAmountToSpawn();
            int maxAmount = line.getMaxAmountToSpawn();
            int intervalSpawnAmount = minAmount + rand.nextInt(maxAmount - minAmount + 1);
            String objectType = line.getObjectType();

            Spawner spawner = spawners.get(objectType);
            if (spawner == null) {
                throw new IllegalArgumentException("Unknown object type: " + objectType);
            }

            if (objectType.equals("bear") && line.getLocation() != null) {
                for (int i = 0; i < intervalSpawnAmount; i++) {
                    Bear.spawnAt(world, line.getLocation());
                }
            } else {
                spawner.spawn(intervalSpawnAmount, world);
            }
        }
    }
}
