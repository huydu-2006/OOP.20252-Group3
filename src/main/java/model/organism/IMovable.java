package main.java.model.organism;

import main.java.model.grid.IGridReadable;

public interface IMovable {
    void move(IGridReadable grid);
    void move(IGridReadable grid, Organism target);
}