package InputFiles;

import Homes.Hole;
import TestHelpers.WorldCounter;
import animals.Rabbit;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Grass;
import util.InputFile;
import util.WorldLoader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class Week1 {

    @Test
    void t1_1a() throws IOException {
        int expectedWorldSize = 5;
        int expectedGrassCount = 3;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedGrassCount, WorldCounter.countObjectsOfType(world, Grass.class));
        assertEquals(expectedGrassCount, world.getEntities().size());
    }

    @Test
    void t1_1b() throws IOException {
        int expectedWorldSize = 10;
        int expectedGrassCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1b.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedGrassCount, WorldCounter.countObjectsOfType(world, Grass.class));
        assertEquals(expectedGrassCount, world.getEntities().size());
    }

    @Test
    void t1_1c() throws IOException {
        int expectedWorldSize = 10;
        int minGrassCount = 20;
        int maxGrassCount = 30;
        int expectedRabbitCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1c.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(grassCount + expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void t1_2a() throws IOException {
        int expectedWorldSize = 5;
        int expectedRabbitCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-2a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void t1_2b() throws IOException {
        int expectedWorldSize = 5;
        int expectedRabbitCount = 2;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-2b.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void t1_2cde() throws IOException {
        int expectedWorldSize = 10;
        int minGrassCount = 3;
        int maxGrassCount = 10;
        int minRabbitCount = 2;
        int maxRabbitCount = 4;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-2cde.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int grassCount = WorldCounter.countObjectsOfType(world, Grass.class);
        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(grassCount >= minGrassCount && grassCount <= maxGrassCount, "Grass outside its interval: " + grassCount);
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(grassCount + rabbitCount, world.getEntities().size());
    }

    @Test
    void t1_2fg() throws IOException {
        int expectedWorldSize = 15;
        int expectedRabbitCount = 4;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-2fg.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void t1_3a() throws IOException {
        int expectedWorldSize = 15;
        int expectedHoleCount = 1;
        int expectedRabbitCount = 5;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-3a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedHoleCount, WorldCounter.countObjectsOfType(world, Hole.class));
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(expectedHoleCount + expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void t1_3b() throws IOException {
        int expectedWorldSize = 15;
        int expectedHoleCount = 1;
        int expectedRabbitCount = 5;
        InputFile inputFile = new InputFile("resources/Data/week-1/t1-3b.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedHoleCount, WorldCounter.countObjectsOfType(world, Hole.class));
        assertEquals(expectedRabbitCount, WorldCounter.countObjectsOfType(world, Rabbit.class));
        assertEquals(expectedHoleCount + expectedRabbitCount, world.getEntities().size());
    }

    @Test
    void tf1_1() throws IOException {
        int expectedWorldSize = 15;
        int expectedHoleCount = 3;
        int minRabbitCount = 3;
        int maxRabbitCount = 7;
        InputFile inputFile = new InputFile("resources/Data/week-1/tf1-1.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertEquals(expectedHoleCount, WorldCounter.countObjectsOfType(world, Hole.class));
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedHoleCount + rabbitCount, world.getEntities().size());
    }
}
