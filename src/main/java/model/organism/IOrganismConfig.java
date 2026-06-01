package main.java.model.organism;

public interface IOrganismConfig {
    double getEnergyEfficiency();
    double getEnergyDecayRate();

    double getPlantPhotosynthesisRate();
    double getPlantMaxEnergy();
    double getPlantInitialEnergy();

    double getHerbivoreBirthRate();
    double getHerbivoreDeathRate();
    double getHerbivoreMaxEnergy();
    int getHerbivoreViewRange();
    double getHerbivoreInitialEnergy();
    double getHerbivoreReproductionEnergyThreshold();
    double getHerbivoreEnergyEfficiency();

    double getCarnivoreBirthRate();
    double getCarnivoreDeathRate();
    double getCarnivoreMaxEnergy();
    int getCarnivoreViewRange();
    double getCarnivoreInitialEnergy();
    int getCarnivoreMaxAge();
    double getCarnivoreReproductionEnergyThreshold();
    double getCarnivoreEnergyEfficiency();

    int getMovementSpeed();
    
    int getOffspringFollowAge();
}
