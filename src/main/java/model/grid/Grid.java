package main.java.model.grid;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import main.java.model.organism.ISetGrid;
import main.java.model.organism.Organism;

public class Grid implements IGridRead {

    private int width;
    private int height;
    private Cell[][] cells;
    private List<Organism> organisms;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[height][width];
        this.organisms = new ArrayList<>();
        for (int x = 0; x < height; x++) {
            for (int y = 0; y < width; y++) {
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

    public boolean placeOrganism(int x, int y, Organism organism) throws IllegalArgumentException {
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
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
        for (int x = 0; x < height; x++) {
            for (int y = 0; y < width; y++) {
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
    public int getGridWidth() {
        return this.width;
    }

    @Override
    public int getGridHeight() {
        return this.height;
    }

    public List<Organism> getOrganisms() {
        return List.copyOf(organisms);
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && y >= 0 && x < height && y < width;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grid(").append(width).append("x").append(height).append(")\n");
        for (int x = 0; x < height; x++) {
            for (int y = 0; y < width; y++) {
                Organism o = cells[x][y].getOrganisms();
                sb.append('|').append(o == null ? '.' : o.getClass().getSimpleName().charAt(0));
            }
            sb.append("|\n");
        }
        return sb.toString();
    }

    @Override
    public int[] findRandomEmptyPosition() {
        int width  = getGridWidth();
        int height = getGridHeight();
        Random random = new Random();
        for (int attempts = 0; attempts < 100; attempts++) {
            int x = random.nextInt(height);
            int y = random.nextInt(width);
            if (isEmpty(x, y)) {
                return new int[] {x, y};
            }
        }
        return null;
    }
}
