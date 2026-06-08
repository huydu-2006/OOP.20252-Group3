package main.java.model.engine;

import main.java.model.organism.Carnivore;
import main.java.model.organism.IOrganismConfig;

public class SimulationConfig implements IOrganismConfig {
    private int gridSize;

    private int initialPlants;
    private int initialHerbivores;
    private int initialCarnivores;
    private int maxHistorySize;

    private double energyEfficiency;
    private double energyDecayRate;

    private double plantPhotosynthesisRate;
    private double plantInitialEnergy;
    private double plantMaxEnergy;

    private double carnivoreBirthRate;
    private double carnivoreDeathRate;
    private double carnivoreMaxEnergy;
    private int carnivoreViewRange;
    private double carnivoreInitialEnergy;
    private int carnivoreMaxAge;
    private double carnivoreReproductionEnergyThreshold;

    private double herbivoreBirthRate;
    private double herbivoreMaxEnergy;
    private int herbivoreViewRange;
    private double herbivoreInitialEnergy;
    private double herbivoreReproductionEnergyThreshold;

    private int movementSpeed;
    private int offspringFollowAge;

    private double plantCapacityRatio;
    private int plantSpawnInterval;
    private int plantsPerSpawn;
    private ScenarioType scenario;

    private boolean lock = false;

    public SimulationConfig(ScenarioType scenario) throws IllegalArgumentException {
        if (scenario == null) throw new IllegalArgumentException("Scenario cannot be null.");
        this.scenario = scenario;
        applyScenarioDefaults(scenario);
    }

    private void applyScenarioDefaults(ScenarioType scenario) {
        gridSize = 40;
        maxHistorySize = 1000;
        energyEfficiency = 0.1;

        movementSpeed = 1;
        plantSpawnInterval = 5;
        energyDecayRate = 0.003;

        plantPhotosynthesisRate = 5.0;
        plantCapacityRatio = 0.25;
        plantMaxEnergy = 50.0;
        herbivoreMaxEnergy = 100;
        carnivoreMaxEnergy = 100;

        herbivoreViewRange = 3;
        carnivoreViewRange = 5;

        carnivoreMaxAge = 400;
        offspringFollowAge = 5;

        herbivoreReproductionEnergyThreshold = 0.65;
        carnivoreReproductionEnergyThreshold = 0.70;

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
            case USER_CHOICE:
                break;
        }
        plantsPerSpawn = (int) (0.025 * getMaxPlants());
    }

    // Getters
    public int getGridSize() {
        return gridSize;
    }

    @Override
    public double getHerbivoreBirthRate() {
        return herbivoreBirthRate;
    }

    @Override
    public double getCarnivoreBirthRate() {
        return carnivoreBirthRate;
    }

    @Override
    public double getEnergyEfficiency() {
        return energyEfficiency;
    }

    @Override
    public double getEnergyDecayRate() {
        return energyDecayRate;
    }

    @Override
    public int getMovementSpeed() {
        return movementSpeed;
    }

    @Override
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

    @Override
    public double getPlantPhotosynthesisRate() {
        return plantPhotosynthesisRate;
    }

    @Override
    public int getCarnivoreViewRange() {
        return carnivoreViewRange;
    }

    @Override
    public int getHerbivoreViewRange() {
        return herbivoreViewRange;
    }

    @Override
    public double getPlantMaxEnergy() {
        return plantMaxEnergy;
    }

    @Override
    public double getHerbivoreMaxEnergy() {
        return herbivoreMaxEnergy;
    }

    @Override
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

    @Override
    public double getCarnivoreInitialEnergy() {
        return carnivoreInitialEnergy;
    }

    @Override
    public double getHerbivoreInitialEnergy() {
        return herbivoreInitialEnergy;
    }

    @Override
    public double getPlantInitialEnergy() {
        return plantInitialEnergy;
    }

    @Override
    public int getCarnivoreMaxAge() {
        return carnivoreMaxAge;
    }

    @Override
    public double getHerbivoreReproductionEnergyThreshold() {
        return herbivoreReproductionEnergyThreshold;
    }

    @Override
    public double getCarnivoreReproductionEnergyThreshold() {
        return carnivoreReproductionEnergyThreshold;
    }

    @Override
    public int getMaxAnimals() {
        return (int)(getGridSize() * getGridSize() * (1 - plantCapacityRatio));
    }
    // Runtime-adjustable setters
    // Each validates its range and returns false so the UI can react.

    public boolean setHerbivoreBirthRate(double rate) {
        if (rate <= 0 || rate >= 1) {
            System.err.println("Invalid herbivore birth rate, must be between (0,1)");
            return false;
        }
        this.herbivoreBirthRate = rate;
        return true;
    }

    public boolean setCarnivoreBirthRate(double rate) {
        if (rate <= 0 || rate >= 1) {
            System.err.println("Invalid carnivore birth rate, must be between (0,1)");
            return false;
        }
        this.carnivoreBirthRate = rate;
        return true;
    }

    public boolean setCarnivoreDeathRate(double rate) {
        if (rate <= 0 || rate >= 1) {
            System.err.println("Invalid carnivore death rate, must be between (0,1)");
            return false;
        }
        this.carnivoreDeathRate = rate;
        return true;
    }

    public boolean setPlantCapacityRatio(double ratio) {
        if (ratio <= 0 || ratio > 0.5) {
            System.err.println("Invalid plant capacity ratio, must be between (0,0.5)");
            return false;
        }
        this.plantCapacityRatio = ratio;
        plantsPerSpawn = (int) (0.025 * getMaxPlants());
        return true;
    }

    public boolean setGridSize(int gridSize) {
        if (lock) {
            System.err.println("Cannot set grid size when locked");
            return false;
        }

        if (gridSize < 5 || gridSize > 100) {
            System.err.println("Invalid grid size, must be between 5 and 100");
            return false;
        }
        this.gridSize = gridSize;
        return true;
    }

    public boolean setInitialPlants(int initialPlants) {
        if (initialPlants < 0 ) {
            System.err.println("Invalid initial plants, plants must be >= 0");
            return false;
        }
        this.initialPlants = initialPlants;
        return true;
    }

    public boolean setInitialHerbivores(int initialHerbivores) {
        if (initialHerbivores < 0 ) {
            System.err.println("Invalid initial herbivores, herbivores must be >= 0");
            return false;
        }
        this.initialHerbivores = initialHerbivores;
        return true;
    }

    public boolean setInitialCarnivores(int initialCarnivores) {
        if (initialCarnivores < 0 ) {
            System.err.println("Invalid initial carnivores, carnivores must be >= 0");
            return false;
        }
        this.initialCarnivores = initialCarnivores;
        return true;
    }

    public boolean setEnergyEfficiency(double energyEfficiency) {
        if (energyEfficiency <= 0 || energyEfficiency >= 1) {
            System.err.println("Invalid energy efficiency, must be between (0,1)");
            return false;
        }
        this.energyEfficiency = energyEfficiency;
        return true;
    }

    public void lockCriticalState() {
        lock = true;
    }
}
