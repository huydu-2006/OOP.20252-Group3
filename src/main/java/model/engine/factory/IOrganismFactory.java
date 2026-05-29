package main.java.model.engine.factory;

import main.java.model.organism.Organism;

@FunctionalInterface
public interface IOrganismFactory {
    public Organism create(int x, int y);
}
