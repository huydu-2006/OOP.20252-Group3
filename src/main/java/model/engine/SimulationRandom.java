package main.java.model.engine;

import java.util.Random;
import java.util.List;
import java.util.Collections;
/**
    * A class using singeleton pattern for purpose of synchronizing random generator of
    * entire program
 */
public final class SimulationRandom {
    private static Random random = new Random();

    private SimulationRandom() {
    }

    public static void setSeed(long seed) {
        random = new Random(seed);
    }

    public static double nextDouble() {
        return random.nextDouble();
    }

    public static int nextInt(int bound) {
        return random.nextInt(bound);
    }

    public static void shuffle(List<?> lst) {
        Collections.shuffle(lst, random);
    }
}
