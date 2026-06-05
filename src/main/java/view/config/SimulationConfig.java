package main.java.view.config;

public class SimulationConfig {

    private int gridSize;

    private int plantCount;
    private int herbivoreCount;
    private int carnivoreCount;

    private double plantCapacityRatio;

    private double simulationSpeed;

    private double herbivoreBirthRate;

    private double carnivoreBirthRate;

    private double carnivoreDeathRate;

    private double energyEfficiency;

    private String scenarioType;

    public SimulationConfig() {

        // Default values
        gridSize = 40;

        plantCount = 50;
        herbivoreCount = 20;
        carnivoreCount = 10;

        simulationSpeed = 1.0;

        herbivoreBirthRate = 0.5;
        carnivoreBirthRate = 0.5;

        scenarioType = "Balanced";
    }

    public double getEnergyEfficiency() {
        return energyEfficiency;
    }

    public void setEnergyEfficiency(double energyEfficiency) {
        this.energyEfficiency = energyEfficiency;
    }

    // =========================
    // Grid Size
    // =========================

    public int getGridSize() {
        return gridSize;
    }

    public void setGridSize(int gridSize) {
        this.gridSize = gridSize;
    }

    // =========================
    // Population Counts
    // =========================

    public int getPlantCount() {
        return plantCount;
    }

    public void setPlantCount(int plantCount) {
        this.plantCount = plantCount;
    }

    public int getHerbivoreCount() {
        return herbivoreCount;
    }

    public double getPlantCapacityRatio() {
        return plantCapacityRatio;
    }

    public void setPlantCapacityRatio(double plantCapacityRatio) {
        this.plantCapacityRatio = plantCapacityRatio;
    }

    public void setHerbivoreCount(int herbivoreCount) {
        this.herbivoreCount = herbivoreCount;
    }

    public int getCarnivoreCount() {
        return carnivoreCount;
    }

    public void setCarnivoreCount(int carnivoreCount) {
        this.carnivoreCount = carnivoreCount;
    }

    // =========================
    // Simulation Speed
    // =========================

    public double getSimulationSpeed() {
        return simulationSpeed;
    }

    public void setSimulationSpeed(double simulationSpeed) {
        this.simulationSpeed = simulationSpeed;
    }

    // =========================
    // Birth Rate
    // =========================

    public double getHerbivoreBirthRate() {
        return herbivoreBirthRate;
    }

    public double getCarnivoreBirthRate() {
        return carnivoreBirthRate;
    }

    public void setHerbivoreBirthRate(double herbivoreBirthRate) {
        this.herbivoreBirthRate = herbivoreBirthRate;
    }

    public void setCarnivoreBirthRate(double carnivoreBirthRate) {
        this.carnivoreBirthRate = carnivoreBirthRate;
    }

    // =========================
    // Death rate
    // =========================

    public double getCarnivoreDeathRate() {
        return carnivoreDeathRate;
    }

    public void setCarnivoreDeathRate(double carnivoreDeathRate) {
        this.carnivoreDeathRate = carnivoreDeathRate;
    }
    // =========================
    // Scenario
    // =========================

    public String getScenarioType() {
        return scenarioType;
    }

    public void setScenarioType(String scenarioType) {
        this.scenarioType = scenarioType;
    }

    @Override
    public String toString() {

        return "SimulationConfig{" +
                "gridSize=" + gridSize +
                ", plantCount=" + plantCount +
                ", herbivoreCount=" + herbivoreCount +
                ", carnivoreCount=" + carnivoreCount +
                ", simulationSpeed=" + simulationSpeed +
                ", herbivoreBirthRate=" + herbivoreBirthRate +
                ", carnivoreBirthRate=" + carnivoreBirthRate +
                ", carnivoreDeathRate=" + carnivoreDeathRate +
                ", scenarioType='" + scenarioType + '\'' +
                '}';
    }
}