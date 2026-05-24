package main.java.model.tracker;

import java.util.List;
import main.java.model.organism.Organism;

public interface Tracker {
    void update(List<Organism> organisms);
    void reset();
}
