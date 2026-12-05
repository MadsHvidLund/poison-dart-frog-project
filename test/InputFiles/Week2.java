package InputFiles;

import TestHelpers.WorldCounter;
import animals.Bear;
import animals.Rabbit;
import animals.Wolf;
import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Berry;
import plants.Grass;
import util.InputFile;
import util.WorldLoader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class Week2 {

    @Test
    void t2_1ab() throws IOException {
        int expectedWorldSize = 5;
        int expectedWolfCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-1ab.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(expectedWolfCount, world.getEntities().size());
    }

    @Test
    void t2_1c() throws IOException {
        int expectedWorldSize = 10;
        int minGrassCount = 2;
        int maxGrassCount = 7;
        int expectedRabbitCount = 2;
        int expectedWolfCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-1c.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(grassCount + expectedRabbitCount + expectedWolfCount, world.getEntities().size());
    }

    @Test
    void t2_2a() throws IOException {
        int expectedWorldSize = 15;
        int minGrassCount = 8;
        int maxGrassCount = 15;
        int minRabbitCount = 2;
        int maxRabbitCount = 5;
        int expectedWolfCount = 3;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-2a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(grassCount + rabbitCount + expectedWolfCount, world.getEntities().size());
    }

    @Test
    void t2_3a() throws IOException {
        int expectedWorldSize = 25;
        int minGrassCount = 8;
        int maxGrassCount = 15;
        int expectedWolfCount = 6;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-3a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(grassCount + expectedWolfCount, world.getEntities().size());
    }

    @Test
    void t2_4a() throws IOException {
        int expectedWorldSize = 7;
        int expectedBearCount = 1;
        Location expectedBearLocation = new Location(3, 5);
        int minGrassCount = 10;
        int maxGrassCount = 15;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-4a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertTrue(world.getTile(expectedBearLocation) instanceof Bear, "Bear is not at its position from the file");
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertEquals(expectedBearCount + grassCount, world.getEntities().size());
    }

    @Test
    void t2_4b() throws IOException {
        int expectedWorldSize = 25;
        int expectedBearCount = 2;
        int minGrassCount = 10;
        int maxGrassCount = 15;
        int minRabbitCount = 5;
        int maxRabbitCount = 7;
        int minWolfCount = 2;
        int maxWolfCount = 4;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-4b.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        int wolfCount = WorldCounter.countObjectsOfType(world, Wolf.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertTrue(wolfCount >= minWolfCount && wolfCount <= maxWolfCount, "Wolf outside its interval: " + wolfCount);
        assertEquals(expectedBearCount + grassCount + rabbitCount + wolfCount, world.getEntities().size());
    }

    @Test
    void t2_5a() throws IOException {
        int expectedWorldSize = 25;
        int expectedBearCount = 1;
        Location expectedBearLocation = new Location(12, 15);
        int minGrassCount = 10;
        int maxGrassCount = 15;
        int minRabbitCount = 5;
        int maxRabbitCount = 7;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-5a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertTrue(world.getTile(expectedBearLocation) instanceof Bear, "Bear is not at its position from the file");
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedBearCount + grassCount + rabbitCount, world.getEntities().size());
    }

    @Test
    void t2_6a() throws IOException {
        int expectedWorldSize = 15;
        int expectedBearCount = 1;
        Location expectedBearLocation = new Location(8, 4);
        int minGrassCount = 10;
        int maxGrassCount = 15;
        int minBerryCount = 7;
        int maxBerryCount = 12;
        InputFile inputFile = new InputFile("resources/Data/week-2/t2-6a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        int berryCount = WorldCounter.countObjectsOfType(world, Berry.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertTrue(world.getTile(expectedBearLocation) instanceof Bear, "Bear is not at its position from the file");
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertTrue(berryCount >= minBerryCount && berryCount <= maxBerryCount, "Berry outside its interval: " + berryCount);
        assertEquals(expectedBearCount + grassCount + berryCount, world.getEntities().size());
    }

    @Test
    void tf2_1() throws IOException {
        int expectedWorldSize = 15;
        int expectedWolfCount = 8;
        int minRabbitCount = 2;
        int maxRabbitCount = 10;
        int expectedGrassCount = 3;
        InputFile inputFile = new InputFile("resources/Data/week-2/tf2-1.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedGrassCount, WorldCounter.countObjectsOfType(world, Grass.class));
        assertEquals(expectedWolfCount + rabbitCount + expectedGrassCount, world.getEntities().size());
    }

    @Test
    void tf2_2() throws IOException {
        int expectedWorldSize = 15;
        int expectedBearCount = 2;
        Location expectedFirstBearLocation = new Location(8, 4);
        Location expectedSecondBearLocation = new Location(3, 5);
        int minGrassCount = 10;
        int maxGrassCount = 15;
        InputFile inputFile = new InputFile("resources/Data/week-2/tf2-2.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertTrue(world.getTile(expectedFirstBearLocation) instanceof Bear, "First bear is not at its position from the file");
        assertTrue(world.getTile(expectedSecondBearLocation) instanceof Bear, "Second bear is not at its position from the file");
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertEquals(expectedBearCount + grassCount, world.getEntities().size());
    }

    @Test
    void tf2_4() throws IOException {
        int expectedWorldSize = 15;
        int expectedBearCount = 1;
        int minGrassCount = 10;
        int maxGrassCount = 15;
        int minRabbitCount = 5;
        int maxRabbitCount = 7;
        int expectedWolfCount = 4;
        InputFile inputFile = new InputFile("resources/Data/week-2/tf2-4.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(expectedBearCount + grassCount + rabbitCount + expectedWolfCount, world.getEntities().size());
    }
}
