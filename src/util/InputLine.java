package util;

import itumulator.world.Location;

/**
 * Én linje fra en inputfil, fx "grass 3", "rabbit 2-5" eller "bear 1 (3,4)".
 * Gemmer typen, det mindste og største antal og en position hvis der står en.
 */
public class InputLine {
    private String objectType;
    private int minAmountToSpawn;
    private int maxAmountToSpawn;
    private Location location;

    /**
     * Deler linjen op i ord. Ordene før tallet er typen (fx "carcass fungi").
     * Tallet er et antal eller et interval som 2-5, og til sidst kan der stå en position.
     * Giver en fejl hvis linjen ikke kan læses.
     */
    public InputLine(String line) {
        String[] words = line.trim().toLowerCase().split("\\s+");
        objectType = words[0];

        int amountPosition = 1;
        while (amountPosition < words.length && !startsWithDigit(words[amountPosition])) {
            amountPosition++;
        }

        boolean lineHasNoAmount = amountPosition == words.length;
        if (lineHasNoAmount) {
            throw new IllegalArgumentException("Line contains no spawn amount: \"" + line + "\"");
        }

        for (int i = 1; i < amountPosition; i++) {
            objectType = objectType + " " + words[i];
        }

        String amount = words[amountPosition];
        if (amount.contains("-")) {
            String[] minAndMax = amount.split("-");
            if (minAndMax.length != 2) {
                throw new IllegalArgumentException("Spawn range must be displayed as an interval, but was \"" + amount + "\" in line: \"" + line + "\"");
            }
            minAmountToSpawn = parseSpawnAmount(minAndMax[0], line);
            maxAmountToSpawn = parseSpawnAmount(minAndMax[1], line);
        } else {
            minAmountToSpawn = parseSpawnAmount(amount, line);
            maxAmountToSpawn = minAmountToSpawn;
        }

        if (minAmountToSpawn > maxAmountToSpawn) {
            throw new IllegalArgumentException("Smallest spawn amount is bigger than the largest in line: \"" + line + "\"");
        }

        if (amountPosition + 1 < words.length) {
            String position = "";
            for (int i = amountPosition + 1; i < words.length; i++) {
                position = position + words[i];
            }
            location = parseLocation(position, line);

            if (maxAmountToSpawn > 1) {
                throw new IllegalArgumentException("A position can only be given when exactly one object is placed, in line: \"" + line + "\"");
            }
        }
    }

    /** Læser en position skrevet som (x,y). Giver en fejl hvis den er skrevet forkert. */
    private Location parseLocation(String position, String line) {
        String errorMessage = "Position must be written as (x,y), but was \"" + position + "\" in line: \"" + line + "\"";
        if (!position.startsWith("(") || !position.endsWith(")")) {
            throw new IllegalArgumentException(errorMessage);
        }
        String[] xAndY = position.substring(1, position.length() - 1).split(",");
        if (xAndY.length != 2) {
            throw new IllegalArgumentException(errorMessage);
        }
        try {
            int x = Integer.parseInt(xAndY[0]);
            int y = Integer.parseInt(xAndY[1]);
            return new Location(x, y);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    /** Laver teksten om til et heltal. Giver en fejl med hele linjen hvis det ikke er et tal. */
    private int parseSpawnAmount(String text, String line) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("\"" + text + "\" is not a valid whole number in line: \"" + line + "\"");
        }
    }

    private boolean startsWithDigit(String word) {
        return !word.isEmpty() && Character.isDigit(word.charAt(0));
    }

    public String getObjectType() {
        return objectType;
    }

    public int getMinAmountToSpawn() {
        return minAmountToSpawn;
    }

    public int getMaxAmountToSpawn() {
        return maxAmountToSpawn;
    }

    public Location getLocation() {
        return location;
    }
}
