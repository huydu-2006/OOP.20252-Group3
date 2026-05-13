package model.organism;

public interface IOrganismConfig {
    public double getEnergyEfficiency();
    public double getEnergyDecayRate();

    public double getPlantPhotosynthesisRate();
    public double getPlantMaxEnergy();

    public double getHerbivoreBirthRate();
    public double getHerbivoreDeathRate();
    public double getHerbivoreMaxEnergy();
    public int getHerbivoreViewRange();

    public double getCarnivoreBirthRate();
    public double getCarnivoreDeathRate();
    public double getCarnivoreMaxEnergy();
    public int getCarnivoreViewRange();
    
    public double getReproductionEnergyThreshold();
    public int getMovementSpeed();
    
    
}
