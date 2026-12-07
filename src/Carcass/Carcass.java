package Carcass;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.WorldObject;
import itumulator.world.Location;
import itumulator.world.World;
import plants.Fungi;

import java.awt.*;

/**
 * Et ådsel som et dyr efterlader når det dør. Det kan være lille eller stort.
 * Rovdyr kan spise af det, og det rådner langsomt væk. Får det svamp,
 * bliver der en svamp tilbage når ådslet er væk.
 */
public class Carcass extends WorldObject implements DynamicDisplayInformationProvider {
    boolean isSmall;
    boolean originalIsSmall;
    int eatPoint;
    int decay;
    boolean hasFungi = false;
    double gainFungiChance = 0.01;
    /**
     * Laver et ådsel. Størrelse 0 giver et lille ådsel.
     * Alt andet giver et stort ådsel som har mere kød og holder længere før det rådner væk.
     */
    public Carcass(int size) {
        if (size == 0) {
            eatPoint = 12;
            decay = 20;
            isSmall = true;
            originalIsSmall = true;
        }
        else {
            eatPoint = 24;
            decay = 40;
            isSmall = false;
            originalIsSmall = false;
        }
    }

    /** Spawner et ådsel med den givne størrelse på et bestemt felt (bruges primært kun til testing). */
    public static Carcass spawn(World world, int size, Location loc) {
        Carcass carcass = new Carcass(size);
        world.setTile(loc, carcass);
        return carcass;
    }

    /**
     * Lægger et antal små ådsler på tilfældige frie felter.
     * Er withFungi true, har ådslerne svamp fra start.(Buges primært til testing)
     */
    public static void spawn(int amount, World world, boolean withFungi) {
        int placed = 0;
        while (placed < amount) {
            Carcass carcass = spawn(world, 0, randomFreeTile(world));
            if (withFungi) {
                carcass.gainFungi(world);
            }
            placed++;
        }
    }

    /** Tæller ned hver runde. Når tiden er gået, forsvinder ådslet. */
    public void decay(World world) {
        if (decay > 0) decay--;
        else {
            remove(world);
        }
    }

    /**
     * Fjerner ådslet. hasFugni = true kommer der en svamp på samme felt,
     * lille eller stor alt efter hvor stort ådslet var fra start.
     */
    private void remove(World world) {
        Location loc = world.getLocation(this);
        world.delete(this);
        if (hasFungi) {
            int size;
            if(originalIsSmall) size = 0;
            else size = 1;
            Fungi.spawn(world, loc, size);
        }
    }

    /**
     * Et dyr tager en bid af ådslet. Når der næsten ikke er mere kød, ser ådslet mindre ud,
     * og når alt er spist, forsvinder det. Giver false hvis der ikke er mere at spise.
     */
    public boolean eat(World world) {
        if (eatPoint <= 0) return false;
        eatPoint--;
        if (eatPoint <= 2) {
            isSmall = true;
        }
        if (eatPoint == 0) {
            remove(world);
        }
        return true;
    }
    /** Giver med en lille chance ådslet svamp. */
    public void gainRandomFungi(World world) {
        if(rand.nextDouble() < gainFungiChance) {
            hasFungi = true;
        }
    }
    /** Giver ådslet svamp med det samme. */
    public void gainFungi(World world) {
        hasFungi = true;
    }

    public boolean getHasFungi(World world) {
        return hasFungi;
    }

    @Override
    public DisplayInformation getInformation() {
        if (isSmall) {
            return new DisplayInformation(Color.white, "carcass-small");
        }
        else {
            return new DisplayInformation(Color.white, "carcass");
        }
    }
    /** Hver runde rådner ådslet lidt. Findes det stadig, kan det få svamp. */
    @Override
    public void act(World world) {
        decay(world);
        if (!world.contains(this)) return;
        gainRandomFungi(world);
    }
}
