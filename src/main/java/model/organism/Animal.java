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
    public void update() {
        if (!isAlive()) return;

        this.age++;
        // this.energy -= this.energyDecayRate * this.maxEnergy;

        // Parent-following behavior
        if (this.parent != null && this.parent.isAlive() && this.age < config.getOffspringFollowAge()) {
            move(this.grid, this.parent);
            return;
        }

        Organism target = findNearestTarget(this.grid);

        if (target != null) {
            if (this.x == target.getX() && this.y == target.getY()) {
                eat(this.grid, target);
            } else {
                move(this.grid, target);
            }
        } else {
            move(this.grid);
        }
    }

    protected abstract Organism findNearestTarget(IGridRead grid);

    @Override
    public final void move(IGridRead grid)
    {
        if (grid == null) return;
        // Wandering
        int newX = this.x + (int)(Math.random() * 3) - 1;
        int newY = this.y + (int)(Math.random() * 3) - 1;
        
        if (grid.isValidPosition(newX, newY)) {
            this.x = newX;
            this.y = newY;
        }
        this.energy -= this.energyDecayRate * this.maxEnergy;
    }

    @Override
    public final void move(IGridRead grid, Organism target)
    {
        if (grid == null || target == null) return;
        // Seek target
        int nextX = this.x;
        int nextY = this.y;

        if (this.x < target.getX()) nextX += Math.min(speed, target.getX() - this.x);
        else if (this.x > target.getX()) nextX -= Math.min(speed, this.x - target.getX());

        if (this.y < target.getY()) nextY += Math.min(speed, target.getY() - this.y);
        else if (this.y > target.getY()) nextY -= Math.min(speed, this.y - target.getY());

        if (grid.isValidPosition(nextX, nextY)) {
            this.x = nextX;
            this.y = nextY;
        }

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