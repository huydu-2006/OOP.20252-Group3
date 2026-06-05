package main.java.model.engine;

import java.util.Random;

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

    public static Random getRandom() {
        return random;
    }
}
