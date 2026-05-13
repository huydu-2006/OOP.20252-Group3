package model.organism;

import model.grid.IGridReadable;

public interface IEater {
    void eat(IGridReadable grid, Organism target);
}