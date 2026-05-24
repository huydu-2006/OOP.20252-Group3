package main.java.model.organism;

import main.java.model.grid.IGridReadable;

public interface IEater {
    void eat(IGridReadable grid, Organism target);
}