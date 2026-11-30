package InputTest;

import animals.Rabbit;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Grass;
import util.InputFile;
import util.WorldLoader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class WorldLoaderTest {

    private int countObjectsOfType(World world, Class<?> type) {
        int count = 0;
        for (Object object : world.getEntities().keySet()) {
            if (type.isInstance(object)) {
                count++;
            }
        }
        return count;
    }

    @Test
    void exactAmountOfGrassIsPlaced() throws IOException {
        int expectedGrassCount = 3;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedGrassCount, countObjectsOfType(world, Grass.class));
        assertEquals(expectedGrassCount, world.getEntities().size());
    }

    @Test
    void exactAmountOfRabbitsIsPlaced() throws IOException {
        int expectedRabbitCount = 2;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-2b.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedRabbitCount, countObjectsOfType(world, Rabbit.class));
        assertEquals(expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void severalTypesInOneFileArePlaced() throws IOException {
        int minGrassCount = 20;
        int maxGrassCount = 30;
        int expectedRabbitCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1c.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = countObjectsOfType(world, Grass.class);
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertEquals(expectedRabbitCount, countObjectsOfType(world, Rabbit.class));
        assertEquals(grassCount + expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void unknownObjectTypeThrows() throws IOException {
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-3a.txt");
        World world = new World(inputFile.getWorldSize());

        assertThrows(IllegalArgumentException.class, () -> WorldLoader.populate(world, inputFile));
    }
}
