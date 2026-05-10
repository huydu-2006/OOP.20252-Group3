package model.organism;

import model.grid.Grid;

public interface IMovable {
    void move(Grid grid);
    void move(Grid grid, Organism target);
}