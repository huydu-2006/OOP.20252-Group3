package main.java.model.config;

public record CarnivoreParams(
        double maxEnergy,
        int viewRange,
        int maxAge,
        double reproductionEnergyThreshold,
        double birthRate,
        double deathRate,
        double initialEnergy
) {
    public static final double DEFAULT_MAX_ENERGY = 100;
    public static final int DEFAULT_VIEW_RANGE = 5;
    public static final int DEFAULT_MAX_AGE = 400;
    public static final double DEFAULT_REPRODUCTION_THRESHOLD = 0.7;

    public static CarnivoreParams withHalfInitialEnergy(
            double maxEnergy, int viewRange, int maxAge,
            double reproductionEnergyThreshold, double birthRate, double deathRate) {
        return new CarnivoreParams(maxEnergy, viewRange, maxAge, reproductionEnergyThreshold,
                birthRate, deathRate, 0.5 * maxEnergy);
    }
}
