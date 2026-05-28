package main.java.model.organism;

import main.java.model.grid.IGridRead;

public interface IEater {
    void eat(IGridRead grid, Organism target);
}