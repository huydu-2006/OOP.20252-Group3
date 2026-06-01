package main.java.model.organism;

public class Plant extends Organism{
    private double photosynthesisRate;

    public Plant(int x, int y, double energy, IOrganismConfig config){
        super(x, y, energy, config);
        this.photosynthesisRate = config.getPlantPhotosynthesisRate();
        this.maxEnergy = config.getPlantMaxEnergy();
    }

    public void photosynthesize(){
        this.setEnergy(Math.min(this.getEnergy()+photosynthesisRate, this.maxEnergy));
    }

    @Override
    public void update(){
        if(!isAlive())return;
        this.age++;
        photosynthesize();
    }
}
