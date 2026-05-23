package model.organism;

public class Plant extends Organism{
    private double photosynthesisRate;

    public Plant(int x, int y, double energy, IOrganismConfig config){
        super(x, y, energy, config);
        this.photosynthesisRate = config.getPlantPhotosynthesisRate();
        this.maxAge=config.getPlantMaxAge();
        this.maxEnergy = config.getPlantMaxEnergy();
    }

    public void setTimeSinceSpawn(int timeSinceSpawn) {
        this.timeSinceSpawn = timeSinceSpawn;
    }

    public int getTimeSinceSpawn() {
        return this.timeSinceSpawn;
    }

    public void photosynthesize(){
        this.setEnergy(Math.min(this.getEnergy()+photosynthesisRate, this.maxEnergy));
    }

    @Override
    public void update(){
        if(!isAlive())return;
        
        this.age++;
        
        if(this.age>=this.maxAge){
            this.die();
            return;
        
        }
        photosynthesize();
    }
}
