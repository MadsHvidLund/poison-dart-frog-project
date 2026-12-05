package TestHelpers;

import Carcass.Carcass;
import itumulator.world.World;

public class WorldCounter {

    public static int countObjectsOfType(World world, Class<?> type) {
        int count = 0;
        for (Object object : world.getEntities().keySet()) {
            if (type.isInstance(object)) {
                count++;
            }
        }
        return count;
    }

    public static int countCarcassesWithFungi(World world) {
        int count = 0;
        for (Object object : world.getEntities().keySet()) {
            if (object instanceof Carcass) {
                Carcass carcass = (Carcass) object;
                if (carcass.getHasFungi(world)) {
                    count++;
                }
            }
        }
        return count;
    }
}
