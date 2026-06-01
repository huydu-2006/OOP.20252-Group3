package main.java.view.config;

public class SimulationConfig {

    private int gridSize;

    private int plantCount;
    private int herbivoreCount;
    private int carnivoreCount;

    private double simulationSpeed;

    private double birthRate;
    private double deathRate;

    private String scenarioType;

    public SimulationConfig() {

        // Default values
        gridSize = 40;

        plantCount = 50;
        herbivoreCount = 20;
        carnivoreCount = 10;

        simulationSpeed = 1.0;

        birthRate = 1.0;
        deathRate = 1.0;

        scenarioType = "Balanced";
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
    // Birth / Death Rates
    // =========================

    public double getBirthRate() {
        return birthRate;
    }

    public void setBirthRate(double birthRate) {
        this.birthRate = birthRate;
    }

    public double getDeathRate() {
        return deathRate;
    }

    public void setDeathRate(double deathRate) {
        this.deathRate = deathRate;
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
                ", birthRate=" + birthRate +
                ", deathRate=" + deathRate +
                ", scenarioType='" + scenarioType + '\'' +
                '}';
    }
}