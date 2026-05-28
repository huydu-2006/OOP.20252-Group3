package main.java.model.organism;

import main.java.model.grid.IGridRead;

public class Carnivore extends Animal {

    private double birthRate;
    private double deathRate;

    public Carnivore(int x, int y, double energy, IOrganismConfig config) {
        super(x, y, energy, config);
        this.viewRange = config.getCarnivoreViewRange();
        this.birthRate = config.getCarnivoreBirthRate();
        this.deathRate = config.getCarnivoreDeathRate();
        this.maxEnergy = config.getCarnivoreMaxEnergy();
    }

    @Override
    public void update() {
        if(!isAlive()) return;

        this.age++;
        this.energy -= this.energyDecayRate * this.maxEnergy;

        if (this.parent != null && this.parent.isAlive() && this.age < config.getOffspringFollowAge()) {
            move(this.grid, this.parent);
            return;
        }

        Organism targetPrey = findNearestTarget(this.grid);

        if(targetPrey != null) {
            if(this.x == targetPrey.getX() && this.y == targetPrey.getY()) {
                eat(this.grid, targetPrey);
            } else {
                move(this.grid, targetPrey);
            }
        } else {
            move(this.grid);
        }
    }

    @Override
    protected Organism findNearestTarget(IGridRead grid) {
        if(grid == null) return null;

        Organism nearestPrey = null;
        double minDistance = Double.MAX_VALUE;

        for(Organism org : grid.getOrganisms()) {
            if(org instanceof Herbivore && org.isAlive()) {
                double dx = this.x - org.getX();
                double dy = this.y - org.getY();
                double distance = Math.sqrt((dx * dx) + (dy * dy));

                if(distance <= this.viewRange && distance < minDistance) {
                    minDistance = distance;
                    nearestPrey = (Herbivore) org;
                }
            }
        }
        return nearestPrey;
    }

    @Override
    public void eat(IGridRead grid, Organism target) {
        if(target instanceof Herbivore) {
            super.eat(grid, target);
        }
    }

    @Override
    public Organism reproduce() {
        if (this.energy > this.reproductionEnergyThreshold * this.maxEnergy
                && Math.random() < this.birthRate)
        {
            this.energy -= this.maxEnergy * 0.3;
            Carnivore offspring = new Carnivore(this.x + 1, this.y, config.getCarnivoreInitialEnergy(), this.config);
            offspring.setParent(this);
            return offspring;
        }
        return null;
    }
}
