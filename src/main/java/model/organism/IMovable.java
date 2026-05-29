package main.java.model.organism;

import main.java.model.grid.IGridRead;

public interface IMovable extends ISetGrid{
    void move(IGridRead grid);
    void move(IGridRead grid, Organism target);
}