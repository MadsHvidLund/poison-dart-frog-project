package InputTest;

import itumulator.world.Location;
import org.junit.jupiter.api.Test;
import util.InputLine;

import static org.junit.jupiter.api.Assertions.*;

public class InputLineTest {

    @Test
    void singleSpawnAmountGivesSameMinAndMax() {
        int expectedAmount = 3;

        InputLine line = new InputLine("grass 3");

        assertEquals("grass", line.getObjectType());
        assertEquals(expectedAmount, line.getMinAmountToSpawn());
        assertEquals(expectedAmount, line.getMaxAmountToSpawn());
    }

    @Test
    void intervalDifferentiateMinAndMax() {
        int expectedMinAmount = 2;
        int expectedMaxAmount = 4;

        InputLine line = new InputLine("rabbit 2-4");

        assertEquals("rabbit", line.getObjectType());
        assertEquals(expectedMinAmount, line.getMinAmountToSpawn());
        assertEquals(expectedMaxAmount, line.getMaxAmountToSpawn());
    }

    @Test
    void typeIsReadAsLowercase() {
        InputLine line = new InputLine("Carcass 2-5");

        assertEquals("carcass", line.getObjectType());
    }

    @Test
    void extraWordBeforeSpawnAmountIsPartOfType() {
        int expectedMinAmount = 5;
        int expectedMaxAmount = 10;

        InputLine line = new InputLine("carcass fungi 5-10");

        assertEquals("carcass fungi", line.getObjectType());
        assertEquals(expectedMinAmount, line.getMinAmountToSpawn());
        assertEquals(expectedMaxAmount, line.getMaxAmountToSpawn());
    }

    @Test
    void positionAfterSpawnAmountIsRead() {
        int expectedAmount = 1;
        Location expectedLocation = new Location(3, 5);

        InputLine line = new InputLine("bear 1 (3,5)");

        assertEquals("bear", line.getObjectType());
        assertEquals(expectedAmount, line.getMinAmountToSpawn());
        assertEquals(expectedAmount, line.getMaxAmountToSpawn());
        assertEquals(expectedLocation, line.getLocation());
    }

    @Test
    void lineWithoutPositionHasNoLocation() {
        InputLine line = new InputLine("bear 1");

        assertNull(line.getLocation());
    }

    @Test
    void extraSpacesBetweenWordsAreIgnored() {
        int expectedMinAmount = 5;
        int expectedMaxAmount = 10;

        InputLine line = new InputLine("carcass  fungi  5-10");

        assertEquals("carcass fungi", line.getObjectType());
        assertEquals(expectedMinAmount, line.getMinAmountToSpawn());
        assertEquals(expectedMaxAmount, line.getMaxAmountToSpawn());
    }

    @Test
    void positionWithSpaceIsRead() {
        Location expectedLocation = new Location(3, 5);

        InputLine line = new InputLine("bear 1 (3, 5)");

        assertEquals(expectedLocation, line.getLocation());
    }

    @Test
    void positionWithoutParenthesesThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputLine("bear 1 (3,5"));
    }

    @Test
    void positionWithLettersThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputLine("bear 1 (a,b)"));
    }

    @Test
    void positionWithMoreThanOneObjectThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputLine("bear 2 (3,5)"));
    }

    @Test
    void lineWithoutSpawnAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputLine("grass"));
    }

    @Test
    void intervalMissingNumberThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputLine("grass 5-"));
    }

    @Test
    void spawnAmountWithLettersThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputLine("grass 3x"));
    }

    @Test
    void reversedIntervalThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputLine("grass 10-5"));
    }
}
