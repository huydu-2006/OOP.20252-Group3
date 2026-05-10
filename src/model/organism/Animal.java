package model.organism;

import model.grid.Grid;

public abstract class Animal extends Organism implements IMovable, IEater, IReproducible {
    
    protected int speed;
    protected int viewRange;
    protected double energyThreshold;

    public Animal(int x, int y, double energy, int speed, int viewRange, double energyThreshold) 
    {
        super(x, y, energy); 
        this.speed = speed;
        this.viewRange = viewRange;
        this.energyThreshold = energyThreshold;
    }
    @Override
    public abstract void update();

    protected abstract Organism findNearestTarget(Grid grid);

    @Override
    public final void move(Grid grid) 
    {
        // Wandering
        this.x += (int)(Math.random() * 3) - 1; 
        this.y += (int)(Math.random() * 3) - 1;
        this.energy -= 1.0; 
    }

    @Override
    public final void move(Grid grid, Organism target) 
    {
        // Seek target
        if(this.x < target.getX()) this.x += Math.min(speed, target.getX() - this.x);
        else if (this.x > target.getX()) this.x -= Math.min(speed, this.x - target.getX());

        if(this.y < target.getY()) this.y += Math.min(speed, target.getY() - this.y);
        else if (this.y > target.getY()) this.y -= Math.min(speed, this.y - target.getY());

        this.energy -= 1.0; 
    }

    @Override
    public void eat(Grid grid, Organism target) 
    {
        double energyGained = target.getEnergy() * 0.10;
        this.setEnergy(this.getEnergy() + energyGained);
        target.die(); 
    }
}