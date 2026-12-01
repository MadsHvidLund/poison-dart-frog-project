import java.awt.Color;
import java.util.*;

import Homes.Hole;
import animals.*;
import itumulator.executable.DisplayInformation;
import itumulator.executable.Program;
import plants.Berry;
import plants.Grass;
import itumulator.world.Location;
import itumulator.world.World;

public class Main {
    public static void main(String[] args) {


        int size = 8;
        Program p = new Program(size, 800, 400);
        World w = p.getWorld();

        Grass.spawn(10, w);
        Rabbit.spawn(1, w);
        Wolf.spawn(3, w);
        Wolf.spawn(1, w);
        Bear.spawn(1, w);
        Berry.spawn(3, w);
        setDisplay(p, Grass.class, Color.green, "grass");
        setDisplay(p, Rabbit.class, Color.white, "rabbit-large");
        setDisplay(p, babyRabbit.class, Color.white, "rabbit-small");
        setDisplay(p, Hole.class, Color.white, "hole-small");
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