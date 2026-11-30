import java.awt.Color;
import java.util.*;

import Homes.Hole;
import animals.*;
import itumulator.executable.DisplayInformation;
import itumulator.executable.Program;
import plants.Grass;
import itumulator.world.Location;
import itumulator.world.World;

public class Main {
    public static void main(String[] args) {
        int size = 15;
        Program p = new Program(size, 800, 200);
        World w = p.getWorld();

        Grass.spawn(10, w);
        Rabbit.spawn(20, w);
        Wolf.spawn(3, w);
        Wolf.spawn(3, w);
        Bear.spawn(1, w);
        DisplayInformation di = new DisplayInformation(Color.green, "grass");
        p.setDisplayInformation(Grass.class, di);
        DisplayInformation diiRabbit = new DisplayInformation(Color.white, "rabbit-large");
        p.setDisplayInformation(Rabbit.class, diiRabbit);
        DisplayInformation diiBabyRabbit = new DisplayInformation(Color.white, "rabbit-small");
        p.setDisplayInformation(babyRabbit.class, diiBabyRabbit);
        DisplayInformation diiHole = new DisplayInformation(Color.white, "hole-small");
        p.setDisplayInformation(Hole.class, diiHole);
        DisplayInformation diiWolf = new DisplayInformation(Color.white, "wolf");
        p.setDisplayInformation(Wolf.class, diiWolf);
        DisplayInformation diiBabyWolf = new DisplayInformation(Color.white, "wolf-small");
        p.setDisplayInformation(babyWolf.class, diiBabyWolf);
        DisplayInformation diiBear = new DisplayInformation(Color.white, "bear");
        p.setDisplayInformation(Bear.class, diiBear);
        p.show();
    }
}