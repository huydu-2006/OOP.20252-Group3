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
    public Carnivore reproduce() {
        if(this.energy > this.reproductionEnergyThreshold * this.maxEnergy && Math.random() < this.birthRate)
        {
            if (this.grid == null) return null;
            var emptyNeighbors = this.grid.getEmptyNeighbors(this.x, this.y);
            if (emptyNeighbors.isEmpty()) return null;

            var targetCell = emptyNeighbors.get((int) (Math.random() * emptyNeighbors.size()));
            
            this.energy -= this.maxEnergy * config.getReproductionEnergyCost();
            Carnivore offspring = new Carnivore(targetCell.getX(), targetCell.getY(), config.getCarnivoreInitialEnergy(), this.config);
            offspring.setParent(this);
            return offspring;
        }
        return null;
    }
}
