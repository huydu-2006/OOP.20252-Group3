package model.organism;

import model.grid.Grid;

public interface IEater {
    void eat(Grid grid, Organism target);
}