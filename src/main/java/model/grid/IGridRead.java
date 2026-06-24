package main.java.model.grid;

import java.util.List;

import main.java.model.organism.Organism;

public interface IGridRead {
    /**
     * @return Imutable List of organisms on grid
     */
    List<Organism> getOrganisms();

    /**
     * @return Return null List in case of no emptyNeighbors
     */
    List<int[]> getEmptyNeighbors(int x, int y);

    boolean isEmpty(int x, int y);

    boolean isValidPosition(int x, int y);

    Organism getOrganismAt(int x, int y);
}
