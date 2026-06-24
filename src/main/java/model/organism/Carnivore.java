package main.java.model.organism;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.engine.SimulationRandom;
import main.java.model.grid.IGridRead;

import java.util.List;

public class Carnivore extends Animal {

    private final CarnivoreParams carnivoreParams;
    private final int maxAge;

    public Carnivore(int x, int y, double energy,
                     IGridRead grid, CarnivoreParams carnivoreParams,
                     BaseAnimalParams animalParams) {
        super(x, y, energy, animalParams, grid, OrganismType.CARNIVORE);
        this.carnivoreParams = carnivoreParams;
        this.viewRange = carnivoreParams.viewRange();
        this.maxEnergy = carnivoreParams.maxEnergy();
        this.maxAge = carnivoreParams.maxAge();
        this.reproductionEnergyThreshold = carnivoreParams.reproductionEnergyThreshold();
        this.birthRate = carnivoreParams.birthRate();
    }

    @Override
    public void update() {
        if (this.age >= maxAge && SimulationRandom.nextDouble() < carnivoreParams.deathRate()) {
            die();
        }
        super.update();
    }

    @Override
    protected List<OrganismType> getDiet() {
        return List.of(OrganismType.HERBIVORE);
    }

    @Override
    public void eat(Organism target) {
        if (target.getOrganismType() == OrganismType.HERBIVORE) {
            super.eat(target);
        }
    }

    @Override
    protected Animal createOffspring(int x, int y) {
        return new Carnivore(x, y, carnivoreParams.initialEnergy(), this.grid, this.carnivoreParams, this.animalParams);
    }
}

