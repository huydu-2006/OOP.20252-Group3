package main.java.model.grid;

import main.java.model.organism.Organism;

public class Cell {

    private final int x;
    private final int y;
    private Organism organism;
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Cell (int x, int y, Organism organism) throws IllegalArgumentException{
        this.x = x;
        this.y = y;
        if (organism == null) throw new IllegalArgumentException("Organism is null");
        this.organism = organism;
    }

    public boolean isEmpty() {
        return this.organism == null;
    }

    public Organism getOrganisms() {
        return this.organism;
    }

    public boolean placeOrganism(Organism organism) throws IllegalArgumentException {
        if (organism == null) {
            throw new IllegalArgumentException("Organism is null");
        }
        if (!this.isEmpty()) {
            return false;
        }

        if (organism.getX() != this.x || organism.getY() != this.y) throw new IllegalArgumentException("Invalid organism's postition");
        setOrganism(organism);
        return true;
    }

    private void setOrganism(Organism organism) throws IllegalArgumentException {
        if (organism == null) {
            throw new IllegalArgumentException("Organism is null");
        }
        this.organism = organism;
    }

    public void clearOrganism() {
        this.organism = null;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }
}
