package main.java.model.engine;

import main.java.model.organism.Carnivore;
import main.java.model.organism.IOrganismConfig;

public class SimulationConfig implements IOrganismConfig {
    private int gridWidth;
    private int gridHeight;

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
    private double carnivoreEnergyEfficiency;
    private double carnivoreMaxEnergy;
    private int carnivoreViewRange;
    private double carnivoreInitialEnergy;
    private int carnivoreMaxAge;
    private double carnivoreReproductionEnergyThreshold;

    private double herbivoreBirthRate;
    private double herbivoreDeathRate;
    private double herbivoreEnergyEfficiency;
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

    public SimulationConfig(ScenarioType scenario) {
        this.scenario = scenario;
        applyScenarioDefaults(scenario);
    }

    private void applyScenarioDefaults(ScenarioType scenario) {
        gridWidth = 40;
        gridHeight = 40;
        maxHistorySize = 100;
        energyEfficiency = 0.1;

        movementSpeed = 1;
        plantCapacityRatio = 0.10;
        plantSpawnInterval = 5;
        herbivoreEnergyEfficiency = 0.08;
        carnivoreEnergyEfficiency = 0.12;
        energyDecayRate = 0.05;

        plantPhotosynthesisRate = 5.0;
        plantCapacityRatio = 0.40;
        plantsPerSpawn = (int) (0.1 * getMaxPlants());
        plantMaxEnergy = 50.0;
        herbivoreMaxEnergy = 100.0;
        carnivoreMaxEnergy = 150.0;

        carnivoreViewRange = 5;
        herbivoreViewRange = 3;

        plantInitialEnergy = 20.0;
        herbivoreInitialEnergy = 50.0;
        carnivoreInitialEnergy = 80.0;

        carnivoreMaxAge = 500;
        offspringFollowAge = 5;

        herbivoreReproductionEnergyThreshold = 0.5;
        carnivoreReproductionEnergyThreshold = 0.6;
        switch (scenario) {
            case BALANCED:
                herbivoreBirthRate = 0.50;
                carnivoreBirthRate = 0.50;
                herbivoreDeathRate = 0.05;
                carnivoreDeathRate = 0.03;
                initialPlants = 50;
                initialHerbivores = 20;
                initialCarnivores = 5;
                break;

            case OVERPOPULATION:
                herbivoreBirthRate = 0.70;
                carnivoreBirthRate = 0.60;
                herbivoreDeathRate = 0.02;
                carnivoreDeathRate = 0.01;
                initialPlants = 100;
                initialHerbivores = 50;
                initialCarnivores = 10;
                break;

            case EXTINCTION:
                herbivoreBirthRate = 0.35;
                carnivoreBirthRate = 0.20;
                herbivoreDeathRate = 0.20;
                carnivoreDeathRate = 0.15;
                initialPlants = 20;
                initialHerbivores = 10;
                initialCarnivores = 3;
                break;
            case USER_CHOICE:

                break;
        }
    }

    // Getters
    public int getGridWidth() {
        return gridWidth;
    }

    public int getGridHeight() {
        return gridHeight;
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
        return (int) (gridWidth * gridHeight * plantCapacityRatio);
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

    public double getHerbivoreDeathRate() {
        return herbivoreDeathRate;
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
    public double getHerbivoreEnergyEfficiency() {
        return herbivoreEnergyEfficiency;
    }

    @Override
    public double getCarnivoreEnergyEfficiency() {
        return carnivoreEnergyEfficiency;
    }
    // Runtime-adjustable setters
    // Each validates its range and returns false so the UI can react.
    public boolean setMovementSpeed(int speed) {
        if (speed < 1 || speed > 5) return false;
        this.movementSpeed = speed;
        return true;
    }

    public boolean setHerbivoreBirthRate(double rate) {
        if (rate < 0.01 || rate > 1.0) return false;
        this.herbivoreBirthRate = rate;
        return true;
    }

    public boolean setCarnivoreBirthRate(double rate) {
        if (rate < 0.01 || rate > 1.0) return false;
        this.carnivoreBirthRate = rate;
        return true;
    }

    public boolean setHerbivoreDeathRate(double rate) {
        if (rate < 0.0 || rate > 1.0) return false;
        this.herbivoreDeathRate = rate;
        return true;
    }

    public boolean setCarnivoreDeathRate(double rate) {
        if (rate < 0.0 || rate > 1.0) return false;
        this.carnivoreDeathRate = rate;
        return true;
    }

    public boolean setEnergyEfficiency(double eff) {
        if (eff <= 0.10 || eff >= 0.80) return false;
        this.energyEfficiency = eff;
        return true;
    }

    public boolean setPlantCapacityRatio(double ratio) {
        if (ratio < 0.05 || ratio > 0.80) return false;
        this.plantCapacityRatio = ratio;
        return true;
    }

    public boolean setPlantSpawnInterval(int interval) {
        if (interval < 1 || interval > 100) return false;
        this.plantSpawnInterval = interval;
        return true;
    }

    public boolean setPlantsPerSpawn(int count) {
        if (count < 1 || count > 50) return false;
        if (count < 0.1 * getMaxPlants() || count > 0.5 * getMaxPlants()) return false;
        this.plantsPerSpawn = count;
        return true;
    }

    public boolean setMaxPlants(int max) {
        // backward-compat: derive ratio from explicit max
        int totalCells = gridWidth * gridHeight;
        if (max < 0 || max > totalCells) return false;
        this.plantCapacityRatio = (double) max / totalCells;
        return true;
    }
}