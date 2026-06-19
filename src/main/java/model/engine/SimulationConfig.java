package main.java.model.engine;

public class SimulationConfig {
    private int gridSize = 40;

    private int initialPlants;
    private int initialHerbivores;
    private int initialCarnivores;
    private final int maxHistorySize = 1000;

    private final double energyEfficiency = 0.1;
    private final double energyDecayRate = 0.003;

    private final double plantPhotosynthesisRate = 5.0;
    private final double plantMaxEnergy = 50;
    private double plantInitialEnergy;

    private final double carnivoreMaxEnergy = 100;
    private double carnivoreBirthRate;
    private double carnivoreDeathRate;
    private double carnivoreInitialEnergy;
    private final int carnivoreViewRange = 5;
    private final int carnivoreMaxAge = 400;
    private final double carnivoreReproductionEnergyThreshold = 0.7;

    private final double herbivoreMaxEnergy = 100;
    private double herbivoreBirthRate;
    private double herbivoreInitialEnergy;
    private final int herbivoreViewRange = 3;
    private final double herbivoreReproductionEnergyThreshold = 0.65;

    private final int movementSpeed = 1;
    private final int offspringFollowAge = 5;

    private double plantCapacityRatio;
    private int plantSpawnInterval = 5;
    private int plantsPerSpawn;
    private ScenarioType scenario;

    private boolean lock = false;

    public SimulationConfig(ScenarioType scenario,int gridSize) throws IllegalArgumentException {
        if (scenario == null) throw new IllegalArgumentException("Scenario cannot be null.");
        this.scenario = scenario;
        this.gridSize = gridSize;
        this.plantsPerSpawn = (int) (0.025 * getMaxPlants());
        applyScenarioDefaults(scenario);
    }

    public SimulationConfig(ScenarioType scenario, int gridSize, double carnivoreDeathRate, int initialPlants,
                            int initialHerbivores, int initialCarnivores, double plantCapacityRatio) throws IllegalArgumentException {
        if (scenario == null) throw new IllegalArgumentException("Scenario cannot be null.");
        this.scenario = scenario;

        plantInitialEnergy = 0.5 * plantMaxEnergy;
        herbivoreInitialEnergy = 0.5 * herbivoreMaxEnergy;
        carnivoreInitialEnergy = 0.5 * carnivoreMaxEnergy;

        this.gridSize = gridSize;
        this.carnivoreDeathRate = carnivoreDeathRate;
        this.initialPlants = initialPlants;
        this.initialHerbivores = initialHerbivores;
        this.initialCarnivores = initialCarnivores;
        this.plantCapacityRatio = plantCapacityRatio;
    }

    private void applyScenarioDefaults(ScenarioType scenario) {
        plantInitialEnergy = 0.5 * plantMaxEnergy;
        herbivoreInitialEnergy = 0.5 * herbivoreMaxEnergy;
        carnivoreInitialEnergy = 0.5 * carnivoreMaxEnergy;

        switch (scenario) {
            case BALANCED:
                herbivoreBirthRate = 0.6;
                carnivoreBirthRate = 0.05;
                carnivoreDeathRate = 0.05;
                initialPlants = 100;
                initialHerbivores = 20;
                initialCarnivores = 3;
                plantCapacityRatio = 0.25;
                break;

            case OVERPOPULATION:
                herbivoreBirthRate = 0.8;
                carnivoreBirthRate = 0.08;
                carnivoreDeathRate = 0.005;
                initialPlants = 500;
                initialHerbivores = 100;
                initialCarnivores = 10;
                plantCapacityRatio = 0.4;
                break;

            case EXTINCTION:
                herbivoreBirthRate = 0.2;
                carnivoreBirthRate = 0.01;
                carnivoreDeathRate = 0.1;
                initialPlants = 30;
                initialHerbivores = 15;
                initialCarnivores = 2;
                plantCapacityRatio = 0.05;
                plantSpawnInterval = 15;
                break;
        }
        plantsPerSpawn = (int) (0.025 * getMaxPlants());
    }

    // Getters
    public int getGridSize() {
        return gridSize;
    }

    public double getHerbivoreBirthRate() {
        return herbivoreBirthRate;
    }

    public double getCarnivoreBirthRate() {
        return carnivoreBirthRate;
    }

    public double getEnergyEfficiency() {
        return energyEfficiency;
    }

    public double getEnergyDecayRate() {
        return energyDecayRate;
    }

    public int getMovementSpeed() {
        return movementSpeed;
    }

    public int getOffspringFollowAge() {
        return offspringFollowAge;
    }

    public int getInitialPlants() {
        return initialPlants;
    }

    public int getInitialHerbivores() {
        return initialHerbivores;
    }

    public int getInitialCarnivores() {
        return initialCarnivores;
    }

    public ScenarioType getScenario() {
        return scenario;
    }

    public double getPlantPhotosynthesisRate() {
        return plantPhotosynthesisRate;
    }

    public int getCarnivoreViewRange() {
        return carnivoreViewRange;
    }

    public int getHerbivoreViewRange() {
        return herbivoreViewRange;
    }

    public double getPlantMaxEnergy() {
        return plantMaxEnergy;
    }

    public double getHerbivoreMaxEnergy() {
        return herbivoreMaxEnergy;
    }

    public double getCarnivoreMaxEnergy() {
        return carnivoreMaxEnergy;
    }

    public int getMaxPlants() {
        return (int) (gridSize * gridSize * plantCapacityRatio);
    }

    public int getMaxHistorySize() {
        return maxHistorySize;
    }

    public int getPlantSpawnInterval() {
        return plantSpawnInterval;
    }

    public int getPlantsPerSpawn() {
        return plantsPerSpawn;
    }

    public double getCarnivoreDeathRate() {
        return carnivoreDeathRate;
    }

    public double getCarnivoreInitialEnergy() {
        return carnivoreInitialEnergy;
    }

    public double getHerbivoreInitialEnergy() {
        return herbivoreInitialEnergy;
    }

    public double getPlantInitialEnergy() {
        return plantInitialEnergy;
    }

    public int getCarnivoreMaxAge() {
        return carnivoreMaxAge;
    }

    public double getHerbivoreReproductionEnergyThreshold() {
        return herbivoreReproductionEnergyThreshold;
    }

    public double getCarnivoreReproductionEnergyThreshold() {
        return carnivoreReproductionEnergyThreshold;
    }
}
