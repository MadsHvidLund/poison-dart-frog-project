package animals;

import Homes.Den;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.World;

import java.awt.*;
import java.util.*;
import java.util.List;
import animals.Rabbit;

/**
 * Ulve lever i flokke (Pack) og følger flokkens leder.
 * Om dagen spiser de ådsler og jager kaniner, og lederen kan grave en hule.
 * Om natten går flokken ind i hulen hvor ulvene kan få unger.
 */
public class Wolf extends Predator implements DynamicDisplayInformationProvider {
    boolean inHome = false;
    double burrowChance = 0.1;
    Pack pack;
    boolean wolfSleep = false;

    public Wolf(int age, boolean canReproduce, String name, int energy, int maxEnergy, int carcassSize) {
        super(age, canReproduce, name, energy, maxEnergy, carcassSize);
        preyTypes.add(Rabbit.class);
        this.minDieAge = 40;
        this.maxDieAge = 45;
        this.reproduceChance = 0.1;
        this.eatChance = 0.3;
        this.carcassSize = 0;
    }
    @Override
    public DisplayInformation getInformation() {
        if(wolfSleep) {
            return new DisplayInformation(Color.white, "wolf-sleeping");
        }
        return new DisplayInformation(Color.white, "wolf");
    }

    /**
     * Sætter et antal ulve på tilfældige frie felter.
     * Alle ulve fra samme kald kommer i den samme nye flok.
     */
    public static void spawn(int amount, World world) {
        int placed = 0;
        Pack pack = new Pack();
        while (placed < amount) {
            Wolf wolf = new Wolf(5, false, "wolf", 90, 90, 0);
            world.setTile(randomFreeTile(world), wolf);
            placed++;
            pack.add(wolf);
        }
    }

    /** Står der en voksen ulv fra en anden flok ved siden af, slås de to ulve. */
    public void checkFight(World world) {
        Location loc = world.getLocation(this);   
        Set<Wolf> wolves = world.getAll(Wolf.class, world.getSurroundingTiles(loc, 1));
        for(Wolf wolf : wolves) {
            if (wolf.pack != this.pack && wolf.age >= 5) {
                fight(wolf, world);
                return;
            }
        }
    }

    /** To ulve slås. Begge mister 20 energi og kan dø af det. */
    public void fight(Wolf enemy, World world) {
        this.decreaseEnergy(20);
        enemy.decreaseEnergy(20);

        this.checkDeath(world);
        enemy.checkDeath(world);
    }

    /**
     * Ulven går et skridt mod flokkens leder. Er ulven selv lederen
     * eller er den alene, går den bare et tilfældigt sted hen.
     */
    public void moveTowardsPack(Wolf wolf, World world) {
        if (pack.getMembers().size() <= 1) {
            move(wolf, world);
            return;
        }

        Wolf leader = pack.getMembers().getFirst();
        if (this == leader || !world.isOnTile(leader)) {
            move(wolf, world);
            return;
        }

        stepToward(world, world.getLocation(leader));
    }

    /**
     * Kun flokkens leder kan grave en hule, og kun hvis flokken ikke har en.
     * Med en lille chance graver lederen hulen der hvor den står.
     */
    public void burrow(World world) {
        if (this != pack.getMembers().getFirst()) return;
        if (this.inHome || pack.getHome() != null) return;

        Location loc = world.getLocation(this);
        if (rand.nextDouble() <= burrowChance && !world.containsNonBlocking(loc)) {
            world.setTile(loc, new Den());
            pack.setHome(loc);
        }
    }

    /**
     * Ulven går et skridt mod flokkens hule. Står den på hulen, går den ind og forsvinder
     * fra kortet. Giver false hvis flokken ikke har en hule.
     */
    public boolean moveToHome(World world) {
        if (inHome) return true;
        Location loc = world.getLocation(this);

        if(pack.getHome() == null) return false;
        Location homeLoc = pack.getHome();
        if (loc.equals(homeLoc)) {
            inHome = true;
            canReproduce = true;
            world.remove(this);
            return true;
        }
        stepToward(world, homeLoc);
        return true;
    }



    /** Ulven kommer ud af hulen igen hvis der ikke står noget oven på hulen. */
    public void exitHome(World world) {
        Location holeLoc = pack.getHome();
        if (world.isTileEmpty(holeLoc)) {
            world.setTile(holeLoc, this);
            inHome = false;
            canReproduce = false;
        }
    }

    /**
     * Er ulven i hulen sammen med en anden ulv fra flokken og har over 30 energi, kan den
     * med en vis chance få en unge ved siden af hulen. Ungen kommer med i flokken. Det koster 30 energi.
     */
    public void reproduce(World world) {
        if (!this.canReproduce || this.energy <= 30) return;
        if (!hasPackMateInHome()) return;
        Location loc = pack.getHome();

        if (rand.nextDouble() < reproduceChance) {
            List<Location> free = new ArrayList<>(world.getEmptySurroundingTiles(loc));
            if (free.isEmpty()) return;

            Location babyLoc = free.get(rand.nextInt(free.size()));
            babyWolf baby = new babyWolf(0, false, "BabyWolf", 100, 100, 0);
            world.setTile(babyLoc, baby);
            pack.add(baby);
            this.energy -= 30;
        }
    }

    /** Tjekker om en anden ulv fra flokken også er inde i hulen. */
    private boolean hasPackMateInHome() {
        for (Wolf member : pack.getMembers()) {
            if (member != this && member.inHome) {
                return true;
            }
        }
        return false;
    }

    /** Når ulven dør, bliver den også taget ud af sin flok. */
    @Override
    public void die(World world) {
        pack.remove(this);
        super.die(world);


    }

    /**
     * Det ulven gør hver runde. Om dagen kommer den ud af hulen, slås med fremmede ulve,
     * spiser ådsler eller jager, og ellers følger den flokken. Lederen kan grave en hule.
     * Om natten går ulven i hulen og kan få unger. Har flokken ingen hule, sover den hvor den står.
     */
    public void act(World world) {
        if (!world.contains(this)) return;
        if (world.isDay()) {
            wolfSleep = false;
            if (inHome) {
                exitHome(world);
                return;
            }
            checkFight(world);
            if (!world.contains(this)) return;
            if (!seekCarcass(world) && !hunt(world)) {
                moveTowardsPack(this, world);
            }
            age();
            checkDeath(world);
            if (!world.contains(this)) return;
            burrow(world);
        } else {
            if (pack.getHome() == null) {
                wolfSleep = true;
                checkDeath(world);
            }
            else {
                moveToHome(world);
                checkDeath(world);
                if (!world.contains(this)) return;
                if (inHome) reproduce(world);
            }
        }
    }
}

