package model.engine;

public class SimulationConfig {
    private int gridWidth;
    private int gridHeight;

    private double plantBirthRate;
    private double herbivoreBirthRate;
    private double carnivoreBirthRate;

    private double herbivoreDeathRate;
    private double carnivoreDeathRate;

    private double energyEfficiency;

    private double energyDecayRate;

    private double reproductionEnergyThreshold;

    private int movementSpeed;

    private int initialPlants;
    private int initialHerbivores;
    private int initialCarnivores;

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

        // Constants from spec (same across scenarios)
        energyEfficiency            = 0.10;  // 10% Rule — spec-mandated
        energyDecayRate             = 0.05;  // 5% max-energy lost per tick
        reproductionEnergyThreshold = 0.70;  // 70% max-energy needed to breed

        switch (scenario) {
            case BALANCED:
                // Stable predator-prey cycle — populations fluctuate but
                // neither species goes extinct.
                plantBirthRate      = 0.30;
                herbivoreBirthRate  = 0.20;
                carnivoreBirthRate  = 0.10;
                herbivoreDeathRate  = 0.05;
                carnivoreDeathRate  = 0.03;
                movementSpeed       = 1;
                initialPlants       = 50;
                initialHerbivores   = 20;
                initialCarnivores   = 5;
                break;

            case OVERPOPULATION:
                // High birth rates → one species grows excessively →
                // resource depletion demo.
                plantBirthRate      = 0.50;
                herbivoreBirthRate  = 0.40;
                carnivoreBirthRate  = 0.20;
                herbivoreDeathRate  = 0.02;
                carnivoreDeathRate  = 0.01;
                movementSpeed       = 1;
                initialPlants       = 100;
                initialHerbivores   = 50;
                initialCarnivores   = 10;
                break;

            case EXTINCTION:
                // Very low birth + high death rates → one species
                // disappears, cascading collapse demo.
                plantBirthRate      = 0.10;
                herbivoreBirthRate  = 0.05;
                carnivoreBirthRate  = 0.02;
                herbivoreDeathRate  = 0.20;
                carnivoreDeathRate  = 0.15;
                movementSpeed       = 1;
                initialPlants       = 20;
                initialHerbivores   = 10;
                initialCarnivores   = 3;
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

    public double getPlantBirthRate() {
        return plantBirthRate;
    }

    public double getHerbivoreBirthRate() {
        return herbivoreBirthRate;
    }

    public double getCarnivoreBirthRate() {
        return carnivoreBirthRate;
    }

    public double getHerbivoreDeathRate() {
        return herbivoreDeathRate;
    }

    public double getCarnivoreDeathRate() {
        return carnivoreDeathRate;
    }

    public double getEnergyEfficiency() {
        return energyEfficiency;
    }

    public double getEnergyDecayRate() {
        return energyDecayRate;
    }

    public double getReproductionEnergyThreshold() {
        return reproductionEnergyThreshold;
    }

    public int getMovementSpeed() {
        return movementSpeed;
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

    // Runtime-adjustable setters (called by RuntimeSettingsPanel sliders)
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
}