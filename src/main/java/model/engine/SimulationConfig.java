package main.java.model.engine;

import main.java.model.organism.IOrganismConfig;
public class SimulationConfig implements IOrganismConfig{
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
    private int plantMaxAge;

    private double carnivoreBirthRate;
    private double carnivoreDeathRate;
    private double carnivoreMaxEnergy;
    private int carnivoreViewRange;
    private double carnivoreInitialEnergy;
    private int carnivoreMaxAge;

    private double herbivoreBirthRate;
    private double herbivoreDeathRate;
    private double herbivoreMaxEnergy;
    private int herbivoreViewRange;
    private double herbivoreInitialEnergy;
    private int herbivoreMaxAge;

    private double reproductionEnergyThreshold;
    private double reproductionEnergyCost;
    private int movementSpeed;
    private int offspringFollowAge;
    
    private double plantCapacityRatio = 0.40;
    private int plantSpawnInterval = 5;
    private int plantsPerSpawn = 3;

    private ScenarioType scenario;

    public SimulationConfig(ScenarioType scenario) {
        this.scenario = scenario;
        applyScenarioDefaults(scenario);
    }

    // Scenario presets
    private void applyScenarioDefaults(ScenarioType scenario) {
        // Common grid size for all scenarios
        gridWidth  = 20;
        gridHeight = 20;
        maxHistorySize = 100;

        // Constants from spec (same across scenarios)
        movementSpeed               = 1;
        energyEfficiency            = 0.10;  // 10% Rule — spec-mandated
        energyDecayRate             = 0.05;  // 5% max-energy lost per tick
        reproductionEnergyThreshold = 0.70;  // 70% max-energy needed to breed
        reproductionEnergyCost      = 0.30;  // 30% cost to parent
        plantPhotosynthesisRate     = 1.0;
        plantMaxEnergy              = 50.0;
        herbivoreMaxEnergy          = 100.0;
        carnivoreMaxEnergy          = 150.0;
        carnivoreViewRange          = 5;
        herbivoreViewRange          = 3;
        plantInitialEnergy          = 20.0;
        carnivoreInitialEnergy      = 80.0;
        herbivoreInitialEnergy      = 50.0;
        plantMaxAge                 = 200;
        herbivoreMaxAge             = 100;
        carnivoreMaxAge             = 80;
        offspringFollowAge          = 5;

        switch (scenario) {
            case BALANCED:
                // Stable predator-prey cycle — populations fluctuate but
                // neither species goes extinct.
                herbivoreBirthRate  = 0.20;
                carnivoreBirthRate  = 0.10;
                herbivoreDeathRate  = 0.05;
                carnivoreDeathRate  = 0.03;
                initialPlants       = 50;
                initialHerbivores   = 20;
                initialCarnivores   = 5;
                break;

            case OVERPOPULATION:
                // High birth rates → one species grows excessively →
                // resource depletion demo.
                herbivoreBirthRate  = 0.40;
                carnivoreBirthRate  = 0.20;
                herbivoreDeathRate  = 0.02;
                carnivoreDeathRate  = 0.01;
                initialPlants       = 100;
                initialHerbivores   = 50;
                initialCarnivores   = 10;
                break;

            case EXTINCTION:
                // Very low birth + high death rates → one species
                // disappears, cascading collapse demo.
                herbivoreBirthRate  = 0.05;
                carnivoreBirthRate  = 0.02;
                herbivoreDeathRate  = 0.20;
                carnivoreDeathRate  = 0.15;
                initialPlants       = 20;
                initialHerbivores   = 10;
                initialCarnivores   = 3;
                break;
            case MOCK:
                gridHeight = 5;
                gridWidth = 5;
                initialPlants = 10;
                initialHerbivores = 5;
                initialCarnivores = 5;
                herbivoreBirthRate  = 0.20;
                carnivoreBirthRate  = 0.10;
                herbivoreDeathRate  = 0.05;
                carnivoreDeathRate  = 0.03;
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
    public double getHerbivoreDeathRate() {
        return herbivoreDeathRate;
    }

    @Override
    public double getCarnivoreDeathRate() {
        return carnivoreDeathRate;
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
    public double getReproductionEnergyThreshold() {
        return reproductionEnergyThreshold;
    }

    @Override
    public double getReproductionEnergyCost() {
        return reproductionEnergyCost;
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
        return (int)(gridWidth * gridHeight * plantCapacityRatio);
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

    public double getPlantCapacityRatio() {
        return plantCapacityRatio;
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
    public int getHerbivoreMaxAge() {
        return herbivoreMaxAge;
    }

    @Override
    public int getPlantMaxAge() {
        return plantMaxAge;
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
        if (eff < 0.05 || eff > 0.30) return false;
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