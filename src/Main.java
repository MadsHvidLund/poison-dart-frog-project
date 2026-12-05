import java.awt.Color;
import java.util.*;

import Homes.Den;
import Homes.Hole;
import animals.*;
import itumulator.executable.DisplayInformation;
import itumulator.executable.Program;
import plants.Berry;
import plants.Grass;
import itumulator.world.Location;
import itumulator.world.World;
import util.InputFile;
import util.WorldLoader;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String path = "resources/Data/week-3/t3-2ab.txt";
        InputFile inputFile = new InputFile(path);

        int size = inputFile.getWorldSize();
        Program p = new Program(size, 800, 400);
        World w = p.getWorld();

        WorldLoader.populate(w, inputFile);
        setDisplay(p, Grass.class, Color.green, "grass");
        setDisplay(p, Rabbit.class, Color.white, "rabbit-large");
        setDisplay(p, BabyRabbit.class, Color.white, "rabbit-small");
        setDisplay(p, Hole.class, Color.white, "hole-small");
        setDisplay(p, Den.class, Color.white, "hole");
        setDisplay(p, Wolf.class, Color.white, "wolf");
        setDisplay(p, babyWolf.class, Color.white, "wolf-small");
        setDisplay(p, Bear.class, Color.white, "bear");
        setDisplay(p, Berry.class, Color.white, "bush-berries");
        p.show();
    }

    private static void setDisplay(Program p, Class<?> type, Color color, String image) {
        p.setDisplayInformation(type, new DisplayInformation(color, image));
    }
}