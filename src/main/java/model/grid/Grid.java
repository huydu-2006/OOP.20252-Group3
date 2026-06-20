package main.java.model.grid;

import java.util.ArrayList;
import java.util.List;
import main.java.model.organism.ISetGrid;
import main.java.model.organism.Organism;
import main.java.model.engine.SimulationRandom;

public class Grid implements IGridRead {

    private final int size;
    private final Organism[][] grid;
    private final List<Organism> organisms;

    public Grid(int size) {
        this.size = size;
        this.grid = new Organism[size][size];
        this.organisms = new ArrayList<>();
    }

    @Override
    public List<int[]> getEmptyNeighbors(int x, int y) throws IllegalArgumentException {
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
        }
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
        List<int[]> emptyNeighbours = new ArrayList<>();
        for (int i = 0; i < dx.length; i++) {
            int newX = x + dx[i], newY = y + dy[i];
            if (isValidPosition(newX, newY) && grid[newX][newY] == null) {
                emptyNeighbours.add(new int[]{newX, newY});
            }
        }
        return emptyNeighbours.isEmpty() ? null : List.copyOf(emptyNeighbours);
    }

    public boolean placeOrganism(int x, int y, Organism organism) {
        if (!isValidPosition(x, y) || organism == null) {
            return false;
        }
        if (grid[x][y] != null) {
            return false;
        }
        if (organism.getX() != x || organism.getY() != y) {
            return false;
        }
        grid[x][y] = organism;
        organisms.add(organism);
        if (organism instanceof ISetGrid) {
            ((ISetGrid) organism).setGrid(this);
        }
        return true;
    }

    public void clearOrganism(int x, int y) throws IllegalArgumentException {
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
        }
        Organism removed = grid[x][y];
        if (removed != null) {
            organisms.remove(removed);
        }
        grid[x][y] = null;
    }

    public void clearOrganisms() {
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                grid[x][y] = null;
            }
        }
        organisms.clear();
    }

    @Override
    public boolean isEmpty(int x, int y) {
        return isValidPosition(x, y) && grid[x][y] == null;
    }

    @Override
    public Organism getOrganismAt(int x, int y) {
        if (!isValidPosition(x, y)) return null;
        return grid[x][y];
    }

    @Override
    public List<Organism> getOrganisms() {
        return List.copyOf(organisms);
    }

    @Override
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && y >= 0 && x < size && y < size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grid(").append(size).append("x").append(size).append(")\n");
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Organism o = grid[x][y];
                sb.append('|').append(o == null ? '.' : o.getClass().getSimpleName().charAt(0));
            }
            sb.append("|\n");
        }
        return sb.toString();
    }

    public int[] findRandomEmptyPosition() {
        for (int attempts = 0; attempts < 100; attempts++) {
            int x = SimulationRandom.nextInt(size);
            int y = SimulationRandom.nextInt(size);
            if (grid[x][y] == null) {
                return new int[]{x, y};
            }
        }
        return null;
    }
}
