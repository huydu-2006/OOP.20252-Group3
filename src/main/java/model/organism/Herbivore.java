package main.java.model.organism;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.HerbivoreParams;
import main.java.model.engine.SimulationRandom;
import main.java.model.grid.IGridRead;

public class Herbivore extends Animal {

    private final HerbivoreParams herbivoreParams;

    public Herbivore(int x, int y, double energy,
                     IGridRead grid, HerbivoreParams herbivoreParams,
                     BaseAnimalParams animalParams) {
        super(x, y, energy, animalParams, grid, OrganismType.HERBIVORE);
        this.herbivoreParams = herbivoreParams;
        this.viewRange = herbivoreParams.viewRange();
        this.maxEnergy = herbivoreParams.maxEnergy();
        this.reproductionEnergyThreshold = herbivoreParams.reproductionEnergyThreshold();
        this.birthRate = config.getHerbivoreBirthRate();
    }

    @Override
    protected Organism findNearestTarget()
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
    public void eat(Organism target) {
        if(target instanceof Plant)
        {
            super.eat(target);
        }
    }

    @Override
    public Herbivore reproduce()
    {
        if (this.energy > this.reproductionEnergyThreshold * this.maxEnergy
                && SimulationRandom.nextDouble() < this.config.getHerbivoreBirthRate())
        {
            if (this.grid == null) return null;
            var emptyNeighbors = this.grid.getEmptyNeighbors(this.x, this.y);
            if (emptyNeighbors.isEmpty()) return null;

            var targetCell = emptyNeighbors.get(SimulationRandom.nextInt(emptyNeighbors.size()));

            this.energy -= this.maxEnergy * 0.3;
            Herbivore offspring = new Herbivore(targetCell.getX(), targetCell.getY(), config.getHerbivoreInitialEnergy(), this.config);
            offspring.setParent(this);
            return offspring;
        }
        return null;
    }
}
