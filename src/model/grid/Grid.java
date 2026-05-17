package model.grid;

import java.util.ArrayList;
import java.util.List;
import model.organism.IContainIGridReadable;
import model.organism.Organism;

public class Grid implements IGridReadable {

    private int width;
    private int height;
    private Cell[][] cells;
    private List<Organism> organisms;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[width][height];
        this.organisms = new ArrayList<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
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

    public boolean addOrganism(int x, int y, Organism organism) throws IllegalArgumentException {
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
        }
        Cell cell = getCell(x, y);
        boolean added = cell.addOrganism(organism);
        if (added) {
            organisms.add(organism);
            if (organism instanceof IContainIGridReadable) {
                ((IContainIGridReadable) organism).setGrid(this);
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
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                cells[x][y].clearOrganism();
            }
        }
        organisms.clear();
    }

    public boolean isEmpty(int x, int y) {
        return cells[x][y].isEmpty();
    }

    public int getWidth(int x, int y) {
        return this.width;
    }

    public int getHeight(int x, int y) {
        return this.height;
    }

    public List<Organism> getOrganisms() {
        return List.copyOf(organisms);
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && y >= 0 && x < width && y < height;
    }
}
