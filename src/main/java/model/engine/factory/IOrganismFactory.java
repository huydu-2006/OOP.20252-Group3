package main.java.model.engine.factory;

import main.java.model.organism.Organism;

public interface IOrganismFactory {
    public Organism create(int x, int y);
    public Organism create(int x, int y, double energy);
}
