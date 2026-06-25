package main.java.model.organism;

import main.java.model.config.PlantParams;

public class Plant extends Organism implements IEdible {
    private double photosynthesisRate;

    public Plant(int x, int y, double energy, PlantParams plantParams) {
        super(x, y, energy, OrganismType.PLANT);
        this.photosynthesisRate = plantParams.photosynthesisRate();
        this.maxEnergy = plantParams.maxEnergy();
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
