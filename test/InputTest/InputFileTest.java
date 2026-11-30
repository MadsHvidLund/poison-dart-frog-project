package InputTest;

import org.junit.jupiter.api.Test;
import util.InputFile;
import util.InputLine;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class InputFileTest {

    @Test
    void worldSizeIsReadFromFirstLine() throws IOException {
        int expectedWorldSize = 5;

        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1a.txt");

        assertEquals(expectedWorldSize, inputFile.getWorldSize());
    }

    @Test
    void eachLineContainingObjectBecomesInputLine() throws IOException {
        int expectedNumberOfLines = 1;
        int expectedAmount = 3;

        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1a.txt");
        InputLine firstLine = inputFile.getLines().get(0);

        assertEquals(expectedNumberOfLines, inputFile.getLines().size());
        assertEquals("grass", firstLine.getObjectType());
        assertEquals(expectedAmount, firstLine.getMinAmountToSpawn());
        assertEquals(expectedAmount, firstLine.getMaxAmountToSpawn());
    }

    @Test
    void linesAreSkippedIfBlank() throws IOException {
        int expectedNumberOfLines = 2;

        InputFile inputFile = new InputFile("resources/Data/week-1/t1-1c.txt");

        assertEquals(expectedNumberOfLines, inputFile.getLines().size());
    }

    @Test
    void sameTypeOnTwoLinesStaysSeparate() throws IOException {
        int expectedNumberOfLines = 3;

        InputFile inputFile = new InputFile("resources/Data/week-2/t2-3a.txt");
        InputLine secondLine = inputFile.getLines().get(1);
        InputLine thirdLine = inputFile.getLines().get(2);

        assertEquals(expectedNumberOfLines, inputFile.getLines().size());
        assertEquals("wolf", secondLine.getObjectType());
        assertEquals("wolf", thirdLine.getObjectType());
    }

    @Test
    void missingFileThrows() {
        assertThrows(FileNotFoundException.class, () -> new InputFile("resources/Data/week-1/does-not-exist.txt"));
    }

    @Test
    void emptyFileThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputFile("resources/Data/Additional tests/Empty_file"));
    }

    @Test
    void fileWithoutWorldSizeThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputFile("resources/Data/Additional tests/File_without_worldsize"));
    }

    @Test
    void fileWithInvalidLineThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InputFile("resources/Data/Additional tests/File_with_invalid_line"));
    }
}
