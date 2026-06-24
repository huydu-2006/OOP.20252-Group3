package main.java.model.config;

public record ScenarioPreset(
        PlantParams plantParams,
        HerbivoreParams herbivoreParams,
        CarnivoreParams carnivoreParams,
        int initialPlants,
        int initialHerbivores,
        int initialCarnivores,
        double plantCapacityRatio,
        int plantSpawnInterval
) {

    public static ScenarioPreset of(ScenarioType type) {
        return switch (type) {
            case BALANCED -> new ScenarioPreset(
                    PlantParams.withHalfInitialEnergy(
                            PlantParams.DEFAULT_PHOTOSYNTHESIS_RATE,
                            PlantParams.DEFAULT_MAX_ENERGY),
                    HerbivoreParams.withHalfInitialEnergy(
                            HerbivoreParams.DEFAULT_MAX_ENERGY,
                            HerbivoreParams.DEFAULT_VIEW_RANGE,
                            HerbivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                            0.6),
                    CarnivoreParams.withHalfInitialEnergy(
                            CarnivoreParams.DEFAULT_MAX_ENERGY,
                            CarnivoreParams.DEFAULT_VIEW_RANGE,
                            CarnivoreParams.DEFAULT_MAX_AGE,
                            CarnivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                            0.05, 0.05),
                    100, 20, 3,
                    0.25, 5
            );

            case OVERPOPULATION -> new ScenarioPreset(
                    PlantParams.withHalfInitialEnergy(
                            PlantParams.DEFAULT_PHOTOSYNTHESIS_RATE,
                            PlantParams.DEFAULT_MAX_ENERGY),
                    HerbivoreParams.withHalfInitialEnergy(
                            HerbivoreParams.DEFAULT_MAX_ENERGY,
                            HerbivoreParams.DEFAULT_VIEW_RANGE,
                            HerbivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                            0.8),
                    CarnivoreParams.withHalfInitialEnergy(
                            CarnivoreParams.DEFAULT_MAX_ENERGY,
                            CarnivoreParams.DEFAULT_VIEW_RANGE,
                            CarnivoreParams.DEFAULT_MAX_AGE,
                            CarnivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                            0.08, 0.005),
                    500, 100, 10,
                    0.4, 5
            );

            case EXTINCTION -> new ScenarioPreset(
                    PlantParams.withHalfInitialEnergy(
                            PlantParams.DEFAULT_PHOTOSYNTHESIS_RATE,
                            PlantParams.DEFAULT_MAX_ENERGY),
                    HerbivoreParams.withHalfInitialEnergy(
                            HerbivoreParams.DEFAULT_MAX_ENERGY,
                            HerbivoreParams.DEFAULT_VIEW_RANGE,
                            HerbivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                            0.2),
                    CarnivoreParams.withHalfInitialEnergy(
                            CarnivoreParams.DEFAULT_MAX_ENERGY,
                            CarnivoreParams.DEFAULT_VIEW_RANGE,
                            CarnivoreParams.DEFAULT_MAX_AGE,
                            CarnivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                            0.01, 0.1),
                    30, 15, 2,
                    0.05, 15
            );

            case USER_CHOICE -> null;
        };
    }
}
