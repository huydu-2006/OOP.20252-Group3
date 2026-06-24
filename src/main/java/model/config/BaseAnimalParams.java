package main.java.model.config;

public record BaseAnimalParams(
        int movementSpeed,
        double energyDecayRate,
        int offspringFollowAge,
        double energyEfficiency
) {
    public static final int DEFAULT_MOVEMENT_SPEED = 1;
    public static final double DEFAULT_ENERGY_DECAY_RATE = 0.003;
    public static final int DEFAULT_OFFSPRING_FOLLOW_AGE = 5;
    public static final double DEFAULT_ENERGY_EFFICIENCY = 0.1;

    public static final BaseAnimalParams DEFAULT = new BaseAnimalParams(
            DEFAULT_MOVEMENT_SPEED,
            DEFAULT_ENERGY_DECAY_RATE,
            DEFAULT_OFFSPRING_FOLLOW_AGE,
            DEFAULT_ENERGY_EFFICIENCY
    );
}
