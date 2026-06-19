package main.java.model.engine;

import main.java.model.organism.*;

public class OrganismFactory {
    private SimulationConfig config;

    public OrganismFactory(SimulationConfig config) {
        this.config = config;
    }

    public Organism createOrganism(OrganismType organismType, int x, int y, double energy) {
        return switch(organismType) {
            case OrganismType.PLANT -> new Plant(x, y, energy, config);
            case OrganismType.HERBIVORE -> new Herbivore(x, y, energy, config);
            case OrganismType.CARNIVORE -> new Carnivore(x, y, energy, config);
            case OrganismType.UNDEFINE  -> null;
        };
    }
}
