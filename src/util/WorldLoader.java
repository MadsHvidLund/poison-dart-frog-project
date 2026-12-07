package util;

import Carcass.Carcass;
import Homes.Den;
import Homes.Hole;
import animals.Bear;
import animals.Rabbit;
import animals.Wolf;
import itumulator.world.World;
import plants.Berry;
import plants.Grass;
import java.util.HashMap;
import java.util.Random;

/**
 * Fylder en verden med det en inputfil beskriver.
 * Hvert typenavn fra filen (fx "grass" eller "wolf") er koblet til den metode der sætter typen ind.
 */
public class WorldLoader {
    private static final Random rand = new Random();
    private static final HashMap<String, Spawner> spawners = spawners();

    /** Laver tabellen der kobler hvert typenavn fra filen til den metode der sætter typen ind. */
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
        spawners.put("den", (amount, world) -> Den.spawn(amount, world));
        return spawners;
    }

    /**
     * Går alle linjer i filen igennem. For hver linje trækkes et tilfældigt antal mellem
     * mindste og største antal, og så mange sættes ind. En bjørn med en position sættes på
     * netop det felt. Står der en type vi ikke kender, giver det en fejl.
     */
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
