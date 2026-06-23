package main.java.model.organism;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.engine.SimulationRandom;
import main.java.model.grid.IGridRead;

public class Carnivore extends Animal {

    private final CarnivoreParams carnivoreParams;
    private int maxAge;

    public Carnivore(int x, int y, double energy, SimulationConfig config) {
        super(x, y, energy, config);
        this.viewRange = config.getCarnivoreViewRange();
        this.maxEnergy = config.getCarnivoreMaxEnergy();
        this.maxAge = config.getCarnivoreMaxAge();
        this.reproductionEnergyThreshold  = config.getCarnivoreReproductionEnergyThreshold();
        this.energyEfficiency = config.getEnergyEfficiency();
    }

    @Override
    public void update() {
        if (this.age >= maxAge && SimulationRandom.nextDouble() < carnivoreParams.deathRate()) {
            die();
        }
        super.update();
    }

    @Override
    protected Organism findNearestTarget() {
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
    public void eat(Organism target) {
        if(target instanceof Herbivore) {
            super.eat(target);
        }
    }

    @Override
    protected Animal createOffspring(int x, int y) {
        return new Carnivore(x, y, config.getCarnivoreInitialEnergy(), this.config);
    }
}
