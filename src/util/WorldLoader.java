package util;

import animals.Rabbit;
import itumulator.world.World;
import plants.Grass;
import java.util.HashMap;
import java.util.Random;

public class WorldLoader {
    private static final Random rand = new Random();
    //Hash map der opbevare alle de tiladte dyr, som kan spawnes.
    //Spawn er et interface der stå for, at definerer mængden og hvilken world som dyrene spawnes i
    private static final HashMap<String, Spawner> spawners = spawners();

    //Lambda metode, der sikrer vi nemt kan tilføje nye dyr og planter uden at skulle lave nye if-else statements
    private static HashMap<String, Spawner> spawners() {
        HashMap<String, Spawner> spawners = new HashMap<>();
        spawners.put("grass", (amount, world) -> Grass.spawn(amount, world));
        spawners.put("rabbit", (amount, world) -> Rabbit.spawn(amount, world));
        return spawners;
    }

    //Selve metoden der har til opgave, at instantiere alle objekterne, ud fra test.txt filerne.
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
            spawner.spawn(intervalSpawnAmount, world);
        }
    }
}
