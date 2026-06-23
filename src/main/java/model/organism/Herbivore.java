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
        this.birthRate = herbivoreParams.birthRate();
    }

    @Override
    protected Class<? extends Organism> getDiet() {
        return Plant.class;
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
        return new Herbivore(x, y, herbivoreParams.initialEnergy(), this.grid, this.herbivoreParams, this.animalParams);
    }
}
