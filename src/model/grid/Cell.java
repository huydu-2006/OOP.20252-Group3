package model.grid;

import model.organism.Organism;

public class Cell {

    private final int x;
    private final int y;
    private Organism organism;
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Cell (int x, int y, Organism organism) {
        this.x = x;
        this.y = y;
        this.organism = organism;
    }

    public boolean isEmpty() {
        return this.organism == null;
    }

    public Organism getOrganisms() {
        return this.organism;
    }

    public boolean addOrganism(Organism organism) throws IllegalArgumentException {
        if (organism == null) {
            throw new IllegalArgumentException("Organism is null");
        }
        if (!this.isEmpty()) {
            return false;
        }

        setOrganism(organism);
        return true;
    }

    public void setOrganism(Organism organism) throws IllegalArgumentException {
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
