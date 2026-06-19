package main.java.model.organism;

import main.java.model.engine.SimulationConfig;

public class Plant extends Organism implements IEdible {
    private double photosynthesisRate;

    public Plant(int x, int y, double energy, SimulationConfig config){
        super(x, y, energy, config, OrganismType.PLANT);
        this.photosynthesisRate = config.getPlantPhotosynthesisRate();
        this.maxEnergy = config.getPlantMaxEnergy();
    }

    @Override
    public double getEnergyValue() {
        return this.energy;
    }

    @Override
    public void consumed() {
        this.die();
    }

    public void photosynthesize(){
        this.energy=(Math.min(this.getEnergy()+photosynthesisRate, this.maxEnergy));
    }

    @Override
    public void update(){
        if(!isAlive())return;
        this.age++;
        photosynthesize();
    }
}
