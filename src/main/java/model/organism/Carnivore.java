package main.java.model.organism;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.engine.SimulationRandom;

public class Carnivore extends Animal {

    private final CarnivoreParams carnivoreParams;
    private int maxAge;

    public Carnivore(int x, int y, double energy,
                     CarnivoreParams carnivoreParams, BaseAnimalParams animalParams) {
        super(x, y, energy, animalParams, OrganismType.CARNIVORE);
        this.carnivoreParams = carnivoreParams;
        this.maxAge = carnivoreParams.maxAge();
        this.viewRange = carnivoreParams.viewRange();
        this.maxEnergy = carnivoreParams.maxEnergy();
        this.reproductionEnergyThreshold = carnivoreParams.reproductionEnergyThreshold();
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
    public Carnivore reproduce() {
        if(this.energy > this.reproductionEnergyThreshold * this.maxEnergy
                && SimulationRandom.nextDouble() < carnivoreParams.birthRate()) {
            if (this.grid == null) return null;
            var emptyNeighbors = this.grid.getEmptyNeighbors(this.x, this.y);
            if (emptyNeighbors.isEmpty()) return null;

            var targetCell = emptyNeighbors.get(SimulationRandom.nextInt(emptyNeighbors.size()));
            
            this.energy -= this.maxEnergy * 0.3;
            Carnivore offspring = new Carnivore(
                targetCell.getX(), targetCell.getY(),
                carnivoreParams.initialEnergy(), carnivoreParams, animalParams);
            offspring.setParent(this);
            return offspring;
        }
        return null;
    }
}
