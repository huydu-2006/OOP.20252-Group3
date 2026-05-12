package model.engine;

public class SimulationConfig {

    private int gridWidth;
    private int gridHeight;
    private double plantBirthRate;
    private double herbivoreBirthRate;
    private double canivoreBirthRate;
    private double energyEfficiency;
    private int movementSpeed;
    private int initialPlants;
    private int initialHerbivores;
    private int initialCanivores;
    private ScenarioType scenario;

    public SimulationConfig(ScenarioType scenario) {
        this.scenario = scenario;
        applyScenarioDefaults(scenario);
    }

    private void applyScenarioDefaults(ScenarioType scenario) {
        switch (scenario) {
            case BALANCED:
                gridWidth = 20;
                gridHeight = 20;
                plantBirthRate = 0.3;
                herbivoreBirthRate = 0.2;
                canivoreBirthRate = 0.1;
                energyEfficiency = 0.10;
                movementSpeed = 1;
                initialPlants = 50;
                initialHerbivores = 20;
                initialCanivores = 5;
                break;
            case OVERPOPULATION:
                gridWidth = 20;
                gridHeight = 20;
                plantBirthRate = 0.5;
                herbivoreBirthRate = 0.4;
                canivoreBirthRate = 0.2;
                energyEfficiency = 0.10;
                movementSpeed = 1;
                initialPlants = 100;
                initialHerbivores = 50;
                initialCanivores = 10;
                break;
            case EXTINCTION:
                gridWidth = 20;
                gridHeight = 20;
                plantBirthRate = 0.1;
                herbivoreBirthRate = 0.05;
                canivoreBirthRate = 0.02;
                energyEfficiency = 0.10;
                movementSpeed = 1;
                initialPlants = 20;
                initialHerbivores = 10;
                initialCanivores = 3;
                break;
        }
    }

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

    public double getCanivoreBirthRate() {
        return canivoreBirthRate;
    }

    public double getEnergyEfficiency() {
        return energyEfficiency;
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

    public int getInitialCanivores() {
        return initialCanivores;
    }

    public ScenarioType getScenario() {
        return scenario;
    }

    public boolean setMovementSpeed(int speed) {
        if (speed < 0) {
            return false;
        }
        this.movementSpeed = speed;
        return true;
    }
}
