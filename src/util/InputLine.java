package util;

public class InputLine {
    private String objectType;
    private int minAmountToSpawn;
    private int maxAmountToSpawn;

    public InputLine(String line) {
        String[] words = line.trim().toLowerCase().split(" ");
        objectType = words[0];

        //Identificerer, hvor mængden er placeret i linjen. F.eks "grass 3-10", er mængden placeret på index 1 her
        int amountPosition = 1;
        while (amountPosition < words.length && !startsWithDigit(words[amountPosition])) {
            amountPosition++;
        }

        //Der er ik kan findes en mængde, smides der en exception.
        boolean lineHasNoAmount = amountPosition == words.length;
        if (lineHasNoAmount) {
            throw new IllegalArgumentException("Line contains no spawn amount: \"" + line + "\"");
        }

        //Hvis mængden af objekter der skal spawnes er vist som et interval. F.eks "rabbit 1-3".
        String amount = words[amountPosition];
        if (amount.contains("-")) {
            String[] minAndMax = amount.split("-");
            if (minAndMax.length != 2) { //Der må kun være 2 tal, hvis der er flere smides der en exception.
                throw new IllegalArgumentException("Spawn range must be displayed as an interval, but was \"" + amount + "\" in line: \"" + line + "\"");
            }
            minAmountToSpawn = parseSpawnAmount(minAndMax[0], line);
            maxAmountToSpawn = parseSpawnAmount(minAndMax[1], line);
        } else {
            minAmountToSpawn = parseSpawnAmount(amount, line);
            maxAmountToSpawn = minAmountToSpawn;
        }

        if (minAmountToSpawn > maxAmountToSpawn) { // Hvis intervallet skrives 10-5, eller 7-4.
            throw new IllegalArgumentException("Smallest spawn amount is bigger than the largest in line: \"" + line + "\"");
        }
    }

    private int parseSpawnAmount(String text, String line) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("\"" + text + "\" is not a valid whole number in line: \"" + line + "\"");
        }
    }

    //Simpel check, som returnere true eller false, alt efter om det første char i hver string er et tal eller bogstav.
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
}
