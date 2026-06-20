package main.java.model.organism;

import main.java.model.engine.SimulationConfig;
import main.java.model.grid.IGridRead;
import main.java.model.engine.SimulationRandom;

import static java.lang.Math.abs;

public abstract class Animal extends Organism implements IMovable, IEater, IReproducible, ISetGrid, IDependent, ISensor, IEdible {

    protected IGridRead grid;
    protected int speed;
    protected int viewRange;
    protected double reproductionEnergyThreshold;
    protected double energyEfficiency;
    protected double energyDecayRate;
    protected Animal parent;
    protected double birthRate;


    public Animal(int x, int y, double energy, SimulationConfig config)
    {
        super(x, y, energy, config);
        this.speed = config.getMovementSpeed();
        this.energyDecayRate = config.getEnergyDecayRate();
    }

    @Override
    public int getViewRange() {
        return this.viewRange;
    }

    @Override
    public double getEnergyValue() {
        return this.energy;
    }

    @Override
    public void consumed() {
        this.die();
    }

    @Override
    public void setParent(Animal parent) {
        this.parent = parent;
    }

    @Override
    public boolean shouldFollowParent() {
        return this.parent != null && this.parent.isAlive() && this.age < config.getOffspringFollowAge();
    }

    @Override
    public void followParent(IGridRead grid) {
        if (shouldFollowParent()) {
            move(this.parent);
        }
    }

    @Override
    public void setGrid(IGridRead grid) {
        this.grid = grid;
    }

    @Override
    public void update() {
        if (!isAlive()) return;
        this.age++;

        // Parent-following behavior
        if (shouldFollowParent()) {
            followParent(this.grid);
            return;
        }

        Organism target = findNearestTarget();

        if (target != null) {
            if (abs(this.x - target.getX()) <= 1 && abs(this.y - target.getY()) <= 1) {
                eat(target);
                // Set the new position of predator since in the SimulationEngine,
                // each update() call, engine will check the validation of this action.
                // If not (most is valid, unless for child chasing their parent),
                // engine will set it back to the old position.
                // If valid, engine will clear cell of predator and prey, then place
                // predator in to prey's cell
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
        if (grid != null) {
            // Wandering
            int newX = this.x + SimulationRandom.nextInt(3) - 1;
            int newY = this.y + SimulationRandom.nextInt(3) - 1;

            if (grid.isValidPosition(newX, newY)) {
                this.x = newX;
                this.y = newY;
            }
        }
        consumeMovementEnergy();
    }

    @Override
    public final void move(Organism target)
    {
        if (target == null) {
            move();
            return;
        }
        if (grid == null) {
            consumeMovementEnergy();
            return;
        }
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

        consumeMovementEnergy();
    }

    @Override
    public void eat(Organism target)
    {
        if (target instanceof IEdible) {
            IEdible food = (IEdible) target;
            double energyGained = food.getEnergyValue() * this.energyEfficiency;
            this.setEnergy(this.getEnergy() + energyGained);
            food.consumed();
        }
    }

    private void consumeMovementEnergy() {
        this.energy -= this.energyDecayRate * this.maxEnergy;
        if (this.energy <= 0) {
            die();
        }
    }

    @Override
    public Animal reproduce() {
        if (this.energy > this.reproductionEnergyThreshold * this.maxEnergy
                && SimulationRandom.nextDouble() < this.birthRate) {
            
            if (this.grid == null) return null;
            var emptyNeighbors = this.grid.getEmptyNeighbors(this.x, this.y);
            if (emptyNeighbors.isEmpty()) return null;

            var targetCell = emptyNeighbors.get(SimulationRandom.nextInt(emptyNeighbors.size()));
            
            this.energy -= this.maxEnergy * 0.3; 
            
            Animal offspring = createOffspring(targetCell.getX(), targetCell.getY());
            
            if (offspring != null) {
                offspring.setParent(this);
            }
            
            return offspring;
        }
        return null;
    }

    protected abstract Animal createOffspring(int x, int y);
}
