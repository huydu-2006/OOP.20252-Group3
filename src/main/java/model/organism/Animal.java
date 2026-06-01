package main.java.model.organism;

import main.java.model.grid.IGridRead;

import static java.lang.Math.abs;

public abstract class Animal extends Organism implements IMovable, IEater, IReproducible, ISetGrid {

    protected IGridRead grid;
    protected int speed;
    protected int viewRange;
    protected double reproductionEnergyThreshold;
    protected double energyEfficiency;
    protected double energyDecayRate;
    protected Animal parent;
    protected int maxAge;
    protected double deathRate;

    public Animal(int x, int y, double energy, IOrganismConfig config)
    {
        super(x, y, energy, config);
        this.speed = config.getMovementSpeed();
        this.energyDecayRate = config.getEnergyDecayRate();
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
        if (this instanceof Carnivore && this.age >= this.maxAge) {
            if (Math.random() < this.deathRate) {
                die();
                return ;
            }
        }
        this.age++;

        // Parent-following behavior
        if (this.parent != null && this.parent.isAlive() && this.age < config.getOffspringFollowAge()) {
            move(this.parent);
            return;
        }

        Organism target = findNearestTarget();

        if (target != null) {
            if (abs(this.x - target.getX()) <= 1 && abs(this.y - target.getY()) <= 1) {
                eat(target);
                setPosition(target.getX(), target.getY());
            } else {
                move(target);
            }
        } else {
            move();
        }
    }

    protected abstract Organism findNearestTarget();

    @Override
    public final void move()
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
    public final void move(Organism target)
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
    public void eat(Organism target)
    {
        double energyGained = target.getEnergy() * this.energyEfficiency;
        this.setEnergy(this.getEnergy() + energyGained);
        target.die();
    }
}