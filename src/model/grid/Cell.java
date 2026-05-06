package model.grid;

import model.organism.Organism;
import model.organism.Plant;

import java.util.Collections;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

public class Cell {

    private final int x;
    private final int y;
    private final Set<Organism> organismsSet = new HashSet<>();
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Cell (int x, int y, Organism organism) {
        this.x = x;
        this.y = y;
        this.organismsSet.add(organism);
    }

    public boolean isEmpty() {
        return this.organismsSet.isEmpty();
    }

    public List<Organism> getOrganism() {
        if (this.organismsSet.isEmpty()) {
            // return immutable List
            return Collections.emptyList();
        }
        // this case should return immutable List too
        return List.copyOf(this.organismsSet);

    }

    public boolean addOrganism(Organism organism) throws IllegalArgumentException {
        if (organism == null) {
            throw new IllegalArgumentException("Organism is null");
        }
        if (this.organismsSet.contains(organism)) {
            return false;
        }

        return this.organismsSet.add(organism);
    }

    public void clearOrganism() {
        this.organismsSet.clear();
    }

    public boolean removeOrganism(Organism organism) throws IllegalArgumentException {
        if (organism == null) {
            throw new IllegalArgumentException("Organism is null");
        }
        return this.organismsSet.remove(organism);
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }
}
