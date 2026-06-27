package model.organism;

import model.config.BaseAnimalParams;
import model.config.HerbivoreParams;
import model.engine.SimulationRandom;
import model.grid.IGridRead;

import java.util.List;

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
    protected List<OrganismType> getDiet() {
        return List.of(OrganismType.PLANT);
    }


    @Override
    public void eat(Organism target) {
        if (target.getOrganismType() == OrganismType.PLANT) {
            super.eat(target);
        }
    }

    @Override
    protected Animal createOffspring(int x, int y) {
        return new Herbivore(x, y, herbivoreParams.initialEnergy(), this.grid, this.herbivoreParams, this.animalParams);
    }
}
