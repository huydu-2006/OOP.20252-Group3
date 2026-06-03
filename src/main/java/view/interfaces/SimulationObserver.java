package main.java.view.interfaces;

public interface SimulationObserver {
    void onStatsUpdated(int plants, int herbivores, int carnivores, int tick);
    void onEnergyUpdated(double plantEnergy, double herbivoreEnergy, double carnivoreEnergy, int tick);
}