package main.java.model.organism;

import main.java.model.engine.SimulationConfig;
import main.java.model.engine.SimulationRandom;

public class Herbivore extends Animal {

    public Herbivore(int x, int y, double energy, SimulationConfig config) {
        super(x, y, energy, config);
        this.viewRange = config.getHerbivoreViewRange();
        this.maxEnergy = config.getHerbivoreMaxEnergy();
        this.reproductionEnergyThreshold = config.getHerbivoreReproductionEnergyThreshold();
        this.energyEfficiency = config.getEnergyEfficiency();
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
    protected Animal createOffspring(int x, int y) {
        return new Herbivore(x, y, config.getHerbivoreInitialEnergy(), this.config);
    }
}
