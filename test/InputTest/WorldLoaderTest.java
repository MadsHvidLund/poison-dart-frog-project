package InputTest;

import Carcass.Carcass;
import TestHelpers.WorldCounter;
import animals.Bear;
import animals.Rabbit;
import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Grass;
import util.InputFile;
import util.WorldLoader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class WorldLoaderTest {

    @Test
    void exactAmountOfGrassIsPlaced() throws IOException {
        int expectedGrassCount = 3;
        InputFile inputFile = new InputFile("resources/Data/Additional tests/File_with_exact_amount");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedGrassCount, WorldCounter.countObjectsOfType(world, Grass.class));
        assertEquals(expectedGrassCount, world.getEntities().size());
    }

    @Test
    void severalTypesInOneFileArePlaced() throws IOException {
        int minGrassCount = 20;
        int maxGrassCount = 30;
        int expectedRabbitCount = 1;
        InputFile inputFile = new InputFile("resources/Data/Additional tests/File_with_several_types");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(grassCount + expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void carcassesFromFileAreSmall() throws IOException {
        int expectedCarcassCount = 3;
        String expectedImage = "carcass-small";
        InputFile inputFile = new InputFile("resources/Data/Additional tests/File_with_carcasses");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedCarcassCount, WorldCounter.countObjectsOfType(world, Carcass.class));
        for (Object object : world.getEntities().keySet()) {
            if (object instanceof Carcass) {
                Carcass carcass = (Carcass) object;
                assertEquals(expectedImage, carcass.getInformation().getImageKey());
            }
        }
    }

    @Test
    void bearIsPlacedAtPositionFromFile() throws IOException {
        Location expectedLocation = new Location(3, 5);
        InputFile inputFile = new InputFile("resources/Data/Additional tests/File_with_bear_position");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertTrue(world.getTile(expectedLocation) instanceof Bear, "Bear is not at its position from the file");
    }

    @Test
    void unknownObjectTypeThrows() throws IOException {
        InputFile inputFile = new InputFile("resources/Data/Additional tests/File_with_unknown_type");
        World world = new World(inputFile.getWorldSize());

        assertThrows(IllegalArgumentException.class, () -> WorldLoader.populate(world, inputFile));
    }
}
