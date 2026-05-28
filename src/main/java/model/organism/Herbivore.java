package main.java.model.organism;

import main.java.model.grid.IGridRead;

public class Herbivore extends Animal {

    private double birthRate;
    private double deathRate;

    public Herbivore(int x, int y, double energy, IOrganismConfig config) {
        super(x, y, energy, config);
        this.viewRange = config.getHerbivoreViewRange();
        this.birthRate = config.getHerbivoreBirthRate();
        this.deathRate = config.getHerbivoreDeathRate();
        this.maxEnergy = config.getHerbivoreMaxEnergy();
    }

    @Override
    public void update()
    {
        if(!isAlive()) return;
        this.age++;
        this.energy -= this.energyDecayRate * this.maxEnergy;

        if (this.parent != null && this.parent.isAlive() && this.age < config.getOffspringFollowAge()) {
            move(this.grid, this.parent);
            return;
        }

        Organism targetFood = findNearestTarget(this.grid);

        if (targetFood != null)
        {
            if(this.x == targetFood.getX() && this.y == targetFood.getY())
            {
                eat(this.grid, targetFood);
            } else {
                move(this.grid, targetFood);
            }
        } else {
            move(this.grid);
        }
    }

    @Override
    protected Organism findNearestTarget(IGridRead grid)
    {
        if(grid == null) return null;
        Organism nearestPlant = null;
        double minDistance = Double.MAX_VALUE;

        for(Organism org : grid.getOrganisms())
        {
            if (org instanceof Plant && org.isAlive())
            {
                double distance = Math.sqrt(Math.pow(this.x - org.getX(), 2) + Math.pow(this.y - org.getY(), 2));
                if (distance <= this.viewRange && distance < minDistance)
                {
                    minDistance = distance;
                    nearestPlant = (Plant) org;
                }
            }
        }
        return nearestPlant;
    }

    @Override
    public void eat(IGridRead grid, Organism target) {
        if(target instanceof Plant)
        {
            super.eat(grid, target);
        }
    }

    @Override
    public Herbivore reproduce()
    {
        if (this.energy > this.reproductionEnergyThreshold * this.maxEnergy
                && Math.random() < this.birthRate)
        {
            this.energy -= this.maxEnergy * 0.3;
            Herbivore offspring = new Herbivore(this.x + 1, this.y, config.getHerbivoreInitialEnergy(), this.config);
            offspring.setParent(this);
            return offspring;
        }
        return null;
    }
}
