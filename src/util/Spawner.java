package util;

import itumulator.world.World;

/**
 * Noget der kan sætte en type objekter ind i verdenen.
 * WorldLoader har én Spawner for hver type der kan stå i en inputfil.
 */
public interface Spawner {
    /** Sætter det givne antal objekter ind i verdenen. */
    void spawn(int amount, World world);
}
