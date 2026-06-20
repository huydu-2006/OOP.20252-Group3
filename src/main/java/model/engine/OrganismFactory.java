package main.java.model.engine;

import main.java.model.config.*;
import main.java.model.organism.*;

public class OrganismFactory {

    private final PlantParams plantParams;
    private final HerbivoreParams herbivoreParams;
    private final CarnivoreParams carnivoreParams;
    private final BaseAnimalParams animalParams;

    public OrganismFactory(SimulationConfig config) {
        this.plantParams = config.getPlantParams();
        this.herbivoreParams = config.getHerbivoreParams();
        this.carnivoreParams = config.getCarnivoreParams();
        this.animalParams = config.getAnimalParams();
    }

    public Organism createOrganism(OrganismType organismType, int x, int y, double energy) {
        return switch (organismType) {
            case OrganismType.PLANT     -> new Plant(x, y, energy, plantParams);
            case OrganismType.HERBIVORE -> new Herbivore(x, y, energy, herbivoreParams, animalParams);
            case OrganismType.CARNIVORE -> new Carnivore(x, y, energy, carnivoreParams, animalParams);
            case OrganismType.UNDEFINE  -> null;
        };
    }
}
