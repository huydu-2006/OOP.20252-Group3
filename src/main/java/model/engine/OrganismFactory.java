package main.java.model.engine;

import main.java.model.config.*;
import main.java.model.grid.IGridRead;
import main.java.model.organism.*;

public class OrganismFactory {
    private final IGridRead grid;
    private final PlantParams plantParams;
    private final HerbivoreParams herbivoreParams;
    private final CarnivoreParams carnivoreParams;
    private final BaseAnimalParams animalParams;

    public OrganismFactory(IGridRead grid, SimulationConfig config) {
        this.grid = grid;
        this.plantParams = config.getPlantParams();
        this.herbivoreParams = config.getHerbivoreParams();
        this.carnivoreParams = config.getCarnivoreParams();
        this.animalParams = config.getAnimalParams();
    }

    public Organism createOrganism(OrganismType organismType, int x, int y, double energy) {
        return switch (organismType) {
            case OrganismType.PLANT -> new Plant(x, y, energy, plantParams);
            case OrganismType.HERBIVORE -> new Herbivore(x, y, energy, grid, herbivoreParams, animalParams);
            case OrganismType.CARNIVORE -> new Carnivore(x, y, energy, grid, carnivoreParams, animalParams);
            case OrganismType.UNDEFINE -> null;
        };
    }

    public Organism createOrganism(OrganismType organismType, int x, int y) {
        return switch (organismType) {
            case OrganismType.PLANT -> new Plant(x, y, plantParams.initialEnergy(), plantParams);
            case OrganismType.HERBIVORE ->
                    new Herbivore(x, y, herbivoreParams.initialEnergy(), grid, herbivoreParams, animalParams);
            case OrganismType.CARNIVORE ->
                    new Carnivore(x, y, carnivoreParams.initialEnergy(), grid, carnivoreParams, animalParams);
            case OrganismType.UNDEFINE -> null;
        };
    }
}
