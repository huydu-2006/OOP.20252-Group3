package model.grid;

import java.util.List;
import java.util.ArrayList;
import model.organism.Organism;
import model.organism.Plant;

public class Grid {

    private int width;

    private int height;

    private Cell[][] cells;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[width][height];
        for (int i=0;i<width;i++){
            for(int j=0;j<height;j++){
                this.cells[i][j] = new Cell(i, j, new Plant(i, j, 0, 1, 1));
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
        // Get 8 neighbors. If there are not enough 8 neighbors (corner case),
        // this method return all remaining neighbors

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
        ArrayList<Cell> ans = new ArrayList<>();
        for (int i = 0; i < dx.length; i++){
            int newX = x + dx[i], newY = y + dy[i];
            if (isValidPosition(newX, newY)) {
                ans.add(this.cells[newX][newY]);
            }
        }

        // return unmodifiable list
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
        return cell.addOrganism(organism);
    }

    public boolean removeOrganism(int x, int y, Organism organism) throws IllegalArgumentException {
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
        }
        Cell cell = getCell(x, y);
        return cell.removeOrganism(organism);
    }

    public void clearOrganisms(int x, int y) throws IllegalArgumentException {
        if (!isValidPosition(x, y)) {
            throw new IllegalArgumentException("Invalid position arguments");
        }
        this.cells[x][y].clearOrganism();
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

    private boolean isValidPosition(int x, int y) {
        if (x < 0 || y < 0 || x >= width || y >= height) {
            return false;
        }
        return true;
    }
}
