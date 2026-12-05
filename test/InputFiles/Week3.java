package InputFiles;

import Carcass.Carcass;
import TestHelpers.WorldCounter;
import animals.Bear;
import animals.Rabbit;
import animals.Wolf;
import itumulator.world.World;
import org.junit.jupiter.api.Test;
import plants.Grass;
import util.InputFile;
import util.WorldLoader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class Week3 {

    @Test
    void t3_1a() throws IOException {
        int expectedWorldSize = 5;
        int minCarcassCount = 2;
        int maxCarcassCount = 5;
        int expectedCarcassWithFungiCount = 0;
        InputFile inputFile = new InputFile("resources/Data/week-3/t3-1a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int carcassCount = WorldCounter.countObjectsOfType(world, Carcass.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(carcassCount >= minCarcassCount && carcassCount <= maxCarcassCount, "Carcass outside its interval: " + carcassCount);
        assertEquals(expectedCarcassWithFungiCount, WorldCounter.countCarcassesWithFungi(world));
        assertEquals(carcassCount, world.getEntities().size());
    }

    @Test
    void t3_1b() throws IOException {
        int expectedWorldSize = 8;
        int minRabbitCount = 1;
        int maxRabbitCount = 2;
        int expectedWolfCount = 2;
        int expectedBearCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-3/t3-1b.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertEquals(rabbitCount + expectedWolfCount + expectedBearCount, world.getEntities().size());
    }

    @Test
    void t3_1c() throws IOException {
        int expectedWorldSize = 8;
        int minRabbitCount = 1;
        int maxRabbitCount = 2;
        int expectedWolfCount = 1;
        InputFile inputFile = new InputFile("resources/Data/week-3/t3-1c.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(rabbitCount + expectedWolfCount, world.getEntities().size());
    }

    @Test
    void t3_2ab() throws IOException {
        int expectedWorldSize = 12;
        int minRabbitCount = 2;
        int maxRabbitCount = 4;
        int expectedWolfCount = 2;
        int expectedBearCount = 2;
        int expectedGrassCount = 10;
        int minCarcassWithFungiCount = 5;
        int maxCarcassWithFungiCount = 10;
        int expectedCarcassWithoutFungiCount = 4;
        InputFile inputFile = new InputFile("resources/Data/week-3/t3-2ab.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int rabbitCount = WorldCounter.countObjectsOfType(world, Rabbit.class);
        int carcassCount = WorldCounter.countObjectsOfType(world, Carcass.class);
        int carcassWithFungiCount = WorldCounter.countCarcassesWithFungi(world);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(rabbitCount >= minRabbitCount && rabbitCount <= maxRabbitCount, "Rabbit outside its interval: " + rabbitCount);
        assertEquals(expectedWolfCount, WorldCounter.countObjectsOfType(world, Wolf.class));
        assertEquals(expectedBearCount, WorldCounter.countObjectsOfType(world, Bear.class));
        assertEquals(expectedGrassCount, WorldCounter.countObjectsOfType(world, Grass.class));
        assertTrue(carcassWithFungiCount >= minCarcassWithFungiCount && carcassWithFungiCount <= maxCarcassWithFungiCount, "Carcass with fungi outside its interval: " + carcassWithFungiCount);
        assertEquals(expectedCarcassWithoutFungiCount, carcassCount - carcassWithFungiCount);
        assertEquals(rabbitCount + expectedWolfCount + expectedBearCount + expectedGrassCount + carcassCount, world.getEntities().size());
    }

    @Test
    void tf3_1a() throws IOException {
        int expectedWorldSize = 5;
        int minCarcassCount = 5;
        int maxCarcassCount = 8;
        InputFile inputFile = new InputFile("resources/Data/week-3/tf3-1a.txt");
        World world = new World(inputFile.getWorldSize());

        WorldLoader.populate(world, inputFile);

        int carcassCount = WorldCounter.countObjectsOfType(world, Carcass.class);
        assertEquals(expectedWorldSize, world.getSize());
        assertTrue(carcassCount >= minCarcassCount && carcassCount <= maxCarcassCount, "Carcass outside its interval: " + carcassCount);
        assertEquals(carcassCount, WorldCounter.countCarcassesWithFungi(world));
        assertEquals(carcassCount, world.getEntities().size());
    }
}
