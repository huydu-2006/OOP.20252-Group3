package main.java.model.grid;

import java.util.ArrayList;
import java.util.List;
import main.java.model.organism.ISetGrid;
import main.java.model.organism.Organism;
import main.java.model.engine.SimulationRandom;

public class Grid implements IGridRead {

    private int size;
    private Cell[][] cells;
    private List<Organism> organisms;

    public Grid(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        this.organisms = new ArrayList<>();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                cells[x][y] = new Cell(x, y);
            }
        }
    }

    public Cell getCell(int x, int y) throws IllegalArgumentException{
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
        }
        return this.cells[x][y];
    }

    public List<Cell> getNeighbors(int x, int y) throws IllegalArgumentException{
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid postion arguments");
        }
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
        ArrayList<Cell> ans = new ArrayList<>();
        for (int i = 0; i < dx.length; i++){
            int newX = x + dx[i], newY = y + dy[i];
            if (isValidPosition(newX, newY)) {
                ans.add(this.cells[newX][newY]);
            }
        }
        return List.copyOf(ans);
    }

    public List<Cell> getEmptyNeighbors(int x, int y) throws IllegalArgumentException{
        List<Cell> neighbors = getNeighbors(x, y);
        List<Cell> emptyNeighbors = new ArrayList<>();
        for (Cell neighbor : neighbors) {
            if (neighbor.isEmpty()) {
                emptyNeighbors.add(neighbor);
            }
        }
        return List.copyOf(emptyNeighbors);
    }

    public boolean placeOrganism(int x, int y, Organism organism) {
        if (!isValidPosition(x, y)) {
            return false;
        }
        Cell cell = getCell(x, y);
        boolean added = cell.placeOrganism(organism);
        if (added) {
            organisms.add(organism);
            if (organism instanceof ISetGrid) {
                ((ISetGrid) organism).setGrid(this);
            }
        }
        return added;
    }

    public void clearOrganism(int x, int y) throws IllegalArgumentException {
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
        }
        Organism removed = cells[x][y].getOrganisms();
        if (removed != null) {
            organisms.remove(removed);
        }
        cells[x][y].clearOrganism();
    }

    public void clearOrganisms() {
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                cells[x][y].clearOrganism();
            }
        }
        organisms.clear();
    }

    public boolean isEmpty(int x, int y) {
        return cells[x][y].isEmpty();
    }

    @Override
    public Organism getOrganismAt(int x, int y) {
        if (!isValidPosition(x, y)) return null;
        return cells[x][y].getOrganisms();
    }

    @Override
    public int getGridSize() {
        return this.size;
    }

    public List<Organism> getOrganisms() {
        return List.copyOf(organisms);
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && y >= 0 && x < size && y < size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grid(").append(size).append("x").append(size).append(")\n");
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Organism o = cells[x][y].getOrganisms();
                sb.append('|').append(o == null ? '.' : o.getClass().getSimpleName().charAt(0));
            }
            sb.append("|\n");
        }
        return sb.toString();
    }

    @Override
    public int[] findRandomEmptyPosition() {
        for (int attempts = 0; attempts < 100; attempts++) {
            int x = SimulationRandom.nextInt(size);
            int y = SimulationRandom.nextInt(size);
            if (isEmpty(x, y)) {
                return new int[] {x, y};
            }
        }
        return null;
    }
}
