package model.engine;

import model.organism.Organism;

@FunctionalInterface
public interface IOrganismFactory {
    public Organism create(int x, int y);
}
