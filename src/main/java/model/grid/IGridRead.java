package main.java.model.grid;

import java.util.List;
import main.java.model.organism.Organism;

public interface IGridRead {
    int getGridHeight();
    int getGridWidth();
    List<Organism> getOrganisms();
    List<Cell> getEmptyNeighbors(int x, int y);
    boolean isEmpty(int x, int y);
    boolean isValidPosition(int x, int y);
    int[] findRandomEmptyPosition();
    Organism getOrganismAt(int x, int y);
}
