package main.java.model.config;

public record PlantParams(double photosynthesisRate, double maxEnergy, double initialEnergy) {

    public static final double DEFAULT_PHOTOSYNTHESIS_RATE = 5.0;
    public static final double DEFAULT_MAX_ENERGY = 50;

    public static PlantParams withHalfInitialEnergy(double photosynthesisRate, double maxEnergy) {
        return new PlantParams(photosynthesisRate, maxEnergy, 0.5 * maxEnergy);
    }
}
