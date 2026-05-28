package main.java.model.organism;

import main.java.model.grid.IGridRead;

public abstract class Animal extends Organism implements IMovable, IEater, IReproducible, ISetGrid {

    protected IGridRead grid;
    protected int speed;
    protected int viewRange;
    protected double reproductionEnergyThreshold;
    protected double energyEfficiency;
    protected double energyDecayRate;
    protected Animal parent;

    public Animal(int x, int y, double energy, IOrganismConfig config)
    {
        super(x, y, energy, config);
        this.speed = config.getMovementSpeed();
        this.energyEfficiency = config.getEnergyEfficiency();
        this.energyDecayRate = config.getEnergyDecayRate();
        this.reproductionEnergyThreshold = config.getReproductionEnergyThreshold();
    }

    public void setParent(Animal parent) {
        this.parent = parent;
    }

    @Override
    public void setGrid(IGridRead grid) {
        this.grid = grid;
    }

    @Override
    public abstract void update();

    protected abstract Organism findNearestTarget(IGridRead grid);

    @Override
    public final void move(IGridRead grid)
    {
        // Wandering
        this.x += (int)(Math.random() * 3) - 1;
        this.y += (int)(Math.random() * 3) - 1;
        this.energy -= this.energyDecayRate * this.maxEnergy;
    }

    @Override
    public final void move(IGridRead grid, Organism target)
    {
        // Seek target
        if(this.x < target.getX()) this.x += Math.min(speed, target.getX() - this.x);
        else if (this.x > target.getX()) this.x -= Math.min(speed, this.x - target.getX());

        if(this.y < target.getY()) this.y += Math.min(speed, target.getY() - this.y);
        else if (this.y > target.getY()) this.y -= Math.min(speed, this.y - target.getY());

        this.energy -= this.energyDecayRate * this.maxEnergy;
    }

    @Override
    public void eat(IGridRead grid, Organism target)
    {
        double energyGained = target.getEnergy() * this.energyEfficiency;
        this.setEnergy(this.getEnergy() + energyGained);
        target.die();
    }
}