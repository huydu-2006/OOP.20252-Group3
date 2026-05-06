package model.organism;

import java.util.Random;

public class Plant extends Organism implements IReproducible{
    private double photosynthesisRate;
    private int growthInterval;
    private int timeSinceSpawn;

    public Plant(int x, int y, double energy, double photosynthesisRate, int growthInterval){
        super(x, y, energy);
        this.photosynthesisRate=photosynthesisRate;
        this.growthInterval=growthInterval;
        this.timeSinceSpawn=0;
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

    @Override
    public Organism reproduce(){
        if(this.timeSinceSpawn>=this.growthInterval && this.energy>10.0){
            this.timeSinceSpawn=0;
            this.setEnergy(this.getEnergy()-5.0);
            Random rand = new Random();
            int offsetX=rand.nextInt(3)-1;
            int offsetY=rand.nextInt(3)-1;
            
            int newX=this.x+offsetX;
            int newY=this.y+offsetY;
            return new Plant(newX, newY, 5, this.photosynthesisRate, this.growthInterval);
        }
        return null;
    }
}
