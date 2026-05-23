package model.organism;

public class Plant extends Organism{
    private double photosynthesisRate;
    private int timeSinceSpawn;

    public Plant(int x, int y, double energy, IOrganismConfig config){
        super(x, y, energy, config);
        this.photosynthesisRate = config.getPlantPhotosynthesisRate();
        this.timeSinceSpawn = 0;
        this.maxEnergy = config.getPlantMaxEnergy();
    }

    public void setTimeSinceSpawn(int timeSinceSpawn) {
        this.timeSinceSpawn = timeSinceSpawn;
    }

    public int getTimeSinceSpawn() {
        return this.timeSinceSpawn;
    }

    public void photosynthesize(){
        this.setEnergy(this.getEnergy()+photosynthesisRate);
    }

    @Override
    public void update(){
        this.age++;
        this.timeSinceSpawn++;
        photosynthesize();
    }
}
