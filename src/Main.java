import java.awt.Color;
import java.util.*;

import Homes.Hole;
import animals.babyRabbit;
import itumulator.executable.DisplayInformation;
import itumulator.executable.Program;
import plants.Grass;
import animals.Rabbit;
import itumulator.world.Location;
import itumulator.world.World;

public class Main {
    public static void main(String[] args) {
        int size = 10;
        Program p = new Program(size, 800, 75);
        World w = p.getWorld();

        Grass.spawn(3, w);
        Rabbit.spawn(5, w);
        DisplayInformation di = new DisplayInformation(Color.green, "grass");
        p.setDisplayInformation(Grass.class, di);
        DisplayInformation diiRabbit = new DisplayInformation(Color.white, "rabbit-large");
        p.setDisplayInformation(Rabbit.class, diiRabbit);
        DisplayInformation diiBabyRabbit = new DisplayInformation(Color.white, "rabbit-small");
        p.setDisplayInformation(babyRabbit.class, diiBabyRabbit);
        DisplayInformation diiHole = new DisplayInformation(Color.white, "hole");
        p.setDisplayInformation(Hole.class, diiHole);
        p.show();
    }
}