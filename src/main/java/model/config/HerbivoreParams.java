package main.java.model.config;

public record HerbivoreParams(
        double maxEnergy,
        int viewRange,
        double reproductionEnergyThreshold,
        double birthRate,
        double initialEnergy
) {
    public static final double DEFAULT_MAX_ENERGY = 100;
    public static final int DEFAULT_VIEW_RANGE = 3;
    public static final double DEFAULT_REPRODUCTION_THRESHOLD = 0.65;

    public static HerbivoreParams withHalfInitialEnergy(
            double maxEnergy, int viewRange,
            double reproductionEnergyThreshold, double birthRate) {
        return new HerbivoreParams(maxEnergy, viewRange, reproductionEnergyThreshold,
                birthRate, 0.5 * maxEnergy);
    }
}
