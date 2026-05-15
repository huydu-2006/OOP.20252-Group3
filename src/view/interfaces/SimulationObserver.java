package view.interfaces;

public interface SimulationObserver {
    void onStatsUpdated(int plants, int herbivores, int carnivores, int tick);
}