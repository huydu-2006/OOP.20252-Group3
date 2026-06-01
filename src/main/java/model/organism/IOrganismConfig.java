package main.java.model.organism;

public interface IOrganismConfig {
    public double getEnergyEfficiency();
    public double getEnergyDecayRate();

    public double getPlantPhotosynthesisRate();
    public double getPlantMaxEnergy();
    public double getPlantInitialEnergy();
    public int getPlantMaxAge();

    public double getHerbivoreBirthRate();
    public double getHerbivoreDeathRate();
    public double getHerbivoreMaxEnergy();
    public int getHerbivoreViewRange();
    public double getHerbivoreInitialEnergy();
    public int getHerbivoreMaxAge();

    public double getCarnivoreBirthRate();
    public double getCarnivoreDeathRate();
    public double getCarnivoreMaxEnergy();
    public int getCarnivoreViewRange();
    public double getCarnivoreInitialEnergy();
    public int getCarnivoreMaxAge();

    public double getReproductionEnergyThreshold();
    public double getReproductionEnergyCost();
    public int getMovementSpeed();
    
    public int getOffspringFollowAge();
}
