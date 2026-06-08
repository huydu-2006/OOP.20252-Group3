package main.java.model.organism;

public interface IOrganismConfig {
    double getEnergyEfficiency();
    double getEnergyDecayRate();
    int getMaxAnimals();

    double getPlantPhotosynthesisRate();
    double getPlantMaxEnergy();
    double getPlantInitialEnergy();

    double getHerbivoreBirthRate();
    double getHerbivoreMaxEnergy();
    int getHerbivoreViewRange();
    double getHerbivoreInitialEnergy();
    double getHerbivoreReproductionEnergyThreshold();

    double getCarnivoreBirthRate();
    double getCarnivoreDeathRate();
    double getCarnivoreMaxEnergy();
    int getCarnivoreViewRange();
    double getCarnivoreInitialEnergy();
    int getCarnivoreMaxAge();
    double getCarnivoreReproductionEnergyThreshold();

    int getMovementSpeed();
    
    int getOffspringFollowAge();
}
