package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * En indlæst inputfil. Første linje er bestemmer størrelsen på verdenen,
 * og hver af de andre linjer bliver til en InputLine.
 */
public class InputFile {
    private int worldSize;
    private ArrayList<InputLine> lines;

    /**
     * Læser filen linje for linje. Tomme linjer springes over.
     * Giver en fejl hvis filen er tom eller hvis første linje ikke er et tal.
     */
    public InputFile(String path) throws IOException {
        lines = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(path));
        String firstLine = reader.readLine();
        if (firstLine == null) {
            throw new IllegalArgumentException("File is empty: " + path);
        }
        try {
            worldSize = Integer.parseInt(firstLine.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("First line of " + path + " must be the world size, but was: \"" + firstLine + "\"");
        }

        String line = reader.readLine();
        while (line != null) {
            line = line.trim();
            if (!line.isEmpty()) {
                lines.add(new InputLine(line));
            }
            line = reader.readLine();
        }
        reader.close();
    }

    public int getWorldSize() {
        return worldSize;
    }

    public ArrayList<InputLine> getLines() {
        return lines;
    }
}
